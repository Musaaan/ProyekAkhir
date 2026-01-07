package com.musaan0129.peakfit.ui.features.equipment

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.musaan0129.peakfit.ui.features.gohike.AdventureViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HikingEquipmentScreen(
    mountainId: String?,
    mountainName: String?,
    onNavigateBack: () -> Unit,
    onStartAdventure: () -> Unit,
    viewModel: AdventureViewModel = viewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        if (viewModel.currentEquipment.isEmpty()) {
            viewModel.loadEquipmentForMountain()
        }
    }

    val equipmentList = viewModel.currentEquipment
    val essentialItems = equipmentList.filter { it.isEssential }
    val optionalItems = equipmentList.filter { !it.isEssential }
    val isCamping = viewModel.isCampingMode

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Persiapan Alat") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    if (viewModel.validateEquipment()) {
                        onStartAdventure()
                    } else {
                        val message = if (isCamping)
                            "Mode Camping: Semua peralatan wajib harus dibawa demi keselamatan!"
                        else
                            "Mode Tek-tok: Peralatan wajib belum lengkap."

                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isCamping) Color(0xFFD32F2F) else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (isCamping) "SIAP MENDAKI (CAMPING)" else "SIAP MENDAKI (TEK-TOK)")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            item {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        text = mountainName ?: "Gunung Tidak Diketahui",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Pilih jenis pendakian Anda untuk menyesuaikan daftar bawaan.")

                    Spacer(Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.LightGray.copy(alpha = 0.3f)),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .padding(4.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (!isCamping) MaterialTheme.colorScheme.primary else Color.Transparent)
                                .clickable { viewModel.setTripMode(false) }, // Set False = Tektok
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "TEK-TOK (1 Hari)",
                                color = if (!isCamping) Color.White else Color.Gray,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .padding(4.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isCamping) Color(0xFFD32F2F) else Color.Transparent) // Merah untuk camping
                                .clickable { viewModel.setTripMode(true) }, // Set True = Camping
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "CAMPING (Inap)",
                                color = if (isCamping) Color.White else Color.Gray,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    // ------------------------------------------
                }
            }

            // --- HEADER ESENSIAL ---
            item {
                Text(
                    text = "PERLENGKAPAN WAJIB (${essentialItems.count { it.isChecked }}/${essentialItems.size})",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (isCamping) Color(0xFFD32F2F) else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            items(essentialItems) { item ->
                EquipmentCheckItem(
                    item = item,
                    onCheckedChange = { isChecked ->
                        viewModel.toggleEquipmentCheck(item.id, isChecked)
                    }
                )
            }

            // --- HEADER OPSIONAL ---
            if (optionalItems.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "OPSIONAL (Boleh tidak dibawa)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.Gray,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
                items(optionalItems) { item ->
                    EquipmentCheckItem(
                        item = item,
                        onCheckedChange = { isChecked ->
                            viewModel.toggleEquipmentCheck(item.id, isChecked)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun EquipmentCheckItem(
    item: EquipmentItem,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!item.isChecked) } // Agar bisa klik di teks juga
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = item.isChecked,
            onCheckedChange = null // null karena sudah di handle row clickable
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = item.name,
                style = MaterialTheme.typography.bodyLarge
            )
            if (item.isEssential) {
                Text(
                    text = "Wajib",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}