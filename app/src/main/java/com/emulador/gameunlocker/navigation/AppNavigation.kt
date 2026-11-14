package com.emulador.gameunlocker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.graphics.Color
import com.emulador.gameunlocker.data.content.CompetitiveMapRepository
import com.emulador.gameunlocker.ui.screens.LanguageSelectionScreen
import com.emulador.gameunlocker.ui.screens.EarnPointsScreen
import com.emulador.gameunlocker.ui.screens.SensitivityScreen
import com.emulador.gameunlocker.ui.screens.HomeScreen
import com.emulador.gameunlocker.ui.screens.HomeViewModel
import com.emulador.gameunlocker.ui.screens.JujutsuKaisenScreen
import com.emulador.gameunlocker.ui.screens.RankingScreen
import com.emulador.gameunlocker.ui.screens.DiamondsScreen
import com.emulador.gameunlocker.ui.screens.MacrosScreen
import com.emulador.gameunlocker.ui.screens.SkinsScreen
import com.emulador.gameunlocker.ui.screens.MemoryMatchGameScreen
import com.emulador.gameunlocker.ui.screens.ReflexGameScreen
import com.emulador.gameunlocker.ui.screens.PrivacyPolicyScreen
import com.emulador.gameunlocker.ui.screens.DailyRewardScreen
import com.emulador.gameunlocker.ui.screens.TargetShooterGameScreen
import com.emulador.gameunlocker.ui.screens.MiniGamesMenuScreen
import com.emulador.gameunlocker.ui.screens.LootCrateScreen
import com.emulador.gameunlocker.ui.screens.SquadEvolutionGameScreen
import com.emulador.gameunlocker.ui.screens.CharactersMenuScreen
import com.emulador.gameunlocker.ui.screens.CharacterDetailScreen
import com.emulador.gameunlocker.ui.screens.Character
import com.emulador.gameunlocker.ui.screens.MapsMenuScreen
import com.emulador.gameunlocker.ui.screens.VehiclesScreen
import com.emulador.gameunlocker.ui.screens.PetsScreen
import com.emulador.gameunlocker.ui.screens.TipsScreen
import com.emulador.gameunlocker.ui.screens.WeaponsMenuScreen
import com.emulador.gameunlocker.ui.screens.WeaponCategoryScreen
import com.emulador.gameunlocker.ui.screens.WeaponDetailScreen
import com.emulador.gameunlocker.ui.screens.WeaponCategory
import com.emulador.gameunlocker.ui.screens.Weapon
import com.emulador.gameunlocker.ui.screens.getWeaponById
import com.emulador.gameunlocker.ui.screens.MapDetailScreen
import com.emulador.gameunlocker.ui.screens.MapHotDropsScreen
import com.emulador.gameunlocker.ui.screens.MapLootScreen
import com.emulador.gameunlocker.ui.screens.MapRotationsScreen
import com.emulador.gameunlocker.ui.screens.DailyCodesScreen
import com.emulador.gameunlocker.ui.screens.RecoverAccountScreen
import com.emulador.gameunlocker.ui.extras.ExtrasHubScreen
import com.emulador.gameunlocker.ui.guides.GuidesHubScreen
import com.emulador.gameunlocker.ui.rewards.RewardsHubScreen
import com.emulador.gameunlocker.ui.training.TrainingHubScreen
import com.emulador.gameunlocker.data.LanguageManager
import androidx.hilt.navigation.compose.hiltViewModel


import com.emulador.gameunlocker.ui.screens.AccountsScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    // Check if language has been selected
    val languageManager: LanguageManager = hiltViewModel<AppNavigationViewModel>().languageManager
    val appViewModel: AppNavigationViewModel = hiltViewModel()
    val adMobManager = appViewModel.adMobManager
    val context = androidx.compose.ui.platform.LocalContext.current

    fun showInterstitial(onNext: () -> Unit) {
        val activity = context.findActivity()
        if (activity != null) {
            adMobManager.showInterstitialAd(activity) {
                onNext()
            }
        } else {
            onNext()
        }
    }

    // Forced to always start at Language Selection as requested by user
    val startDestination = Screen.LanguageSelection.route
    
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
                onNavigateToGuides = { navController.navigate(Screen.GuidesHub.route) },
                onNavigateToTraining = { navController.navigate(Screen.TrainingHub.route) },
                onNavigateToRewards = { navController.navigate(Screen.RewardsHub.route) },
                onNavigateToExtras = { navController.navigate(Screen.ExtrasHub.route) },
                onNavigateToAccounts = { navController.navigate(Screen.Accounts.route) },
                onNavigateToJujutsuKaisen = { navController.navigate(Screen.JujutsuKaisen.route) },
                onNavigateToWeapons = { 
                    showInterstitial {
                         navController.navigate(Screen.WeaponsMenu.route)
                    }
                },
                onNavigateToSkins = { navController.navigate(Screen.Skins.route) },
                onNavigateToMiniGames = { 
                    showInterstitial {
                        navController.navigate(Screen.MiniGames.route) 
                    }
                },
                onNavigateToEarnPoints = { navController.navigate(Screen.EarnPoints.route) },
                onNavigateToPrivacyPolicy = { navController.navigate(Screen.PrivacyPolicy.route) },
                onNavigateToDailyReward = { navController.navigate(Screen.DailyReward.route) },
                onNavigateToDailyCodes = { navController.navigate(Screen.DailyCodes.route) },
                onNavigateToRecoverAccount = { navController.navigate(Screen.RecoverAccount.route) },
                onNavigateToCharacters = { 
                    showInterstitial {
                        navController.navigate(Screen.Characters.route) 
                    }
                },
                onNavigateToMaps = { 
                    showInterstitial {
                        navController.navigate(Screen.Maps.route) 
                    }
                },
                onNavigateToVehicles = { navController.navigate(Screen.Vehicles.route) },
                onNavigateToPets = { navController.navigate(Screen.Pets.route) },
                onNavigateToRanking = { navController.navigate(Screen.Ranking.route) },
                onNavigateToTips = { navController.navigate(Screen.Tips.route) },
                onNavigateToDiamonds = { navController.navigate(Screen.Diamonds.route) },
                onNavigateToMacros = { navController.navigate(Screen.Macros.route) },
                onNavigateToGlossary = { navController.navigate(Screen.Glossary.route) },
                onNavigateBack = {
                    navController.navigate(Screen.LanguageSelection.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Accounts.route) {
            AccountsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.GuidesHub.route) {
            val points by hiltViewModel<HomeViewModel>().points.collectAsState()
            GuidesHubScreen(
                points = points,
                onBack = { navController.popBackStack() },
                onSensitivity = { navController.navigate(Screen.Sensitivity.route) },
                onWeapons = {
                    showInterstitial {
                        navController.navigate(Screen.WeaponsMenu.route)
                    }
                },
                onMaps = {
                    showInterstitial {
                        navController.navigate(Screen.Maps.route)
                    }
                },
                onCharacters = {
                    showInterstitial {
                        navController.navigate(Screen.Characters.route)
                    }
                },
                onTips = { navController.navigate(Screen.Tips.route) },
                onTraining = { navController.navigate(Screen.TrainingHub.route) }
            )
        }

        composable(Screen.TrainingHub.route) {
            val points by hiltViewModel<HomeViewModel>().points.collectAsState()
            TrainingHubScreen(
                points = points,
                onBack = { navController.popBackStack() },
                onSensitivity = { navController.navigate(Screen.Sensitivity.route) },
                onTargetShooter = { navController.navigate(Screen.TargetShooter.route) },
                onReflexTest = { navController.navigate(Screen.ReflexTest.route) },
                onMiniGames = {
                    showInterstitial {
                        navController.navigate(Screen.MiniGames.route)
                    }
                }
            )
        }

        composable(Screen.RewardsHub.route) {
            val points by hiltViewModel<HomeViewModel>().points.collectAsState()
            RewardsHubScreen(
                points = points,
                onBack = { navController.popBackStack() },
                onEarnPoints = { navController.navigate(Screen.EarnPoints.route) },
                onDailyReward = { navController.navigate(Screen.DailyReward.route) },
                onDailyCodes = { navController.navigate(Screen.DailyCodes.route) },
                onRanking = { navController.navigate(Screen.Ranking.route) }
            )
        }

        composable(Screen.ExtrasHub.route) {
            val points by hiltViewModel<HomeViewModel>().points.collectAsState()
            ExtrasHubScreen(
                points = points,
                onBack = { navController.popBackStack() },
                onAccounts = { navController.navigate(Screen.Accounts.route) },
                onSkins = { navController.navigate(Screen.Skins.route) },
                onDiamonds = { navController.navigate(Screen.Diamonds.route) },
                onMacros = { navController.navigate(Screen.Macros.route) },
                onCollab = { navController.navigate(Screen.JujutsuKaisen.route) },
                onPrivacy = { navController.navigate(Screen.PrivacyPolicy.route) }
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
                adMobManager = adMobManager,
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
            val map = CompetitiveMapRepository().mapDetail(mapId)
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

        composable(Screen.Glossary.route) {
            val points by hiltViewModel<HomeViewModel>().points.collectAsState()
            com.emulador.gameunlocker.ui.glossary.GlossaryScreen(
                points = points,
                onBack = { navController.popBackStack() }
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
            val weapon = getWeaponById(weaponId) ?: Weapon("m4a1", com.emulador.gameunlocker.R.string.weapon_m4a1, 53, 56, 77, 30, listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B)))
            WeaponDetailScreen(
                weapon = weapon,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

fun android.content.Context.findActivity(): android.app.Activity? {
    var context = this
    while (context is android.content.ContextWrapper) {
        if (context is android.app.Activity) return context
        context = context.baseContext
    }
    return null
}
