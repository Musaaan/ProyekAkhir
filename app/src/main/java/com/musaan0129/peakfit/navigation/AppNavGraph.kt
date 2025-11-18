package com.musaan0129.peakfit.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.musaan0129.peakfit.ui.features.calories.CaloriesScreen
import com.musaan0129.peakfit.ui.features.gohike.GoHikeScreen
import com.musaan0129.peakfit.ui.features.gohike.NewAdventureScreen
import com.musaan0129.peakfit.ui.features.profile.ProfileScreen
import com.musaan0129.peakfit.ui.listadventure.ListAdventureScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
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
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}