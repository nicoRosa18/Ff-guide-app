package com.ombustudios.emuladorjuegosprro.data

import androidx.compose.ui.graphics.Color
import com.ombustudios.emuladorjuegosprro.ui.theme.*

enum class Rarity(val color: Color, val labelRes: Int) {
    COMMON(RarityCommon, com.ombustudios.emuladorjuegosprro.R.string.rarity_common),
    RARE(RarityRare, com.ombustudios.emuladorjuegosprro.R.string.rarity_rare),
    EPIC(RarityEpic, com.ombustudios.emuladorjuegosprro.R.string.rarity_epic),
    LEGENDARY(RarityLegendary, com.ombustudios.emuladorjuegosprro.R.string.rarity_legendary),
    MYTHIC(RarityMythic, com.ombustudios.emuladorjuegosprro.R.string.rarity_mythic)
}

enum class ContentType(val titleRes: Int) {
    BUNDLE(com.ombustudios.emuladorjuegosprro.R.string.type_bundles),
    GUN_SKIN(com.ombustudios.emuladorjuegosprro.R.string.type_gun_skins),
    EMOTE(com.ombustudios.emuladorjuegosprro.R.string.type_emotes),
    BACKPACK(com.ombustudios.emuladorjuegosprro.R.string.type_backpacks)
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
