package com.example.ffguide.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ffguide.ui.screens.LanguageSelectionScreen
import com.example.ffguide.ui.screens.SensitivityScreen
import com.example.ffguide.ui.screens.HomeScreen
import com.example.ffguide.ui.screens.WeaponsScreen
import com.example.ffguide.ui.screens.SkinsScreen
import com.example.ffguide.ui.screens.MemoryMatchGameScreen
import com.example.ffguide.ui.screens.ReflexGameScreen
import com.example.ffguide.ui.screens.PrivacyPolicyScreen
import com.example.ffguide.ui.screens.DailyRewardScreen
import com.example.ffguide.ui.screens.TargetShooterGameScreen
import com.example.ffguide.ui.screens.MiniGamesMenuScreen
import com.example.ffguide.ui.screens.LootCrateScreen
import com.example.ffguide.ui.screens.SquadEvolutionGameScreen

sealed class Screen(val route: String) {
    object LanguageSelection : Screen("language_selection")
    object Home : Screen("home")
    object Sensitivity : Screen("sensitivity")
    object Weapons : Screen("weapons")
    object Skins : Screen("skins")
    object MiniGames : Screen("mini_games")
    object MemoryMatch : Screen("memory_match")
    object ReflexTest : Screen("reflex_test")
    object PrivacyPolicy : Screen("privacy_policy")
    object DailyReward : Screen("daily_reward")
    object TargetShooter : Screen("target_shooter")
    object LootCrate : Screen("loot_crate")
    object SquadEvolution : Screen("squad_evolution")
}

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.LanguageSelection.route
    ) {
        composable(Screen.LanguageSelection.route) {
            LanguageSelectionScreen(
                onLanguageSelected = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.LanguageSelection.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToSensitivity = { navController.navigate(Screen.Sensitivity.route) },
                onNavigateToWeapons = { navController.navigate(Screen.Weapons.route) },
                onNavigateToSkins = { navController.navigate(Screen.Skins.route) },
                onNavigateToMiniGames = { navController.navigate(Screen.MiniGames.route) },
                onNavigateToPrivacyPolicy = { navController.navigate(Screen.PrivacyPolicy.route) },
                onNavigateToDailyReward = { navController.navigate(Screen.DailyReward.route) }
            )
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
        
        composable(Screen.MiniGames.route) {
            MiniGamesMenuScreen(
                onNavigateToMemoryMatch = { navController.navigate(Screen.MemoryMatch.route) },
                onNavigateToReflexTest = { navController.navigate(Screen.ReflexTest.route) },
                onNavigateToTargetShooter = { navController.navigate(Screen.TargetShooter.route) },
                onNavigateToLootCrate = { navController.navigate(Screen.LootCrate.route) },
                onNavigateToSquadEvolution = { navController.navigate(Screen.SquadEvolution.route) },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.MemoryMatch.route) {
            MemoryMatchGameScreen()
        }

        composable(Screen.ReflexTest.route) {
            ReflexGameScreen()
        }

        composable(Screen.PrivacyPolicy.route) {
            PrivacyPolicyScreen()
        }

        composable(Screen.DailyReward.route) {
            DailyRewardScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.TargetShooter.route) {
            TargetShooterGameScreen()
        }

        composable(Screen.LootCrate.route) {
            LootCrateScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SquadEvolution.route) {
            SquadEvolutionGameScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
