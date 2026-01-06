package com.musaan0129.peakfit.ui.features.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.AppBarWithLogout
import com.musaan0129.peakfit.ui.UserProfileCard
import com.musaan0129.peakfit.ui.screen.app.AppViewModel

@Composable
fun ProfileScreen(
    appViewModel: AppViewModel = viewModel()
) {
    val user by appViewModel.userFlow.collectAsState()
    val stats by appViewModel.userStats.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        AppBarWithLogout(appName = R.string.app_name)

        user?.let {
            UserProfileCard(user = it, modifier = Modifier.padding(16.dp))

            Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                ProfileStatItem(value = "${stats["totalDistance"] ?: 0.0} km", label = "Jarak")
                ProfileStatItem(value = "${stats["totalHikes"] ?: 0}x", label = "Mendaki")
                ProfileStatItem(value = stats["tier"]?.toString() ?: "-", label = "Tier")
            }
        }
    }
}

@Composable
fun ProfileStatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
    }
}
