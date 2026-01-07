//package com.musaan0129.peakfit.ui.features.gohike
//
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.CornerSize
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import com.musaan0129.peakfit.R
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MountainDetailSheet(
//    mountain: Mountain?,
//    provinceName: String?,
//    onDismiss: () -> Unit,
//    onCampingClick: () -> Unit,
//    onTektokClick: () -> Unit
//) {
//    if (mountain != null) {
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
//                    .padding(horizontal = 24.dp)
//                    .padding(bottom = 32.dp)
//            ) {
//                // Judul Provinsi
//                Text(
//                    text = provinceName ?: "Indonesia",
//                    style = MaterialTheme.typography.labelLarge,
//                    color = MaterialTheme.colorScheme.primary
//                )
//
//                // Nama Gunung
//                Text(
//                    text = mountain.name,
//                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
//                )
//
//                Spacer(modifier = Modifier.height(8.dp))
//
//                // Deskripsi Bahasa Indonesia
//                Text(
//                    text = "${stringResource(R.string.mountain_desc_prefix)} ${mountain.name} ${stringResource(R.string.mountain_desc_suffix)}",
//                    style = MaterialTheme.typography.bodyMedium,
//                    color = MaterialTheme.colorScheme.onSurfaceVariant
//                )
//
//                Spacer(modifier = Modifier.height(32.dp))
//
//                // --- TOMBOL PILIHAN ---
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.spacedBy(16.dp)
//                ) {
//                    // Tombol Kiri: Tektok
//                    OutlinedButton(
//                        onClick = onTektokClick,
//                        modifier = Modifier
//                            .weight(1f)
//                            .height(50.dp)
//                    ) {
//                        Text(text = stringResource(R.string.tektok_btn))
//                    }
//
//                    // Tombol Kanan: Kamping
//                    Button(
//                        onClick = onCampingClick,
//                        modifier = Modifier
//                            .weight(1f)
//                            .height(50.dp)
//                    ) {
//                        Text(text = stringResource(R.string.camping_btn))
//                    }
//                }
//            }
//        }
//    }
//}