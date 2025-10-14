package com.musaan0129.peakfit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.musaan0129.peakfit.ui.theme.PeakFitTheme
import com.musaan0129.peakfit.ui.theme.WelcomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeakFitTheme {
                WelcomeScreen(
                    appLogo = R.drawable.ic_launcher_foreground,
                    appName = R.string.app_name
                )
            }
        }
    }
}
