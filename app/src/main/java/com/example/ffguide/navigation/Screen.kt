package com.example.ffguide.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Sensitivity : Screen("sensitivity")
    object Weapons : Screen("weapons")
    object Skins : Screen("skins")
    object LanguageSelection : Screen("language_selection")
}
