package com.musaan0129.peakfit.navigation

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.musaan0129.peakfit.ui.features.calories.CaloriesScreen
import com.musaan0129.peakfit.ui.features.altitude.TestAltitudeScreen
import com.musaan0129.peakfit.ui.features.equipment.HikingEquipmentScreen
import com.musaan0129.peakfit.ui.features.gohike.GoHikeScreen
import com.musaan0129.peakfit.ui.features.gohike.NewAdventureScreen
import com.musaan0129.peakfit.ui.features.listadventure.ListAdventureScreen
import com.musaan0129.peakfit.ui.features.map.MapScreen
import com.musaan0129.peakfit.ui.features.map.MainViewModel
import com.musaan0129.peakfit.ui.features.profile.EditProfileScreen
import com.musaan0129.peakfit.ui.features.profile.ProfileScreen

@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = viewModel() // Parameter ini bernama 'viewModel'
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.GoHike.route,
        modifier = modifier
    ) {
        composable(route = NavRoutes.ListAdventure.route) {
            ListAdventureScreen()
        }

        composable(route = NavRoutes.GoHike.route) {
            GoHikeScreen(
                onNewAdventureClicked = {
                    navController.navigate(NavRoutes.NewAdventure.route)
                }
            )
        }

        composable(route = NavRoutes.CaloriesScreen.route) {
            CaloriesScreen()
        }

        composable(route = NavRoutes.Profile.route) {
            ProfileScreen(
                navController = TODO(),
                appViewModel = TODO()
            )
        }

        composable(route = NavRoutes.NewAdventure.route) {
            NewAdventureScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                        onMapReadyToOpen = {
                    navController.navigate(NavRoutes.Map.route)
                }
            )
        }

        composable(route = NavRoutes.Map.route) {
            MapScreen(
                viewModel = viewModel,

                onFinished = {
                    navController.navigate(NavRoutes.ListAdventure.route) {
                        popUpTo(NavRoutes.Map.route) { inclusive = true }
                    }
                }
            )
        }
        composable(route = NavRoutes.EditProfile.route) {
            EditProfileScreen(navController)
        }

        composable(route = NavRoutes.TestAltitude.route) {
            TestAltitudeScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.HikingEquipment.route + "/{mountainId}/{mountainName}",
            arguments = listOf(
                navArgument("mountainId") { type = NavType.StringType },
                navArgument("mountainName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val context = LocalContext.current
            val mountainId = backStackEntry.arguments?.getString("mountainId")
            val mountainName = backStackEntry.arguments?.getString("mountainName")

            HikingEquipmentScreen(
                mountainId = mountainId,
                mountainName = mountainName,
                onNavigateBack = { navController.popBackStack() },
                onStartAdventure = {
                    // AKSI SAAT TOMBOL MULAI DIKLIK
                    Toast.makeText(context, "Pendakian Dimulai! Safe Trekking.", Toast.LENGTH_LONG).show()

                    // Pindah ke Layar Sensor (TestAltitude) seolah-olah mode aktif
                    navController.navigate(NavRoutes.TestAltitude.route) {
                        // Hapus history agar user tidak bisa back ke checklist
                        popUpTo(NavRoutes.GoHike.route)
                    }
                }
            )
        }
    }
}