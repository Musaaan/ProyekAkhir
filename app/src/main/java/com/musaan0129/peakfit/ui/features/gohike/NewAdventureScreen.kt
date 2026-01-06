package com.musaan0129.peakfit.ui.features.gohike

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.musaan0129.peakfit.ui.features.map.MainViewModel
import com.musaan0129.peakfit.ui.features.map.MapUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewAdventureScreen(
    viewModel: MainViewModel,
    onNavigateBack: () -> Unit,
    onMapReadyToOpen: () -> Unit
) {
    // PERBAIKAN: Ambil dari StateFlow 'mountains'
    val mountains by viewModel.mountains.collectAsState()
    val mapState by viewModel.mapUiState.collectAsState()

    LaunchedEffect(mapState) {
        if (mapState is MapUiState.Ready) {
            onMapReadyToOpen()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pilih Destinasi") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (mapState is MapUiState.Loading) {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Menyiapkan Peta Offline...", style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(mountains) { mountain ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                                .clickable {
                                    viewModel.selectAndLoadMountain(mountain)
                                },
                            elevation = CardDefaults.cardElevation(4.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = mountain.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(text = "Provinsi: ${mountain.province}")
                            }
                        }
                    }
                }
            }
        }
    }
}