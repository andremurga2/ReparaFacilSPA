package com.example.reparafacil.ui.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.reparafacil.ui.screens.*

object Destinations {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val HOME = "home"
    const val SOLICITUD = "solicitud"
    const val PROFILE = "profile"
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Destinations.SPLASH) {
        composable(Destinations.LOGIN) { LoginScreen(navController) }
        composable(Destinations.PROFILE) { ProfileScreen(navController) }
    }
}
