package com.musaan0129.peakfit.ui.features.gohike

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.musaan0129.peakfit.ui.features.equipment.EquipmentItem
import com.musaan0129.peakfit.ui.features.equipment.campingEquipmentList
import com.musaan0129.peakfit.ui.features.equipment.dummyEquipmentList
import com.musaan0129.peakfit.util.LocationUtils
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AdventureViewModel : ViewModel() {

    var currentAltitude by mutableStateOf("0.0 mdpl")
        private set
    var isTracking by mutableStateOf(false)
        private set
    private var trackingJob: Job? = null


    private val _currentEquipment = mutableStateListOf<EquipmentItem>()
    val currentEquipment: List<EquipmentItem> get() = _currentEquipment

    fun loadEquipmentForMountain(mountainId: String?) {
        val template = dummyEquipmentList[mountainId] ?: campingEquipmentList

        _currentEquipment.clear()
        _currentEquipment.addAll(template.map { it.copy() })
    }

    fun toggleEquipmentCheck(itemId: String, isChecked: Boolean) {
        val index = _currentEquipment.indexOfFirst { it.id == itemId }
        if (index != -1) {
            _currentEquipment[index] = _currentEquipment[index].copy(isChecked = isChecked)
        }
    }

    fun startAdventure(locationUtils: LocationUtils) {
        if (isTracking) return
        isTracking = true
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