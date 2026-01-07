package com.musaan0129.peakfit.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.firestore
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.AppBarWithLogout
import com.musaan0129.peakfit.ui.UserProfileCard

@Composable
fun MainScreen(
    user: FirebaseUser
) {
    fun handleSignInSuccess(firebaseUser: FirebaseUser) {
        val db = Firebase.firestore
        val userRef = db.collection("users").document(firebaseUser.uid)

        userRef.get().addOnSuccessListener { document ->
            if (!document.exists()) {
                val newUser = hashMapOf(
                    "displayName" to firebaseUser.displayName,
                    "photoUrl" to firebaseUser.photoUrl.toString(),
                    "tier" to "Ranger Pemula",
                    "totalDistance" to 0.0,
                    "totalHikes" to 0
                )
                userRef.set(newUser)
            }
        }
    }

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