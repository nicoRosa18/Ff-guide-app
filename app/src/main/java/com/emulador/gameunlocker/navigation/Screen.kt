package com.emulador.gameunlocker.navigation

sealed class Screen(val route: String) {
    object LanguageSelection : Screen("language_selection")
    object Home : Screen("home")
    object GuidesHub : Screen("guides_hub")
    object TrainingHub : Screen("training_hub")
    object RewardsHub : Screen("rewards_hub")
    object ExtrasHub : Screen("extras_hub")
    object Sensitivity : Screen("sensitivity")
    object Ranking : Screen("ranking")
    object Diamonds : Screen("diamonds")
    object Macros : Screen("macros")
    object Weapons : Screen("weapons")
    object Skins : Screen("skins")
    object JujutsuKaisen : Screen("jujutsu_kaisen")
    object MiniGames : Screen("mini_games")
    object MemoryMatch : Screen("memory_match")
    object ReflexTest : Screen("reflex_test")
    object PrivacyPolicy : Screen("privacy_policy")
    object DailyReward : Screen("daily_reward")
    object EarnPoints : Screen("earn_points")
    object DailyCodes : Screen("daily_codes")
    object RecoverAccount : Screen("recover_account")
    object TargetShooter : Screen("target_shooter")
    object LootCrate : Screen("loot_crate")
    object SquadEvolution : Screen("squad_evolution")
    object Characters : Screen("characters")
    object CharacterDetail : Screen("character_detail/{characterId}") {
        fun createRoute(characterId: String) = "character_detail/$characterId"
    }
    object Maps : Screen("maps")
    object MapDetail : Screen("map_detail/{mapId}") {
        fun createRoute(mapId: String) = "map_detail/$mapId"
    }
    object MapHotDrops : Screen("map_hotdrops/{mapId}") {
        fun createRoute(mapId: String) = "map_hotdrops/$mapId"
    }
    object MapLoot : Screen("map_loot/{mapId}") {
        fun createRoute(mapId: String) = "map_loot/$mapId"
    }
    object MapRotations : Screen("map_rotations/{mapId}") {
        fun createRoute(mapId: String) = "map_rotations/$mapId"
    }
    object Vehicles : Screen("vehicles")
    object Pets : Screen("pets")
    object Tips : Screen("tips")
    object Glossary : Screen("glossary")
    object Accounts : Screen("accounts")
    object WeaponsMenu : Screen("weapons_menu")
    object WeaponCategory : Screen("weapon_category/{categoryId}") {
        fun createRoute(categoryId: String) = "weapon_category/$categoryId"
    }
    object WeaponDetail : Screen("weapon_detail/{weaponId}") {
        fun createRoute(weaponId: String) = "weapon_detail/$weaponId"
    }
}
