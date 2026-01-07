package com.musaan0129.peakfit.ui.features.map

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.firestore
import com.musaan0129.peakfit.ui.features.gohike.Coordinate
import com.musaan0129.peakfit.ui.features.gohike.MountainData
import com.musaan0129.peakfit.ui.features.listadventure.Adventure
import com.musaan0129.peakfit.ui.features.listadventure.AdventureType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

sealed class MapUiState {
    object Idle : MapUiState()
    object Loading : MapUiState()
    data class Ready(val path: String, val startLat: Double, val startLon: Double) : MapUiState()
    data class Error(val msg: String) : MapUiState()
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private var startTime: Long = 0

    // State untuk menampung gunung yang sedang dipilih user
    private var currentSelectedMountain: MountainData? = null

    private val _mountains = MutableStateFlow<List<MountainData>>(emptyList())
    val mountains = _mountains.asStateFlow()

    private val _mapUiState = MutableStateFlow<MapUiState>(MapUiState.Idle)
    val mapUiState = _mapUiState.asStateFlow()

    private val _isTracking = MutableStateFlow(false)
    val isTracking = _isTracking.asStateFlow()

    private val _userPath = MutableStateFlow<List<Coordinate>>(emptyList())
    val userPath = _userPath.asStateFlow()

    private val _currentLocation = MutableStateFlow<Coordinate?>(null)
    val currentLocation = _currentLocation.asStateFlow()

    init {
        fetchMountainsFromFirebase()
    }

    fun fetchMountainsFromFirebase() {
        viewModelScope.launch {
            try {
                Firebase.firestore.collection("mountains")
                    .get()
                    .addOnSuccessListener { result ->
                        val mountainList = result.mapNotNull { document ->
                            document.toObject(MountainData::class.java).copy(id = document.id)
                        }
                        _mountains.value = mountainList
                        Log.d("MainViewModel", "Berhasil memuat ${mountainList.size} gunung.")
                    }
                    .addOnFailureListener { exception ->
                        Log.e("MainViewModel", "Gagal memuat gunung: ", exception)
                    }
            } catch (e: Exception) {
                Log.e("MainViewModel", "Error fetching data: ${e.message}")
            }
        }
    }

    fun selectAndLoadMountain(mountain: MountainData) {
        // 1. Simpan gunung yang dipilih ke variabel lokal agar bisa dipakai saat Stop Tracking
        currentSelectedMountain = mountain

        viewModelScope.launch {
            _mapUiState.value = MapUiState.Loading

            val context = getApplication<Application>().applicationContext
            val assetName = mountain.assetFileName

            // Pastikan fungsi prepareMapFile ada di package yang sama atau diimport
            val path = prepareMapFile(context, assetName)

            if (path != null) {
                _mapUiState.value = MapUiState.Ready(
                    path = path,
                    startLat = mountain.startLat,
                    startLon = mountain.startLon
                )
                Log.d("MainViewModel", "Peta berhasil disiapkan dari assets: $path")
            } else {
                _mapUiState.value = MapUiState.Error("File peta $assetName tidak ditemukan di Assets aplikasi.")
                Log.e("MainViewModel", "Gagal menyiapkan peta dari assets")
            }
        }
    }


    fun startTracking() {
        _isTracking.value = true
        _userPath.value = emptyList()
        startTime = System.currentTimeMillis()
    }

    // Perbaikan: Hapus parameter, gunakan currentSelectedMountain
    fun stopTracking() {
        // Cek jika gunung belum dipilih (seharusnya tidak terjadi jika alur benar)
        val mountain = currentSelectedMountain ?: return

        val endTime = System.currentTimeMillis()
        val durationSeconds = (endTime - startTime) / 1000
        val distance = calculateTotalDistance(_userPath.value)
        val steps = (distance * 1.3).toInt()
        val calories = (durationSeconds / 60 * 7).toInt()

        val adventureData = Adventure(
            id = UUID.randomUUID().toString(),
            mountainName = mountain.name,
            mountainId = mountain.id,
            timestamp = startTime,
            durationSeconds = durationSeconds,
            steps = steps,
            distanceMeters = distance,
            caloriesBurned = calories,
            peakElevation = mountain.elevation,
            type = AdventureType.TEKTOK
        )

        saveActivityToFirebase(adventureData)
        _isTracking.value = false
    }

    private fun saveActivityToFirebase(data: Adventure) {
        val userId = Firebase.auth.currentUser?.uid ?: return
        val db = Firebase.firestore

        // Simpan ke sub-collection activities user
        db.collection("users").document(userId).collection("activities").add(data)

        // Update total statistik user
        db.collection("users").document(userId).update(
            "totalDistance", FieldValue.increment(data.distanceMeters / 1000),
            "totalHikes", FieldValue.increment(1)
        )
    }

    private fun calculateTotalDistance(path: List<Coordinate>): Double {
        var total = 0.0
        for (i in 0 until path.size - 1) {
            val start = path[i]
            val end = path[i + 1]
            val results = FloatArray(1)
            android.location.Location.distanceBetween(start.lat, start.lon, end.lat, end.lon, results)
            total += results[0]
        }
        return total
    }

    fun updateLocation(lat: Double, lon: Double) {
        val newCoord = Coordinate(lat, lon)

        _currentLocation.value = newCoord

        if (_isTracking.value) {
            val currentList = _userPath.value.toMutableList()
            currentList.add(newCoord)
            _userPath.value = currentList
        }
    }

    fun resetMapState() {
        _mapUiState.value = MapUiState.Idle
    }
}