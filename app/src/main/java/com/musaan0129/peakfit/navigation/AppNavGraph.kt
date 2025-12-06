package com.musaan0129.peakfit.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.musaan0129.peakfit.ui.features.calories.CaloriesScreen
import com.musaan0129.peakfit.ui.features.altitude.TestAltitudeScreen
import com.musaan0129.peakfit.ui.features.gohike.GoHikeScreen
import com.musaan0129.peakfit.ui.features.gohike.NewAdventureScreen
import com.musaan0129.peakfit.ui.features.listadventure.ListAdventureScreen
import com.musaan0129.peakfit.ui.features.map.MapScreen
import com.musaan0129.peakfit.ui.features.profile.EditProfileScreen
import com.musaan0129.peakfit.ui.features.profile.ProfileScreen

@RequiresApi(Build.VERSION_CODES.Q)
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
                },
                onTestAltitudeClicked = {
                    navController.navigate(NavRoutes.TestAltitude.route)
                }
            )
        }
        composable(route = NavRoutes.CaloriesScreen.route) {
            CaloriesScreen()
        }
        composable(route = NavRoutes.Profile.route) {
            ProfileScreen(
                navController = navController,
            )
        }

        composable(route = NavRoutes.NewAdventure.route) {
            NewAdventureScreen(
                onNavigateBack = { navController.popBackStack() },
                onSelectMountain = { mountain ->
                    navController.navigate(
                        NavRoutes.Map.pass(mountain.xScale, mountain.yScale)
                    )
                }
            )
        }

        composable(
            route = NavRoutes.Map.route,
            arguments = listOf(
                navArgument("x") { type = NavType.FloatType },
                navArgument("y") { type = NavType.FloatType }
            )
        ) { backStackEntry ->
            val x = backStackEntry.arguments?.getFloat("x")!!.toDouble()
            val y = backStackEntry.arguments?.getFloat("y")!!.toDouble()

            MapScreen(
                xScale = x,
                yScale = y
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
    }
}
