package com.musaan0129.peakfit.ui.features.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.firebase.ui.auth.AuthUI
import com.google.firebase.auth.FirebaseAuth
import com.musaan0129.peakfit.navigation.NavRoutes


@Composable
fun ProfileScreen(
    appViewModel: AppViewModel = viewModel()
    navController: NavHostController,
) {
    val user by appViewModel.userFlow.collectAsState()
    val stats by appViewModel.userStats.collectAsState()
    val context = LocalContext.current
    val user = FirebaseAuth.getInstance().currentUser
    val name = user?.displayName ?: "Nama tidak ditemukan"
    val email = user?.email ?: "Email tidak ditemukan"
    val photoUrl = user?.photoUrl

    Column(modifier = Modifier.fillMaxSize()) {
        AppBarWithLogout(appName = R.string.app_name)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F4F8))
            .padding(16.dp)
    ) {

        // APP BAR

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {navController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    modifier = Modifier.size(28.dp)
                )
            }
            Text(
                text = "PeakFit",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
        }

        // USER CARD

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // FOTO PROFIL FIREBASE

                AsyncImage(
                    model = photoUrl,
                    contentDescription = "Foto Profil",
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text(email, fontSize = 14.sp, color = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // STATISTIC CARDS

        Row(
            Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,

        ) {
            StatCard(Icons.Default.LocalFireDepartment, "Kalori", "200.000 Kal")
            StatCard(
                icon = Icons.AutoMirrored.Filled.DirectionsWalk,
                title = "Puncak",
                value = "5",
                onClick = {
                    navController.navigate(NavRoutes.ListAdventure.route)
                }
            )


            StatCard(Icons.Default.Terrain, "Tertinggi", "2.025 mdpl")
        }

        Spacer(modifier = Modifier.height(30.dp))

        // PROFILE DETAILS

        user?.let {
            UserProfileCard(user = it, modifier = Modifier.padding(16.dp))

            Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                ProfileStatItem(value = "${stats["totalDistance"] ?: 0.0} km", label = "Jarak")
                ProfileStatItem(value = "${stats["totalHikes"] ?: 0}x", label = "Mendaki")
                ProfileStatItem(value = stats["tier"]?.toString() ?: "-", label = "Tier")
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Profil Pendaki",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                            )

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFE3F2FD))
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                                    .clickable { navController.navigate("edit_profile") }
                            ) {
                                Text(
                                    "Edit",
                                    color = Color(0xFF1976D2),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                DetailItem(Icons.Default.Person, "Nama Lengkap", name)
                DetailItem(Icons.Default.Email, "Email", email)
                DetailItem(Icons.Default.DateRange, "Mendaki sejak", "Januari 2045")
                DetailItem(Icons.AutoMirrored.Filled.TrendingUp, "Tingkat Pengalaman", "Master")

            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // LOGOUT BUTTON

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(8)),
            contentAlignment = Alignment.Center,
        ) {
            Button(
                onClick = {
                    AuthUI.getInstance().signOut(context)
                }
            ) {
                Text(
                    "KELUAR",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun StatCard(
    icon: ImageVector,
    title: String,
    value: String,
    onClick: (() -> Unit)? = null
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .width(110.dp)
            .aspectRatio(1f)
            .let {
                if (onClick != null) it.clickable { onClick() } else it
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(35.dp))
            Text(title, fontSize = 14.sp)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun ProfileStatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
    }
}



@Composable
fun DetailItem(icon: ImageVector, title: String, value: String) {
    Row(
        modifier = Modifier.padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, Modifier.size(28.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(value, fontSize = 14.sp, color = Color.Gray)
        }
    }
}

@Preview(showBackground = true, name = "Profile Screen Preview")
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(
        navController = rememberNavController(),
    )
}