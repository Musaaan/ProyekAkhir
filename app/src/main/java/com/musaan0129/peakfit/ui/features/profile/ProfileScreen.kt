package com.musaan0129.peakfit.ui.features.profile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.AppBarWithLogout
import com.musaan0129.peakfit.ui.UserProfileCard
import com.musaan0129.peakfit.ui.screen.app.AppViewModel

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: AppViewModel = viewModel()
) {
    val user = viewModel.userFlow.collectAsState().value

    Column(
        modifier = modifier.fillMaxSize(),
    ) {
        AppBarWithLogout(appName = R.string.app_name)

        if (user != null) {
            UserProfileCard(
                user = user,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Tidak ada pengguna yang login.")
            }
        }
    }
}
