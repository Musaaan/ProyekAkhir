package com.musaan0129.peakfit.ui.features.listadventure

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListAdventureScreen() {
    var selectedAdventure by remember { mutableStateOf<Adventure?>(null) }

    rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var showSheet by remember { mutableStateOf(false) }
    var showTimeDetails by remember { mutableStateOf(false) }


    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn {
            items(DummyAdventure.getDummyData()) { adventure ->
                ListAdventureItem(
                    adventure = adventure,
                    onClick = {
                        selectedAdventure = adventure
                        showSheet = true
                    }
                )
            }
        }

        // Munculkan BottomSheet
        if (showSheet && selectedAdventure != null) {
            AdventureDetailSheet(
                adventure = selectedAdventure,
                onDismiss = { showSheet = false}
            )
        }
        if (showTimeDetails) {
            AdventureDetailTime(
                adventure = Adventure(1, "Guntur", 2500, "22 Oktober 2025", "3 jam 21 menit","43 menit","50 menit","47 menit","56 menit", 14200, 720,
                    AdventureType.CAMP),
                onDismiss = {
                    showTimeDetails = false
                }
            )
        }
    }
}
