package com.musaan0129.peakfit.ui.features.listadventure

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListAdventureScreen(
    viewModel: ListAdventureViewModel = viewModel() // Inject ViewModel baru
) {
    val adventures by viewModel.activities.collectAsState() // Ambil dari Firebase
    var selectedAdventure by remember { mutableStateOf<Adventure?>(null) }
    var showSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Riwayat Pendakian") })
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            if (adventures.isEmpty()) {
                Text("Belum ada riwayat pendakian.", modifier = Modifier.padding(16.dp))
            } else {
                LazyColumn {
                    items(adventures) { adventure ->
                        ListAdventureItem(
                            adventure = adventure,
                            onClick = {
                                selectedAdventure = adventure
                                showSheet = true
                            }
                        )
                    }
                }
            }

            if (showSheet && selectedAdventure != null) {
                AdventureDetailSheet(
                    adventure = selectedAdventure!!,
                    onDismiss = {
                        showSheet = false
                        selectedAdventure = null
                    }
                )
            }
        }
    }
}