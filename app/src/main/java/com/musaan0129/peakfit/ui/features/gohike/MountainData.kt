package com.musaan0129.peakfit.ui.features.gohike

data class Mountain(
    val id: String,
    val name: String
)

data class ProvinceGroup(
    val provinceName: String,
    val mountains: List<Mountain>
)