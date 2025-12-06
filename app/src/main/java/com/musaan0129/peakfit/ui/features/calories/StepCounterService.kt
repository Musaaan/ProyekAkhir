package com.musaan0129.peakfit.ui.features.calories

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.musaan0129.peakfit.MainActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.core.content.edit

class StepCounterService : Service(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var initialSteps = -1
    private val prefs by lazy { getSharedPreferences("steps_pref", MODE_PRIVATE) }

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override fun onCreate() {
        super.onCreate()
        startForegroundService()
        startStepSensor()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun startForegroundService() {
        val channelId = "step_counter_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Step Counter Service",
                NotificationManager.IMPORTANCE_LOW
            )

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        val notificationIntent = Intent(this, MainActivity::class.java)
        val pending = PendingIntent.getActivity(
            this, 0, notificationIntent,
            PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Counting your steps…")
            .setContentText("Step tracking is running in background.")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentIntent(pending)
            .build()

        startForeground(1, notification)
    }

    private fun startStepSensor() {
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
        sensorManager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL)
    }

    override fun onDestroy() {
        sensorManager.unregisterListener(this)
        super.onDestroy()
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event ?: return

        val totalSteps = event.values[0].toInt()
        if (initialSteps == -1) initialSteps = totalSteps

        val stepsToday = totalSteps - initialSteps
        saveSteps(stepsToday)
        checkDateChangeAndUpload(stepsToday)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    private fun saveSteps(stepsToday: Int) {
        val today = dateFormat.format(Date())
        prefs.edit {
            putInt("steps_today", stepsToday)
            putString("last_saved_date", today)
        }
    }

    private fun checkDateChangeAndUpload(newSteps: Int) {
        val today = dateFormat.format(Date())
        val lastSaved = prefs.getString("last_saved_date", today)
        val oldSteps = prefs.getInt("steps_today", 0)

        if (today != lastSaved) {
            uploadToFirebase(oldSteps)
            prefs.edit { putInt("steps_today", newSteps) }
            prefs.edit { putString("last_saved_date", today) }
        }
    }

    private fun uploadToFirebase(steps: Int) {
        val userId = Firebase.auth.currentUser?.uid ?: return
        val db = Firebase.firestore

        val today = dateFormat.format(Date())

        val data = mapOf(
            "date" to today,
            "steps" to steps
        )

        db.collection("users")
            .document(userId)
            .collection("daily_steps")
            .document(today)
            .set(data)
    }
}
