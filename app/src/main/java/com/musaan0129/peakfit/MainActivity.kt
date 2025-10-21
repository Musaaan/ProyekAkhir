package com.musaan0129.peakfit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.musaan0129.peakfit.ui.theme.PeakFitTheme
import com.musaan0129.peakfit.ui.WelcomeScreen
import com.musaan0129.peakfit.ui.screen.app.PeakFitApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeakFitTheme {
                PeakFitApp()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DosenAppPreview() {
    PeakFitTheme {
        WelcomeScreen(
            appLogo = R.mipmap.ic_launcher,
            appName = R.string.app_name
        )
    }
}