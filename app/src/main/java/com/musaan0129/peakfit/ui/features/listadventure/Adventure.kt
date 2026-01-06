package com.musaan0129.peakfit.ui.features.listadventure

import java.util.UUID

data class Adventure(
    val id: String = UUID.randomUUID().toString(),

    val mountainName: String,
    val mountainId: String,


    val timestamp: Long,
    val durationSeconds: Long,

    val steps: Int,
    val distanceMeters: Double,
    val caloriesBurned: Int,

    val peakElevation: Int,
    val elevationGain: Int = 0,

    val type: AdventureType,
    val photoUrl: String? = null
)

enum class AdventureType {
    CAMPING,
    TEKTOK
}