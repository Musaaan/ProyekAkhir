//package com.musaan0129.peakfit.ui.features.listadventure
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.shape.CornerSize
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.ModalBottomSheet
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.ColorFilter
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import com.musaan0129.peakfit.R
//import com.musaan0129.peakfit.ui.theme.PeakFitTheme
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun AdventureDetailTime(
//    adventure: Adventure?,
//    onDismiss: () -> Unit
//) {
//    if (adventure != null) {
//        ModalBottomSheet(
//            onDismissRequest = { onDismiss() },
//            shape = MaterialTheme.shapes.large.copy(
//                topStart = CornerSize(24.dp),
//                topEnd = CornerSize(24.dp)
//            )
//        ) {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(24.dp)
//            ) {
//                Text(
//                    text = "Anda telah berhasil mendaki selama",
//                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
//                )
//                Spacer(modifier = Modifier.height(16.dp))
//
//                DetailTime(
//                    icon = R.drawable.outline_timer_24,
//                    title = "Ketinggian Puncak",
//                    description = adventure.durasi1
//                )
//                DetailTime(
//                    icon = R.drawable.outline_timer_24,
//                    title = "Ketinggian Puncak",
//                    description = adventure.durasi2
//                )
//                DetailTime(
//                    icon = R.drawable.outline_timer_24,
//                    title = "Ketinggian Puncak",
//                    description = adventure.durasi3
//                )
//                DetailTime(
//                    icon = R.drawable.outline_timer_24,
//                    title = "Ketinggian Puncak",
//                    description = adventure.durasiPuncak
//                )
//            }
//        }
//    }
//}
//
//    @Composable
//    fun DetailTime(
//        icon: Int,
//        title: String,
//        description: String,
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 8.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Image(
//                painter = painterResource(id = icon),
//                contentDescription = title,
//                modifier = Modifier
//                    .size(40.dp)
//                    .padding(end = 12.dp),
//                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurfaceVariant)
//            )
//            Column {
//                Text(
//                    text = title,
//                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
//                )
//                Text(
//                    text = description,
//                    style = MaterialTheme.typography.bodySmall,
//                    color = MaterialTheme.colorScheme.onSurfaceVariant
//                )
//            }
//        }
//    }
//
//@Preview(showBackground = true)
//@Composable
//fun AdventureDetailTimePreview() {
//    PeakFitTheme {
//        AdventureDetailSheet(
//            adventure = Adventure(
//                id = 1,
//                namaGunung = "Gunung Guntur",
//                tanggal = "22 Oktober 2025",
//                type = AdventureType.ONE_DAY,
//                nilaiPuncak = 2249,
//                durasiKeseluruhan = "6 jam 20 menit",
//                durasi1 = "6 jam 20 menit",
//                durasi2 = "6 jam 20 menit",
//                durasi3 = "6 jam 20 menit",
//                durasiPuncak = "6 jam 20 menit",
//                step = 11000,
//                calories = 950
//            ),
//            onDismiss = {}
//        )
//    }
//}