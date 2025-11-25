package com.musaan0129.peakfit.ui.features.altitude

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.musaan0129.peakfit.ui.features.gohike.AdventureViewModel
import com.musaan0129.peakfit.util.LocationUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestAltitudeScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    // 1. Panggil ViewModel di sini
    val viewModel: AdventureViewModel = viewModel()

    // 2. Helper Lokasi
    val locationUtils = remember { LocationUtils(context) }

    // Cek Izin (Logic tetap sama)
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            hasPermission = isGranted
            if (isGranted) {
                // Jika izin baru diberikan, langsung start tracking
                viewModel.startAdventure(locationUtils)
            }
        }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Test Sensor Loop") }, // Judul saya ubah dikit
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Indikator Status (Aktif/Mati)
            Text(
                text = if (viewModel.isTracking) "• SENSOR AKTIF (Update tiap 5d)" else "• SENSOR MATI",
                color = if (viewModel.isTracking) Color.Green else Color.Red,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("Ketinggian Terdeteksi:", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))

            // 3. Ambil data LANGSUNG dari ViewModel
            Text(
                text = viewModel.currentAltitude,
                fontSize = 48.sp,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 4. Logika Tombol Start/Stop
            if (!viewModel.isTracking) {
                // TOMBOL START
                Button(
                    onClick = {
                        if (hasPermission) {
                            viewModel.startAdventure(locationUtils)
                        } else {
                            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text(if (hasPermission) "START TRACKING" else "Izinkan Lokasi Dulu")
                }
            } else {
                // TOMBOL STOP
                Button(
                    onClick = {
                        viewModel.stopAdventure()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("STOP TRACKING")
                }
            }
        }
    }
}