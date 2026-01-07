package com.musaan0129.peakfit

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.musaan0129.peakfit.ui.WelcomeScreen
import com.musaan0129.peakfit.ui.components.PeakFitAppBar
import com.musaan0129.peakfit.ui.features.listadventure.Adventure
import com.musaan0129.peakfit.ui.features.listadventure.AdventureType
import com.musaan0129.peakfit.ui.screen.app.AppViewModel
import com.musaan0129.peakfit.ui.theme.PeakFitTheme
import java.util.Calendar
import java.util.UUID

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        injectAdventureHistory()
        setContent {
            PeakFitTheme {
                val appViewModel: AppViewModel = viewModel()
                val user by appViewModel.userFlow.collectAsState()

                if (user == null) {
                    WelcomeScreen(appLogo = R.mipmap.ic_launcher, appName = R.string.app_name)
                } else {
                    LaunchedEffect(user) {
                        user?.let { appViewModel.ensureUserProfileExists(it) }
                    }
                    PeakFitAppBar()
                }
            }
        }
    }


    private fun injectAdventureHistory() {
        val auth = Firebase.auth
        val db = Firebase.firestore

        // Pastikan user sudah login
        val userId = auth.currentUser?.uid
        if (userId == null) {
            android.util.Log.e("InjectHistory", "User belum login! Tidak bisa inject data.")
            return
        }

        val activitiesRef = db.collection("users").document(userId).collection("activities")

        // Helper untuk membuat waktu mundur (agar history terlihat real, ada yang kemarin, minggu lalu, dll)
        fun getTimeDaysAgo(days: Int): Long {
            val calendar = Calendar.getInstance()
            calendar.add(Calendar.DAY_OF_YEAR, -days)
            return calendar.timeInMillis
        }

        val dummyAdventures = listOf(
            // --- GUNUNG 1: SANGAR ---

            // 1. Sangar - TEKTOK (Baru kemarin)
            Adventure(
                id = UUID.randomUUID().toString(),
                mountainId = "mt_sangar",
                mountainName = "Gunung Sangar",
                timestamp = getTimeDaysAgo(1), // 1 hari lalu
                durationSeconds = 10800, // 3 jam
                steps = 6500,
                distanceMeters = 4500.0,
                caloriesBurned = 450,
                peakElevation = 1600,
                elevationGain = 500,
                type = AdventureType.TEKTOK,
                photoUrl = null
            ),

            // 2. Sangar - CAMPING (Minggu lalu)
            Adventure(
                id = UUID.randomUUID().toString(),
                mountainId = "mt_sangar",
                mountainName = "Gunung Sangar",
                timestamp = getTimeDaysAgo(7), // 7 hari lalu
                durationSeconds = 172800, // 48 jam (2 hari)
                steps = 12000, // Lebih banyak langkah karena keliling area camp
                distanceMeters = 8000.0,
                caloriesBurned = 1200,
                peakElevation = 1600,
                elevationGain = 500,
                type = AdventureType.CAMPING,
                photoUrl = null
            ),

            // --- GUNUNG 2: PUNTANG ---

            // 3. Puntang - TEKTOK (2 minggu lalu)
            Adventure(
                id = UUID.randomUUID().toString(),
                mountainId = "mt_puntang", // Anggap ID Puntang ini
                mountainName = "Gunung Puntang",
                timestamp = getTimeDaysAgo(14),
                durationSeconds = 14400, // 4 jam
                steps = 8000,
                distanceMeters = 5500.0,
                caloriesBurned = 600,
                peakElevation = 2222,
                elevationGain = 900,
                type = AdventureType.TEKTOK,
                photoUrl = null
            ),

            // 4. Puntang - CAMPING (Sebulan lalu)
            Adventure(
                id = UUID.randomUUID().toString(),
                mountainId = "mt_puntang",
                mountainName = "Gunung Puntang",
                timestamp = getTimeDaysAgo(30),
                durationSeconds = 86400, // 24 jam
                steps = 15000,
                distanceMeters = 10000.0,
                caloriesBurned = 1500,
                peakElevation = 2222,
                elevationGain = 900,
                type = AdventureType.CAMPING,
                photoUrl = null
            )
        )

        // Upload ke Firebase
        for (adventure in dummyAdventures) {
            activitiesRef.document(adventure.id).set(adventure)
                .addOnSuccessListener {
                    android.util.Log.d("InjectHistory", "Sukses upload: ${adventure.mountainName} - ${adventure.type}")
                }
                .addOnFailureListener { e ->
                    android.util.Log.e("InjectHistory", "Gagal upload: ${e.message}")
                }
        }

        android.widget.Toast.makeText(this@MainActivity, "Inject 4 Data Riwayat Berjalan...", android.widget.Toast.LENGTH_SHORT).show()
    }
}



