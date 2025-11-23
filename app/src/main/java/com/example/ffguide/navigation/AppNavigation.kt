package com.example.ffguide.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ffguide.ui.screens.HomeScreen
import com.example.ffguide.ui.screens.LanguageSelectionScreen
import com.example.ffguide.ui.screens.SensitivityScreen
import com.example.ffguide.ui.screens.SkinsScreen
import com.example.ffguide.ui.screens.WeaponsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.LanguageSelection.route) {
        composable(Screen.LanguageSelection.route) {
            LanguageSelectionScreen(navController = navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Sensitivity.route) {
            SensitivityScreen()
        }
        composable(Screen.Weapons.route) {
            WeaponsScreen()
        }
        composable(Screen.Skins.route) {
            SkinsScreen()
        }
    }
}
