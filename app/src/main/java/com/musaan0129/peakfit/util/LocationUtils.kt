package com.musaan0129.peakfit.util

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource

class LocationUtils(context: Context) {
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission") // Kita akan cek izin di UI sebelum panggil ini
    fun getCurrentAltitude(onAltitudeReceived: (Double) -> Unit) {
        // Menggunakan Priority.PRIORITY_HIGH_ACCURACY untuk mendapatkan ketinggian yang akurat
        fusedLocationClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            CancellationTokenSource().token
        ).addOnSuccessListener { location: Location? ->
            if (location != null) {
                // location.altitude mengembalikan meter (Double)
                onAltitudeReceived(location.altitude)
            } else {
                // Lokasi null (bisa terjadi jika GPS mati)
                onAltitudeReceived(0.0)
            }
        }.addOnFailureListener {
            onAltitudeReceived(0.0)
        }
    }
}