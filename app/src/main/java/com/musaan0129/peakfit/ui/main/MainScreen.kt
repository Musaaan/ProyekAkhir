package com.musaan0129.peakfit.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseUser
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.AppBarWithLogout
import com.musaan0129.peakfit.ui.UserProfileCard

@Composable
fun MainScreen(
    user: FirebaseUser
) {
    Scaffold(
        topBar = {
            AppBarWithLogout(R.string.app_name)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            UserProfileCard(user)
        }
    }
}