package com.musaan0129.peakfit.ui.features.map

import android.Manifest
import android.os.Looper
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.musaan0129.peakfit.ui.features.gohike.Coordinate
import kotlinx.coroutines.launch
import ovh.plrapps.mapcompose.api.addLayer
import ovh.plrapps.mapcompose.api.addMarker
import ovh.plrapps.mapcompose.api.hasMarker
import ovh.plrapps.mapcompose.api.moveMarker
import ovh.plrapps.mapcompose.api.scrollTo
import ovh.plrapps.mapcompose.core.TileStreamProvider
import ovh.plrapps.mapcompose.ui.MapUI
import ovh.plrapps.mapcompose.ui.state.MapState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier,
    // 1. PARAMETER BARU: Callback agar NavGraph tahu kapan harus pindah halaman
    onFinished: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val mapUiState by viewModel.mapUiState.collectAsState()
    val isTracking by viewModel.isTracking.collectAsState()
    val userPath by viewModel.userPath.collectAsState()
    val currentLocation by viewModel.currentLocation.collectAsState()

    val locationPermissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    DisposableEffect(Unit) {
        if (!locationPermissionState.status.isGranted) {
            locationPermissionState.launchPermissionRequest()
        }
        val locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { location ->
                    viewModel.updateLocation(location.latitude, location.longitude)
                }
            }
        }
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000L).build()
        try {
            fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper())
        } catch (e: SecurityException) { }

        onDispose {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
    }

    if (mapUiState is MapUiState.Ready) {
        val readyState = mapUiState as MapUiState.Ready

//        val mapState = remember(readyState.path) {
//            MapState(
//                levelCount = 20,
//                fullWidth = 256 * (1 shl 20),
//                fullHeight = 256 * (1 shl 20)
//            ).apply {
//                val source = MBTilesSource(readyState.path)
//                addLayer(TileStreamProvider { row, col, zoom ->
//
//                    source.getTileStream(row, col, zoom)
//                })
//            }
//        }
        val mapState = remember {
            // Level 0-19 (Standar Google Maps/OSM)
            MapState(levelCount = 20, fullWidth = 256 * (1 shl 19), fullHeight = 256 * (1 shl 19)).apply {
                addLayer(TileStreamProvider { row, col, zoom ->
                try {
                    val urlString = "https://tile.openstreetmap.org/$zoom/$col/$row.png"
                    val url = java.net.URL(urlString)
                    val connection = url.openConnection() as java.net.HttpURLConnection

                    connection.setRequestProperty("User-Agent", "PeakFitApp/1.0 (Android)")

                    connection.connect()
                    connection.inputStream
                } catch (e: Exception) {
                    e.printStackTrace()
                    null
                }
            })
            }
        }

//        LaunchedEffect(readyState) {
//            Coordinate(readyState.startLat, readyState.startLon)
//            mapState.scrollTo(readyState.startLat, readyState.startLon, 0.001)        }
        LaunchedEffect(readyState) {

            mapState.scrollTo(readyState.startLat, readyState.startLon, 12.0)
        }

        LaunchedEffect(userPath) {
            userPath.forEachIndexed { index, coord ->
                val pointId = "path_dot_$index"
                if (!mapState.hasMarker(pointId)) {
                    mapState.addMarker(pointId, coord.xScale, coord.yScale) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(Color.Blue, CircleShape)
                        )
                    }
                }
            }
        }

        LaunchedEffect(currentLocation) {
            currentLocation?.let { loc ->
                if (mapState.hasMarker("my_location")) {
                    mapState.moveMarker("my_location", loc.xScale, loc.yScale)
                } else {
                    mapState.addMarker("my_location", loc.xScale, loc.yScale) {
                        MyLocationMarker()
                    }
                }
            }
        }

        Box(modifier = modifier.fillMaxSize()) {
            MapUI(modifier = Modifier.fillMaxSize(), state = mapState)

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        scope.launch {
                            mapState.scrollTo(readyState.startLat, readyState.startLon, 1.0)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Icon(Icons.Default.Navigation, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Lihat Lokasi Gunung")
                }

                Button(
                    onClick = {
                        if (isTracking) {
                            // 2. LOGIKA BARU: Stop Tracking -> Panggil onFinished()
                            viewModel.stopTracking()
                            onFinished()
                        } else {
                            viewModel.startTracking()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isTracking) Color.Red else Color(0xFF388E3C)
                    )
                ) {
                    Text(if (isTracking) "SELESAI" else "MULAI MENDAKI")
                }
            }

            if (isTracking) {
                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(16.dp),
                    color = Color.Red.copy(alpha = 0.8f),
                    shape = CircleShape
                ) {
                    Text("REC", color = Color.White, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
                }
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Memuat Peta...")
        }
    }
}

@Composable
fun MyLocationMarker() {
    Surface(
        modifier = Modifier.size(24.dp),
        shape = CircleShape,
        color = Color.Blue.copy(alpha = 0.3f),
        border = BorderStroke(2.dp, Color.White)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Navigation, contentDescription = null, tint = Color.Blue, modifier = Modifier.size(16.dp))
        }
    }
}