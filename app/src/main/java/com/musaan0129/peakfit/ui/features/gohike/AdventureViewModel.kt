package com.musaan0129.peakfit.ui.features.gohike

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.musaan0129.peakfit.util.LocationUtils
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AdventureViewModel : ViewModel() {

    var currentAltitude by mutableStateOf("0.0 mdpl")
        private set

    // Status: Apakah sedang mendaki?
    var isTracking by mutableStateOf(false)
        private set

    // Variable untuk menyimpan proses background
    private var trackingJob: Job? = null

    fun startAdventure(locationUtils: LocationUtils) {
        if (isTracking) return // Jika sudah jalan, jangan mulai lagi

        isTracking = true

        // Mulai Loop di background (Coroutine)
        trackingJob = viewModelScope.launch {
            while (isTracking) {
                locationUtils.getCurrentAltitude { alt ->
                    currentAltitude = "%.1f mdpl".format(alt)
                }
                delay(5000)
            }
        }
    }

    fun stopAdventure() {
        isTracking = false
        trackingJob?.cancel()
        trackingJob = null
    }
}