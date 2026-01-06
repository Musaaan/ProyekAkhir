package com.musaan0129.peakfit.ui.features.map

import android.Manifest
import android.os.Looper
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.location.*
import com.musaan0129.peakfit.ui.features.gohike.Coordinate
import ovh.plrapps.mapcompose.api.*
import ovh.plrapps.mapcompose.core.TileStreamProvider
import ovh.plrapps.mapcompose.ui.MapUI
import ovh.plrapps.mapcompose.ui.state.MapState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val mapUiState by viewModel.mapUiState.collectAsState()
    val isTracking by viewModel.isTracking.collectAsState()
    val userPath by viewModel.userPath.collectAsState()
    val currentLocation by viewModel.currentLocation.collectAsState()

    val locationPermissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    // Logic Izin & GPS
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

        val mapState = remember(readyState.path) {
            MapState(levelCount = 20, fullWidth = 256 * (1 shl 20), fullHeight = 256 * (1 shl 20)).apply {
                val source = MBTilesSource(readyState.path)
                addLayer(TileStreamProvider { row, col, zoom ->
                    source.getTileStream(row, col, zoom)
                })

                val startCoord = Coordinate(readyState.startLat, readyState.startLon)

                // PERBAIKAN: Langsung panggil scrollTo (tanpa mapState.) dan gunakan Float (1f)
                // Gunakan 0.1f agar tidak terlalu zoom in (blank)
                scrollTo(startCoord.xScale, startCoord.yScale, 0.1f)
            }
        }

        // Menggambar Jalur (Path)
        LaunchedEffect(userPath) {
            if (userPath.isNotEmpty()) {
                mapState.removePath("user_track")

                // PERBAIKAN: Import Point yang benar
                val points = userPath.map { coord ->
                    ovh.plrapps.mapcompose.core.Point(coord.xScale, coord.yScale)
                }
                mapState.addPath("user_track", points, color = Color.Blue, width = 10f)
            }
        }

        // Marker Lokasi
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

            // Tombol Kontrol
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp)
            ) {
                Button(
                    onClick = {
                        // Pass MountainData saat Stop agar bisa simpan ke Firebase
                        if (isTracking) viewModel.stopTracking() else viewModel.startTracking()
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
                    Text("REC", color = Color.White, modifier = Modifier.padding(8.dp))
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
        border = androidx.compose.foundation.BorderStroke(2.dp, Color.White)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Navigation, contentDescription = null, tint = Color.Blue, modifier = Modifier.size(16.dp))
        }
    }
}