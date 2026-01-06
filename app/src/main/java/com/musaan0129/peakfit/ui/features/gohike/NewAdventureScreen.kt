package com.musaan0129.peakfit.ui.features.gohike

import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.musaan0129.peakfit.navigation.NavRoutes
import com.musaan0129.peakfit.ui.theme.PeakFitTheme

// --- BAGIAN 1: DATA CLASS & DUMMY DATA (TETAP SAMA) ---
// (Pastikan Mountain & ProvinceGroup sudah ada, atau definisikan di sini jika belum)

// Jika class Mountain & ProvinceGroup ada di file lain, hapus definisi ini.
// Jika belum ada, biarkan di sini.
// data class Mountain(...)
// data class ProvinceGroup(...)

val dummyMountainData = listOf(
    ProvinceGroup(
        provinceName = "West Java",
        mountains = listOf(
            Mountain("1", "Gede", 0.53,0.52),
//            Mountain("2", "Pangrango"),
//            Mountain("3", "Ciremai"),
//            Mountain("4", "Papandayan")
        )
    ),
    ProvinceGroup(
        provinceName = "Central Java",
        mountains = listOf(
//            Mountain("5", "Merbabu"),
//            Mountain("6", "Slamet"),
//            Mountain("7", "Sindoro"),
//            Mountain("8", "Sumbing")
        )
    ),
    ProvinceGroup(
        provinceName = "East Java",
        mountains = listOf(
//            Mountain("9", "Semeru"),
//            Mountain("10", "Argopuro"),
//            Mountain("11", "Arjuno"),
//            Mountain("12", "Welirang"),
//            Mountain("13", "Raung")
        )
    )
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
fun NewAdventureScreen(
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit,
    navController: NavController // <--- PERUBAHAN 1: Tambah parameter ini
) {
    val context = LocalContext.current
    var selectedMountain by remember { mutableStateOf<Mountain?>(null) }

    // <--- PERUBAHAN 2: Tambah variabel state baru
    var selectedProvinceName by remember { mutableStateOf<String?>(null) }
    var showSheet by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Select Destination") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                item {
                    Text(
                        text = "13 destinations available in Indonesia",
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                dummyMountainData.forEach { provinceGroup ->
                    stickyHeader {
                        Text(
                            text = provinceGroup.provinceName,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.background)
                                .padding(vertical = 8.dp)
                        )
                    }
                    item {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            provinceGroup.mountains.forEach { mountain ->
                                val isSelected = selectedMountain == mountain
                                FilterChip(
                                    selected = isSelected,
                                    // <--- PERUBAHAN 3: Update logika onClick
                                    onClick = {
                                        selectedMountain = mountain
                                        selectedProvinceName = provinceGroup.provinceName
                                        showSheet = true // Munculkan BottomSheet
                                    },
                                    label = { Text(mountain.name) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            if (showSheet && selectedMountain != null) {
                MountainDetailSheet(
                    mountain = selectedMountain,
                    provinceName = selectedProvinceName,
                    onDismiss = {
                        showSheet = false
                        selectedMountain = null
                    },
                    onCampingClick = {
                        showSheet = false
                        navController.navigate(
                            NavRoutes.HikingEquipment.route + "/${selectedMountain?.id}/${selectedMountain?.name}"
                        )
                    },
                    // BAGIAN TEKTOK (Update ini)
                    onTektokClick = {
                        showSheet = false

                        // TODO: ISAN, NANTI GANTI BAGIAN INI KE NAVIGASI PETA (MAP)
                        // Sekarang yang ini lagi arahin ke Sensor dulu biar ga error pas ditest.
                        Toast.makeText(context, "Membuka Mode Tracking...", Toast.LENGTH_SHORT).show()

                        navController.navigate(NavRoutes.TestAltitude.route) {
                            popUpTo(NavRoutes.GoHike.route)
                        }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewAdventureScreenPreview() {
    PeakFitTheme {
        NewAdventureScreen(
            onNavigateBack = {},
            modifier = Modifier,
            navController = rememberNavController()
        )
    }
}