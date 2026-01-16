package com.example.ffguide.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.graphics.Color
import com.example.ffguide.ui.screens.LanguageSelectionScreen
import com.example.ffguide.ui.screens.EarnPointsScreen
import com.example.ffguide.ui.screens.SensitivityScreen
import com.example.ffguide.ui.screens.HomeScreen
import com.example.ffguide.ui.screens.JujutsuKaisenScreen
import com.example.ffguide.ui.screens.RankingScreen
import com.example.ffguide.ui.screens.DiamondsScreen
import com.example.ffguide.ui.screens.MacrosScreen
import com.example.ffguide.ui.screens.SkinsScreen
import com.example.ffguide.ui.screens.MemoryMatchGameScreen
import com.example.ffguide.ui.screens.ReflexGameScreen
import com.example.ffguide.ui.screens.PrivacyPolicyScreen
import com.example.ffguide.ui.screens.DailyRewardScreen
import com.example.ffguide.ui.screens.TargetShooterGameScreen
import com.example.ffguide.ui.screens.MiniGamesMenuScreen
import com.example.ffguide.ui.screens.LootCrateScreen
import com.example.ffguide.ui.screens.SquadEvolutionGameScreen
import com.example.ffguide.ui.screens.CharactersMenuScreen
import com.example.ffguide.ui.screens.CharacterDetailScreen
import com.example.ffguide.ui.screens.Character
import com.example.ffguide.ui.screens.MapsMenuScreen
import com.example.ffguide.ui.screens.VehiclesScreen
import com.example.ffguide.ui.screens.PetsScreen
import com.example.ffguide.ui.screens.TipsScreen
import com.example.ffguide.ui.screens.WeaponsMenuScreen
import com.example.ffguide.ui.screens.WeaponCategoryScreen
import com.example.ffguide.ui.screens.WeaponDetailScreen
import com.example.ffguide.ui.screens.WeaponCategory
import com.example.ffguide.ui.screens.Weapon
import com.example.ffguide.ui.screens.getWeaponsForCategory
import com.example.ffguide.ui.screens.getWeaponById
import com.example.ffguide.ui.screens.MapDetailScreen
import com.example.ffguide.ui.screens.MapHotDropsScreen
import com.example.ffguide.ui.screens.MapLootScreen
import com.example.ffguide.ui.screens.MapRotationsScreen
import com.example.ffguide.ui.screens.FFMap
import com.example.ffguide.ui.screens.DailyCodesScreen
import com.example.ffguide.ui.screens.RecoverAccountScreen
import com.example.ffguide.data.LanguageManager
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme



@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    // Check if language has been selected
    val languageManager: LanguageManager = hiltViewModel<AppNavigationViewModel>().languageManager
    // Forced to always start at Language Selection as requested by user
    val startDestination = Screen.LanguageSelection.route
    /* Original logic
    val startDestination = if (languageManager.isLanguageSelected()) {
        Screen.Home.route
    } else {
        Screen.LanguageSelection.route
    }
    */
    
    NavHost(
        navController = navController,
        startDestination = startDestination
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
                onNavigateToJujutsuKaisen = { navController.navigate(Screen.JujutsuKaisen.route) },
                onNavigateToWeapons = { navController.navigate(Screen.WeaponsMenu.route) },
                onNavigateToSkins = { navController.navigate(Screen.Skins.route) },
                onNavigateToMiniGames = { navController.navigate(Screen.MiniGames.route) },
                onNavigateToEarnPoints = { navController.navigate(Screen.EarnPoints.route) },
                onNavigateToPrivacyPolicy = { navController.navigate(Screen.PrivacyPolicy.route) },
                onNavigateToDailyReward = { navController.navigate(Screen.DailyReward.route) },
                onNavigateToDailyCodes = { navController.navigate(Screen.DailyCodes.route) },
                onNavigateToRecoverAccount = { navController.navigate(Screen.RecoverAccount.route) },
                onNavigateToCharacters = { navController.navigate(Screen.Characters.route) },
                onNavigateToMaps = { navController.navigate(Screen.Maps.route) },
                onNavigateToVehicles = { navController.navigate(Screen.Vehicles.route) },
                onNavigateToPets = { navController.navigate(Screen.Pets.route) },
                onNavigateToRanking = { navController.navigate(Screen.Ranking.route) },
                onNavigateToTips = { navController.navigate(Screen.Tips.route) },
                onNavigateToDiamonds = { navController.navigate(Screen.Diamonds.route) },
                onNavigateToMacros = { navController.navigate(Screen.Macros.route) },
                onNavigateBack = {
                    navController.navigate(Screen.LanguageSelection.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        
        
        composable(Screen.Sensitivity.route) {
            SensitivityScreen()
        }

        composable(Screen.JujutsuKaisen.route) {
            JujutsuKaisenScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Ranking.route) {
            RankingScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Diamonds.route) {
            DiamondsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Macros.route) {
            MacrosScreen(onNavigateBack = { navController.popBackStack() })
        }
        
        composable(Screen.Skins.route) {
            SkinsScreen(onNavigateBack = { navController.popBackStack() })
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
            MemoryMatchGameScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.ReflexTest.route) {
            ReflexGameScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.PrivacyPolicy.route) {
            PrivacyPolicyScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.DailyReward.route) {
            DailyRewardScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.EarnPoints.route) {
            EarnPointsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.DailyCodes.route) {
            DailyCodesScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.RecoverAccount.route) {
            RecoverAccountScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.TargetShooter.route) {
            TargetShooterGameScreen(onNavigateBack = { navController.popBackStack() })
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

        composable(Screen.Characters.route) {
            CharactersMenuScreen(
                onCharacterClick = { character ->
                    navController.navigate(Screen.CharacterDetail.createRoute(character.id))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.CharacterDetail.route) { backStackEntry ->
            val characterId = backStackEntry.arguments?.getString("characterId") ?: ""
            val character = Character(characterId, "Character", "Ability", "Description", listOf(Color(0xFF00D9FF), Color(0xFF0099FF)))
            CharacterDetailScreen(
                character = character,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Maps.route) {
            MapsMenuScreen(
                onMapClick = { map ->
                    navController.navigate(Screen.MapDetail.createRoute(map.id))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.MapDetail.route) { backStackEntry ->
            val mapId = backStackEntry.arguments?.getString("mapId") ?: ""
            val map = FFMap(mapId, mapId.capitalize(), "Large", "Explore this map", listOf(Color(0xFF00D9FF), Color(0xFF0099FF)))
            MapDetailScreen(
                map = map,
                onHotDropsClick = { navController.navigate(Screen.MapHotDrops.createRoute(mapId)) },
                onLootClick = { navController.navigate(Screen.MapLoot.createRoute(mapId)) },
                onRotationsClick = { navController.navigate(Screen.MapRotations.createRoute(mapId)) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.MapHotDrops.route) { backStackEntry ->
            val mapId = backStackEntry.arguments?.getString("mapId") ?: ""
            MapHotDropsScreen(
                mapName = mapId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.MapLoot.route) { backStackEntry ->
            val mapId = backStackEntry.arguments?.getString("mapId") ?: ""
            MapLootScreen(
                mapName = mapId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.MapRotations.route) { backStackEntry ->
            val mapId = backStackEntry.arguments?.getString("mapId") ?: ""
            MapRotationsScreen(
                mapName = mapId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Vehicles.route) {
            VehiclesScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Pets.route) {
            PetsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Tips.route) {
            TipsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.WeaponsMenu.route) {
            WeaponsMenuScreen(
                onCategoryClick = { category ->
                    navController.navigate(Screen.WeaponCategory.createRoute(category.id))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.WeaponCategory.route) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            val category = WeaponCategory(categoryId, "Weapons", "Category weapons", listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B)))
            WeaponCategoryScreen(
                category = category,
                onWeaponClick = { weapon ->
                    navController.navigate(Screen.WeaponDetail.createRoute(weapon.id))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.WeaponDetail.route) { backStackEntry ->
            val weaponId = backStackEntry.arguments?.getString("weaponId") ?: ""
            val weapon = getWeaponById(weaponId) ?: Weapon("m4a1", com.example.ffguide.R.string.weapon_m4a1, 53, 56, 77, 30, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B)))
            WeaponDetailScreen(
                weapon = weapon,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
