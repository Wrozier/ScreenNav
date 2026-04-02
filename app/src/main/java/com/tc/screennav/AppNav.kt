package com.tc.screennav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


sealed class Screen(val route: String){
    data object Home : Screen("home")
    data object Profile : Screen("profile")
}



@Composable
fun AppNav() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)

        }

        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)

        }

    }
}
