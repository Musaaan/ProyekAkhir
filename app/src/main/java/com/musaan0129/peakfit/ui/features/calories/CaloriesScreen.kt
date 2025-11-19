package com.musaan0129.peakfit.ui.features.calories

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel

@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun CaloriesScreen(viewModel: StepCounterViewModel = viewModel()) {
    val context = LocalContext.current

    val steps by viewModel.steps.collectAsState()
    val calories by viewModel.calories.collectAsState()
    val isTracking by viewModel.isTracking.collectAsState() // ✅ tambahkan di ViewModel

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Calories Burn",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Langkah: $steps", style = MaterialTheme.typography.bodyLarge)
        Text("Kalori Terbakar: $calories kcal", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(32.dp))

        if (!isTracking) {
            Button(
                onClick = {
                    val granted = checkAndRequestPermission(context)
                    if (granted) {
                        viewModel.startTracking(context)
                    }
                }
            ) {
                Text("Mulai")
            }
        } else {
            Button(
                onClick = { viewModel.stopTracking() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Berhenti")
            }
        }
    }
}

/**
 * ✅ Fungsi untuk memastikan izin sensor aktivitas telah diberikan
 */
@RequiresApi(Build.VERSION_CODES.Q)
private fun checkAndRequestPermission(context: Context): Boolean {
    val activity = context as? Activity ?: return false
    return if (ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACTIVITY_RECOGNITION
        ) != PackageManager.PERMISSION_GRANTED
    ) {
        ActivityCompat.requestPermissions(
            activity,
            arrayOf(Manifest.permission.ACTIVITY_RECOGNITION),
            1
        )
        false
    } else true
}
