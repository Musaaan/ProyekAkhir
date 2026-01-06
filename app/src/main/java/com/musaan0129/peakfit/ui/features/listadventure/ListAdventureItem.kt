package com.musaan0129.peakfit.ui.features.listadventure

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.theme.PeakFitTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ListAdventureItem(
    adventure: Adventure,
    onClick: () -> Unit
) {
    // 1. Format Tanggal dari Timestamp (Long) ke String
    val formattedDate = remember(adventure.timestamp) {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        sdf.format(Date(adventure.timestamp))
    }

    val durationText = remember(adventure.durationSeconds) {
        val hours = adventure.durationSeconds / 3600
        val minutes = (adventure.durationSeconds % 3600) / 60
        if (hours > 0) "${hours}j ${minutes}m" else "${minutes}m"
    }

    val (iconRes, badgeColor) = when (adventure.type) {
        AdventureType.CAMPING -> Pair(R.drawable.outline_camping_24, Color(0xFFFF9800)) // Oranye
        AdventureType.TEKTOK -> Pair(R.drawable.outline_steps_24, Color(0xFF2196F3))   // Biru
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // --- BAGIAN KIRI: FOTO / ICON ---
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (!adventure.photoUrl.isNullOrEmpty()) {
                    // Jika ada URL foto, tampilkan foto
                    AsyncImage(
                        model = adventure.photoUrl,
                        contentDescription = "Foto Pendakian",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    // Jika tidak ada foto, tampilkan Icon Type
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // --- BAGIAN KANAN: DETAIL ---
            Column(
                modifier = Modifier.weight(1f)
            ) {
                // Header: Nama Gunung & Badge Tipe
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = adventure.mountainName,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        maxLines = 1,
                        modifier = Modifier.weight(1f)
                    )

                    // Badge Tipe (Camping/Tektok)
                    Surface(
                        color = badgeColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = adventure.type.name,
                            color = badgeColor,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Tanggal
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        modifier = Modifier.size(12.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = formattedDate, // Hasil format tanggal
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Statistik Kecil (Jarak & Kalori)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatChipSmall(
                        icon = Icons.AutoMirrored.Filled.DirectionsWalk,
                        text = "${String.format("%.1f", adventure.distanceMeters / 1000)} km"
                    )
                    StatChipSmall(
                        icon = Icons.Default.LocalFireDepartment,
                        text = "${adventure.caloriesBurned} kcal"
                    )
                }
            }
        }
    }
}

// Komponen Helper untuk Statistik Kecil
@Composable
fun StatChipSmall(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(14.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListAdventureItemPreview() {
    PeakFitTheme {
        ListAdventureItem(
            adventure = Adventure(
                id = "1",
                mountainName = "Gunung Merbabu",
                mountainId = "mt_merbabu",
                timestamp = System.currentTimeMillis(),
                durationSeconds = 14400,
                distanceMeters = 5400.0,
                steps = 8500,
                caloriesBurned = 1250,
                peakElevation = 3145,
                type = AdventureType.CAMPING,
                photoUrl = null
            ),
            onClick = {}
        )
    }
}