package com.musaan0129.peakfit.ui.features.map

import android.Manifest
import android.os.Looper
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.musaan0129.peakfit.ui.features.gohike.AdventureViewModel
import com.musaan0129.peakfit.util.LocationUtils
import kotlinx.coroutines.launch
import ovh.plrapps.mapcompose.api.*
import ovh.plrapps.mapcompose.core.TileStreamProvider
import ovh.plrapps.mapcompose.ui.MapUI
import ovh.plrapps.mapcompose.ui.state.MapState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapScreen(
    viewModel: MainViewModel,
    adventureViewModel: AdventureViewModel,
    modifier: Modifier = Modifier,
    onFinished: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Helper Lokasi
    val locationUtils = remember { LocationUtils(context) }

    // State
    val mapUiState by viewModel.mapUiState.collectAsState()
    val isTracking by viewModel.isTracking.collectAsState() // Tracking Peta (Path)
    val userPath by viewModel.userPath.collectAsState()
    val currentLocation by viewModel.currentLocation.collectAsState()

    // Permission
    val locationPermissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    // 1. Logic Update Lokasi Dasar untuk Map Marker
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

        val mapState = remember {
            MapState(
                levelCount = 20,
                fullWidth = 256 * (1 shl 19),
                fullHeight = 256 * (1 shl 19)
            ).apply {
                addLayer(TileStreamProvider { row, col, zoom ->
                    try {
                        val urlString = "https://tile.openstreetmap.org/$zoom/$col/$row.png"
                        val url = java.net.URL(urlString)
                        val connection = url.openConnection() as java.net.HttpURLConnection
                        connection.setRequestProperty("User-Agent", "PeakFitApp/1.0 (Android)")
                        connection.connect()
                        connection.inputStream
                    } catch (e: Exception) { null }
                })
            }
        }

        LaunchedEffect(readyState) {
            mapState.scrollTo(readyState.startLat, readyState.startLon, 15.0)
        }

        LaunchedEffect(userPath) {
            userPath.forEachIndexed { index, coord ->
                val pointId = "path_dot_$index"
                if (!mapState.hasMarker(pointId)) {
                    mapState.addMarker(pointId, coord.xScale, coord.yScale) {
                        Box(modifier = Modifier.size(6.dp).background(Color.Blue, CircleShape))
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
            // LAYER 1: PETA
            MapUI(modifier = Modifier.fillMaxSize(), state = mapState)

            // LAYER 2: ALTITUDE & GAIN OVERLAY
            if (isTracking) {
                Card(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 50.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "KETINGGIAN",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Text(
                            text = adventureViewModel.currentAltitude,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                        Text(
                            text = "Elevation Gain: +${String.format("%.0f", adventureViewModel.currentElevationGain)}m",
                            fontSize = 14.sp,
                            color = Color(0xFF2E7D32), // Hijau
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // LAYER 3: KONTROL BAWAH
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        scope.launch { mapState.scrollTo(x = -6.9097, y = 107.6303, 1.0) }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Icon(Icons.Default.Navigation, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Lokasi Awal")
                }

                Button(
                    onClick = {
                        if (isTracking) {
                            // STOP
                            viewModel.stopTracking()
                            adventureViewModel.stopAdventure()
                            onFinished()
                        } else {
                            // START
                            if (locationPermissionState.status.isGranted) {
                                viewModel.startTracking()
                                // Mulai menghitung Altitude & Gain, serta buat Document di Firebase
                                adventureViewModel.startAdventure(
                                    locationUtils,
                                    mountainId = "mt_custom", // Bisa diganti dinamis
                                    mountainName = "Pendakian Peta"
                                )
                            } else {
                                locationPermissionState.launchPermissionRequest()
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isTracking) Color.Red else Color(0xFF388E3C)
                    ),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) {
                    Text(
                        text = if (isTracking) "SELESAI MENDAKI" else "MULAI MENDAKI",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }

            // Indikator REC
            if (isTracking) {
                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(16.dp),
                    color = Color.Red,
                    shape = CircleShape
                ) {
                    Text("REC", color = Color.White, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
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