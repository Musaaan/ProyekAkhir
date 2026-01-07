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

// --- DATA DUMMY (HANYA GUNUNG GEDE) ---
val dummyMountainData = listOf(
    ProvinceGroup(
        provinceName = "Jawa Barat",
        mountains = listOf(
            Mountain("1", "Gede", -6.78, 106.98)
        )
    )
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
fun NewAdventureScreen(
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit,
    navController: NavController
) {
    val context = LocalContext.current

    // State Selection
    var selectedMountain by remember { mutableStateOf<Mountain?>(null) }
    var selectedProvinceName by remember { mutableStateOf<String?>(null) }
    var showSheet by remember { mutableStateOf(false) }

    // Hitung total gunung secara otomatis (Hasilnya pasti 1)
    val totalDestinations = remember { dummyMountainData.sumOf { it.mountains.size } }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Pilih Destinasi") },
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
                // TEXT JUMLAH DESTINASI
                item {
                    Text(
                        text = "$totalDestinations destinasi tersedia di Indonesia",
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 14.sp
                    )
                }

                // LIST GUNUNG
                dummyMountainData.forEach { provinceGroup ->
                    stickyHeader {
                        Text(
                            text = provinceGroup.provinceName,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.background)
                                .padding(vertical = 12.dp)
                        )
                    }
                    item {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            provinceGroup.mountains.forEach { mountain ->
                                val isSelected = selectedMountain == mountain
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        selectedMountain = mountain
                                        selectedProvinceName = provinceGroup.provinceName
                                        showSheet = true
                                    },
                                    label = { Text(mountain.name) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }

            // BOTTOM SHEET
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
                    // BAGIAN TEKTOK
                    onTektokClick = {
                        showSheet = false

                        // TODO: ISAN, NANTI GANTI BAGIAN INI KE NAVIGASI PETA (MAP)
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