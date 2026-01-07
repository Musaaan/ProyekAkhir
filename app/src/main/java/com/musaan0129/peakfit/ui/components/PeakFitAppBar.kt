package com.musaan0129.peakfit.ui.components

import android.content.res.Configuration
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.firebase.ui.auth.AuthUI
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.navigation.AppNavGraph
import com.musaan0129.peakfit.navigation.NavRoutes
import com.musaan0129.peakfit.ui.theme.PeakFitTheme

@RequiresApi(Build.VERSION_CODES.Q)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeakFitAppBar() {

    val navController = rememberNavController()
    val navItemList = listOf(
        NavItem(
            deskripsi = stringResource(R.string.list_adventure),
            icon = painterResource(R.drawable.baseline_format_list_bulleted_24),
            route = NavRoutes.ListAdventure.route
        ),
        NavItem(
            deskripsi = stringResource(R.string.go_hike),
            icon = painterResource(R.drawable.baseline_hiking_24),
            route = NavRoutes.GoHike.route
        ),
        NavItem(
            deskripsi = stringResource(R.string.calories_burn),
            icon = painterResource(R.drawable.outline_steps_24),
            route = NavRoutes.CaloriesScreen.route
        ),
    )

    PeakFitTheme {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination
        val currentRoute = currentDestination?.route

        // LOGIKA BARU UNTUK MENAMPILKAN BAR:
        // Tentukan rute mana saja yang BUKAN layar utama
        val isNonMainScreen = currentRoute == NavRoutes.Profile.route ||
                currentRoute == NavRoutes.NewAdventure.route ||
                currentRoute == NavRoutes.WellcomeScreen.route ||
                currentRoute == NavRoutes.Map.route

        val showBars = !isNonMainScreen

        Scaffold(
            modifier = Modifier.fillMaxSize(),

            // GANTI Logika 'if' di sini
            topBar = {
                if (showBars) {
                    TopAppBar(
                        title = {
                            Image(
                                painter = painterResource(R.drawable.logo_removebg_preview),
                                contentDescription = stringResource(R.string.app_name),
                                modifier = Modifier.size(65.dp),
                            )
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            scrolledContainerColor = Color.Unspecified,
                            navigationIconContentColor = Color.Unspecified,
                            titleContentColor = MaterialTheme.colorScheme.primary,
                            actionIconContentColor = Color.Unspecified
                        ),
                        actions = {
                            IconButton(onClick = {
                                navController.navigate(NavRoutes.Profile.route)
                            }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.outline_account_circle_24),
                                    contentDescription = "Profile",
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                            // GANTI IconButton kosong dengan LogoutAction
//                            LogoutAction()
                        }
                    )
                }
            },

            // GANTI Logika 'if' di sini juga
            bottomBar = {
                if (showBars) {
                    NavigationBar {
                        navItemList.forEach { navItem ->
                            NavigationBarItem(
                                selected = currentDestination?.hierarchy?.any {
                                    it.route == navItem.route
                                } == true,
                                onClick = {
                                    navController.navigate(navItem.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        painter = navItem.icon,
                                        contentDescription = "Icon",
                                    )
                                },
                                label = {
                                    Text(text = navItem.deskripsi)
                                }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            AppNavGraph(
                navController = navController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
private fun LogoutAction() {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    IconButton(onClick = { expanded = true }) {
//        Icon(
//            imageVector = Icons.Filled.MoreVert,
//            contentDescription = stringResource(R.string.lainnya),
//            // SARAN: Ubah tint ke secondary agar seragam
//            tint = MaterialTheme.colorScheme.secondary
//        )
//        DropdownMenu(
//            expanded = expanded,
//            onDismissRequest = { expanded = false}
//        ) {
//            DropdownMenuItem(
//                text = {
//                    Text(text = stringResource(id = R.string.logout))
//                },
//                onClick = {
//                    expanded = false
//                    AuthUI.getInstance().signOut(context)
//                }
//            )
//        }
    }
}

// ... (Preview tetap sama)
@RequiresApi(Build.VERSION_CODES.Q)
@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun PeakFitAppBarPreview() {
    PeakFitAppBar()
}
