package com.musaan0129.peakfit.ui.features.equipment

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.features.gohike.AdventureViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HikingEquipmentScreen(
    mountainId: String?,
    mountainName: String?,
    onNavigateBack: () -> Unit,
    onStartAdventure: () -> Unit,
    viewModel: AdventureViewModel = viewModel() // Inject ViewModel
) {
    // 1. Load data saat pertama kali layar dibuka
    LaunchedEffect(mountainId) {
        viewModel.loadEquipmentForMountain(mountainId)
    }

    // 2. Ambil data LIVE dari ViewModel
    val equipmentList = viewModel.currentEquipment
    val essentialItems = equipmentList.filter { it.isEssential }
    val optionalItems = equipmentList.filter { !it.isEssential }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.equipment_title)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_content_desc))
                    }
                }
            )
        },
        bottomBar = {
            Button(
                onClick = onStartAdventure,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(stringResource(R.string.start_adventure_btn))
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
                Column(Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = mountainName ?: stringResource(R.string.default_hike_name),
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = stringResource(R.string.equipment_instruction),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(24.dp))
                }
            }

            // --- LIST ESENSIAL ---
            item {
                Text(
                    text = stringResource(R.string.equipment_essential_title),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.error,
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

            // --- LIST OPSIONAL ---
            if (optionalItems.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.equipment_optional_title),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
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
    item: com.musaan0129.peakfit.ui.features.equipment.EquipmentItem,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 0.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = item.isChecked,
            onCheckedChange = onCheckedChange
        )
        Text(
            text = item.name,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}