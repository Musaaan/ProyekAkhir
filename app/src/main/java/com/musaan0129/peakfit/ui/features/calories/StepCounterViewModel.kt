package com.musaan0129.peakfit.ui.features.calories

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import java.text.SimpleDateFormat
import java.util.*
import androidx.core.content.edit

class StepCounterViewModel : ViewModel(), SensorEventListener {

    private var initialSteps = -1
    var stepsToday = 0
        private set

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun registerSensor(context: Context) {
        val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val sensor = manager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
        manager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL)
    }

    fun unregisterSensor(context: Context) {
        val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        manager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event ?: return
        val context = appContext ?: return

        val totalSteps = event.values[0].toInt()

        if (initialSteps == -1) initialSteps = totalSteps
        stepsToday = totalSteps - initialSteps

        handleDailyReset(context, stepsToday)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    // Untuk akses context di sensor listener
    private var appContext: Context? = null
    fun attachContext(context: Context) {
        appContext = context.applicationContext
    }

    private fun handleDailyReset(context: Context, newSteps: Int) {
        val prefs = context.getSharedPreferences("steps_pref", Context.MODE_PRIVATE)

        val today = dateFormat.format(Date())
        val lastSaved = prefs.getString("last_saved_date", null)
        val savedSteps = prefs.getInt("steps_today", 0)

        // Hari berganti → upload otomatis
        if (lastSaved != today && lastSaved != null) {
            uploadToFirebase(savedSteps)
            prefs.edit { putInt("steps_today", 0) }
        }

        prefs.edit {
            putInt("steps_today", newSteps)
            putString("last_saved_date", today)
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
