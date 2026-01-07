package com.musaan0129.peakfit.ui.features.calories

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StepCounterViewModel : ViewModel(), SensorEventListener {

    private val _steps = MutableStateFlow(0)
    val steps = _steps.asStateFlow()

    private val _calories = MutableStateFlow(0)
    val calories = _calories.asStateFlow()

    private var sensorManager: SensorManager? = null

    private val _isTracking = MutableStateFlow(false)
    val isTracking = _isTracking.asStateFlow()




    fun startTracking(context: Context) {
        if (_isTracking.value) return // sudah tracking, jangan ulang
        _isTracking.value = true

        sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val stepSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR)

        if (stepSensor != null) {
            sensorManager?.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI)
        } else {
            println("❌ Sensor TYPE_STEP_DETECTOR tidak tersedia.")
        }
    }

    fun stopTracking() {
        _isTracking.value = false
        sensorManager?.unregisterListener(this)
    }


    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_STEP_DETECTOR) {
            val currentSteps = _steps.value + 1
            viewModelScope.launch {
                _steps.emit(currentSteps)
                _calories.emit(calculateCalories(currentSteps))
            }
        }
    }

    private fun calculateCalories(steps: Int): Int {
        return (steps * 0.04).toInt()
    }

    override fun onCleared() {
        super.onCleared()
        stopTracking()
    }


}