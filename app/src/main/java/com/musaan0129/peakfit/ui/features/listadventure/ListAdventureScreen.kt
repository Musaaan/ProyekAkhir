package com.musaan0129.peakfit.ui.listadventure

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.musaan0129.peakfit.ui.features.listadventure.DummyAdventure
import com.musaan0129.peakfit.ui.features.listadventure.ListAdventureItem

@Composable
fun ListAdventureScreen() {
    val adventures = DummyAdventure.getDummyData()

    if (adventures.isEmpty()) {
        Text(
            text = "Belum ada aktivitas pendakian",
            modifier = Modifier.fillMaxSize(),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    } else {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(adventures) { adventure ->
                ListAdventureItem(adventure = adventure)
            }
        }
    }
}
