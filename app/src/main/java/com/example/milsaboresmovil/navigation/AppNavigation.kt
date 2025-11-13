package com.example.milsaboresmovil.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.milsaboresmovil.ui.screen.LoginScreen

sealed class AppScreens(val route: String) {
    data object Login : AppScreens("login")
    data object Home : AppScreens("home")
}

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = AppScreens.Login.route
    ) {
        composable(AppScreens.Login.route) {
            LoginScreen(navController)
        }
        composable(AppScreens.Home.route) {
            // Placeholder para HomeScreen - se implementará después
            androidx.compose.material3.Text("Bienvenido a Mil Sabores")
        }
    }
}

