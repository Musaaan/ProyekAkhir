package com.musaan0129.peakfit.ui.features.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.firebase.ui.auth.AuthUI
import com.google.firebase.auth.FirebaseAuth
import com.musaan0129.peakfit.navigation.NavRoutes

// Pastikan import AppViewModel ada di sini sesuai package Anda
// import com.musaan0129.peakfit.ui.AppViewModel

@Composable
fun ProfileScreen(
    navController: NavHostController,
    appViewModel: AppViewModel = viewModel() // Pastikan AppViewModel sudah didefinisikan
) {
    // 1. Logic & Data
    val context = LocalContext.current
    val stats by appViewModel.userStats.collectAsState() // Mengambil data statistik realtime

    val currentUser = FirebaseAuth.getInstance().currentUser
    val name = currentUser?.displayName ?: "Pengguna"
    val email = currentUser?.email ?: "-"
    val photoUrl = currentUser?.photoUrl

    // Format data statistik (Mengambil dari map 'stats', default ke 0 atau - jika null)
    val totalDistance = stats["totalDistance"]?.toString() ?: "0"
    val totalHikes = stats["totalHikes"]?.toString() ?: "0"
    val tier = stats["tier"]?.toString() ?: "Pemula"

    // 2. UI Layout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F4F8)) // Warna background abu muda
            .padding(16.dp)
    ) {
        // --- APP BAR ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    modifier = Modifier.size(28.dp)
                )
            }
            Text(
                text = "PeakFit Profile",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        // --- USER CARD (Foto & Nama) ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = photoUrl,
                    contentDescription = "Foto Profil",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text(email, fontSize = 14.sp, color = Color.Gray)

                    // Chip Tier sederhana
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFFE3F2FD))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(tier, fontSize = 12.sp, color = Color(0xFF1976D2), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- STATISTIC CARDS ROW ---
        // Menampilkan data dinamis dari ViewModel di sini
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatCard(
                icon = Icons.AutoMirrored.Filled.DirectionsWalk,
                title = "Total Mendaki",
                value = "$totalHikes Kali",
                onClick = { navController.navigate(NavRoutes.ListAdventure.route) }
            )

            StatCard(
                icon = Icons.Default.Terrain,
                title = "Jarak Tempuh",
                value = "$totalDistance km"
            )

            StatCard(
                icon = Icons.Default.LocalFireDepartment,
                title = "Kalori",
                value = "---" // Bisa diganti jika ada data kalori di stats
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- DETAIL PROFILE & EDIT ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp).fillMaxWidth()) {
                // Header Details
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Detail Pendaki", fontWeight = FontWeight.Bold, fontSize = 18.sp)

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFE3F2FD))
                            .clickable { /* Tambahkan navigasi edit profile di sini */ }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Edit", color = Color(0xFF1976D2), fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    }
                }

                DetailItem(Icons.Default.Person, "Nama Lengkap", name)
                DetailItem(Icons.Default.Email, "Email", email)
                DetailItem(Icons.Default.DateRange, "Mendaki sejak", "Januari 2025") // Hardcoded atau ambil dari creationTimestamp
                DetailItem(Icons.AutoMirrored.Filled.TrendingUp, "Status", tier)
            }
        }

        Spacer(modifier = Modifier.weight(1f)) // Dorong tombol logout ke bawah

        // --- LOGOUT BUTTON ---
        Button(
            onClick = {
                AuthUI.getInstance().signOut(context).addOnCompleteListener {
                    // Reset navigasi ke halaman login/awal setelah logout
                    // navController.navigate("login_route") { popUpTo(0) }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
        ) {
            Text("KELUAR", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// --- KOMPONEN PENDUKUNG ---

@Composable
fun StatCard(
    icon: ImageVector,
    title: String,
    value: String,
    onClick: (() -> Unit)? = null
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .width(110.dp)
            .aspectRatio(1f) // Membuat kotak persegi
            .let {
                if (onClick != null) it.clickable { onClick() } else it
            }
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(32.dp), tint = Color(0xFF1976D2))
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontSize = 12.sp, color = Color.Gray)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        }
    }
}

@Composable
fun DetailItem(icon: ImageVector, title: String, value: String) {
    Row(
        modifier = Modifier.padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, Modifier.size(24.dp), tint = Color.Gray)
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(value, fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

// Placeholder untuk AppViewModel agar kode tidak merah saat di-copy
// Hapus class ini jika Anda sudah punya file AppViewModel sendiri
class AppViewModel : androidx.lifecycle.ViewModel() {
    // Simulasi data
    val userStats = kotlinx.coroutines.flow.MutableStateFlow(
        mapOf("totalDistance" to 12.5, "totalHikes" to 5, "tier" to "Expert")
    )
}

//@Preview(showBackground = true, name = "Profile Screen Preview")
//@Composable
//fun ProfileScreenPreview() {
//    ProfileScreen(
//        navController = rememberNavController(),
//        appViewModel = AppViewModel()
//    )
//}