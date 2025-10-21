package com.musaan0129.peakfit.ui.features.listadventure

data class Adventure (
    val id: Int,
    val namaGunung: String,
    val nilaiPuncak: Int,
    val tanggal: String,
    val durasi: String,
    val step: Int,
    val calories: Int,
    val type: AdventureType,
)

enum class AdventureType {
    CAMP,
    ONE_DAY
}

