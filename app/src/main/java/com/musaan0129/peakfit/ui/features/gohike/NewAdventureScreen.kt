package com.musaan0129.peakfit.ui.features.gohike

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.Alignment
import com.musaan0129.peakfit.navigation.NavRoutes
import com.musaan0129.peakfit.ui.theme.PeakFitTheme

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
    onSelectMountain: (Mountain) -> Unit
) {
    var selectedMountain by remember { mutableStateOf<Mountain?>(null) }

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
        // HAPUS: Blok bottomBar = { ... } dihapus dari sini
    ) { innerPadding ->

        // 1. GUNAKAN BOX SEBAGAI WADAH UTAMA
        Box(
            modifier = Modifier
                .padding(innerPadding) // Terapkan padding dari Scaffold (hanya untuk TopAppBar)
                .fillMaxSize()
        ) {
            // 2. DAFTAR GUNUNG DI LAPISAN BAWAH
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize() // Penuhi seluruh Box
                    .padding(horizontal = 16.dp),
                // Beri padding di bawah agar item terakhir tidak tertutup tombol
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                // ... (seluruh isi LazyColumn Anda tetap sama persis)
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
                                    onClick = { selectedMountain = mountain },
                                    label = { Text(mountain.name) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            // 3. TOMBOL MELAYANG DI LAPISAN ATAS
            Button(
                onClick = {
                    selectedMountain?.let { onSelectMountain(it) }
                },
                enabled = selectedMountain != null,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(text = "Confirm Selection")
            }


        }
    }
}

// Preview untuk layar baru Anda
@Preview(showBackground = true)
@Composable
fun NewAdventureScreenPreview() {
    PeakFitTheme {
        NewAdventureScreen(
            onNavigateBack = {},
            modifier = TODO(),
            onSelectMountain = TODO()
        )
    }
}