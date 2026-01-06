package com.musaan0129.peakfit.ui.features.gohike
import com.google.firebase.firestore.PropertyName
import com.musaan0129.peakfit.ui.features.map.Coordinate

data class Coordinate(
    val lat: Double = 0.0,
    val lon: Double = 0.0
)

data class Checkpoint(
    val name: String = "",
    val description: String = "",
    val location: Coordinate = Coordinate(),
    val elevation: Int = 0,
    val photoUrl: String = ""
)

data class MountainData(
    val id: String = "",
    val name: String = "",
    val province: String = "",
    val description: String = "",
    val elevation: Int = 0,
    val difficulty: Double = 0.0,

    @get:PropertyName("asset_file_name")
    val assetFileName: String = "",

    @get:PropertyName("cover_image_url")
    val coverImageUrl: String = "",

    val startLat: Double = 0.0,
    val startLon: Double = 0.0,

    val checkpoints: List<Checkpoint> = emptyList()
)