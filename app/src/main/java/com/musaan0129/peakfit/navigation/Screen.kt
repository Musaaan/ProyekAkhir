package com.musaan0129.peakfit.navigation

sealed class Screen(val route: String) {
    // Rute Bottom Bar
    data object ListAdventure : Screen("list_adventure")
    data object GoHike : Screen("go_hike")
    data object CaloriesBurn : Screen("calories_burn")

    // Rute layar lain
    data object Profile : Screen("profile")
    data object NewAdventure : Screen("new_adventure")
}