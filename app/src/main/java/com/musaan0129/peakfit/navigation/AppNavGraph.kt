package com.musaan0129.peakfit.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.musaan0129.peakfit.ui.features.calories.CaloriesScreen
import com.musaan0129.peakfit.ui.features.gohike.GoHikeScreen
import com.musaan0129.peakfit.ui.features.gohike.NewAdventureScreen
import com.musaan0129.peakfit.ui.features.listadventure.ListAdventureScreen
import com.musaan0129.peakfit.ui.features.map.MapScreen
import com.musaan0129.peakfit.ui.features.map.MainViewModel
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

        composable(route = NavRoutes.CaloriesBurn.route) {
            CaloriesScreen()
        }

        composable(route = NavRoutes.Profile.route) {
            ProfileScreen()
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
    }
}