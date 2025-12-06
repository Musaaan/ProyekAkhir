package com.musaan0129.peakfit.ui.features.calories

import android.Manifest
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CaloriesScreen(
    viewModel: StepCounterViewModel = viewModel()
) {
    val context = LocalContext.current
    val permission = rememberPermissionState(Manifest.permission.ACTIVITY_RECOGNITION)
    val prefs = context.getSharedPreferences("steps_pref", Context.MODE_PRIVATE)

    var stepsToday by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            stepsToday = prefs.getInt("steps_today", 0)
            kotlinx.coroutines.delay(1000)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.attachContext(context)

        if (!permission.status.isGranted) {
            permission.launchPermissionRequest()
        } else {
            viewModel.registerSensor(context)
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            viewModel.unregisterSensor(context)
        }
    }

    // UI
    val target = 6000f
    val progress = (stepsToday / target).coerceAtMost(1f)

    val progressColor =
        if (stepsToday < target) Color(0xFF4CAF50)
        else Color(0xFFE91E63)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Canvas(modifier = Modifier.size(240.dp)) {
            val stroke = Stroke(width = 22f, cap = StrokeCap.Round)

            drawArc(
                color = Color.LightGray,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = stroke
            )

            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                style = stroke
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(text = "$stepsToday / ${target.toInt()} steps")
    }
}
