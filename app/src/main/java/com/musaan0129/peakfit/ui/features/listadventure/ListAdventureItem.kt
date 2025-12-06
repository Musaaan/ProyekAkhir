package com.musaan0129.peakfit.ui.features.listadventure

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.theme.PeakFitTheme


@Composable
fun ListAdventureItem(adventure: Adventure, onClick: () -> Unit) {
    val iconRes = when (adventure.type) {
        AdventureType.CAMP -> R.drawable.outline_camping_24
        AdventureType.ONE_DAY -> R.drawable.outline_steps_24
    }

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = adventure.namaGunung,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = adventure.tanggal,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = "Jenis Pendakian",
                modifier = Modifier
                    .size(48.dp)
                    .padding(start = 8.dp),
                alignment = Alignment.CenterEnd,
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurfaceVariant)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ListAdventureItemPreview() {
    PeakFitTheme {
        AdventureDetailSheet(
            adventure = Adventure(
                id = 1,
                namaGunung = "Gunung Guntur",
                tanggal = "22 Oktober 2025",
                type = AdventureType.ONE_DAY,
                nilaiPuncak = 2249,
                durasiKeseluruhan = "6 jam 20 menit",
                durasi1 = "6 jam 20 menit",
                durasi2 = "6 jam 20 menit",
                durasi3 = "6 jam 20 menit",
                durasiPuncak = "6 jam 20 menit",
                step = 11000,
                calories = 950
            ),
            onDismiss = {}
        )
    }
}
