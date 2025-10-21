package com.musaan0129.peakfit.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.musaan0129.peakfit.ui.features.calories.CaloriesScreen
import com.musaan0129.peakfit.ui.features.gohike.GoHikeScreen
import com.musaan0129.peakfit.ui.features.listadventure.ListAdventureScreen
import com.musaan0129.peakfit.ui.features.profile.ProfileScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.GoHike.route,
        modifier = modifier
    ) {
        composable(route = Screen.ListAdventure.route) {
            ListAdventureScreen()
        }
        composable(route = Screen.GoHike.route) {
            GoHikeScreen(
                onNewAdventureClicked = {
                    // TODO: navController.navigate(Screen.NewAdventure.route)
                }
            )
        }
        composable(route = Screen.CaloriesBurn.route) {
            CaloriesScreen()
        }
        composable(route = Screen.Profile.route) {
            ProfileScreen()
        }
    }
}