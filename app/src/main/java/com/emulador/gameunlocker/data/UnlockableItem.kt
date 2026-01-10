package com.emulador.gameunlocker.data

import androidx.compose.ui.graphics.Color
import com.emulador.gameunlocker.ui.theme.*

enum class Rarity(val color: Color, val labelRes: Int) {
    COMMON(RarityCommon, com.emulador.gameunlocker.R.string.rarity_common),
    RARE(RarityRare, com.emulador.gameunlocker.R.string.rarity_rare),
    EPIC(RarityEpic, com.emulador.gameunlocker.R.string.rarity_epic),
    LEGENDARY(RarityLegendary, com.emulador.gameunlocker.R.string.rarity_legendary),
    MYTHIC(RarityMythic, com.emulador.gameunlocker.R.string.rarity_mythic)
}

enum class ContentType(val titleRes: Int) {
    BUNDLE(com.emulador.gameunlocker.R.string.type_bundles),
    GUN_SKIN(com.emulador.gameunlocker.R.string.type_gun_skins),
    EMOTE(com.emulador.gameunlocker.R.string.type_emotes),
    BACKPACK(com.emulador.gameunlocker.R.string.type_backpacks)
}

data class UnlockableItem(
    val id: String,
    val nameRes: Int,
    val descriptionRes: Int,
    val type: ContentType,
    val rarity: Rarity,
    val requiredAds: Int,
    val imageRes: Int? = null 
)
