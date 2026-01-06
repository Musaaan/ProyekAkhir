package com.musaan0129.peakfit.ui.features.gohike

import android.content.Intent
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.features.calories.StepCounterService
import com.musaan0129.peakfit.ui.theme.PeakFitTheme

@Composable
fun GoHikeScreen(
    modifier: Modifier = Modifier,
    onNewAdventureClicked: () -> Unit,
    onTestAltitudeClicked: () -> Unit = {}
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        val intent = Intent(context, StepCounterService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A3B2F))
            .then(modifier)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1A3B2F))
                .then(modifier)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.alert),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 32.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.motivation),
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = onNewAdventureClicked,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF388E3C)
                ),
                contentPadding = PaddingValues(horizontal = 32.dp, vertical = 12.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "New Adventure Icon")
                Spacer(Modifier.width(8.dp))
                Text("Petualangan Baru", fontSize = 16.sp)
            }
        }
        TextButton(
            onClick = onTestAltitudeClicked,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 40.dp, end = 16.dp)
        ) {
            Text("Test Altitude", color = Color.Yellow)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GoHikeScreenPreview() {
    PeakFitTheme {
        GoHikeScreen(onNewAdventureClicked = {})
    }
}