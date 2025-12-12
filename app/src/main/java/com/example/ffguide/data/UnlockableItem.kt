package com.example.ffguide.data

import androidx.compose.ui.graphics.Color
import com.example.ffguide.ui.theme.*

enum class Rarity(val color: Color, val labelRes: Int) {
    COMMON(RarityCommon, com.example.ffguide.R.string.rarity_common),
    RARE(RarityRare, com.example.ffguide.R.string.rarity_rare),
    EPIC(RarityEpic, com.example.ffguide.R.string.rarity_epic),
    LEGENDARY(RarityLegendary, com.example.ffguide.R.string.rarity_legendary),
    MYTHIC(RarityMythic, com.example.ffguide.R.string.rarity_mythic)
}

enum class ContentType(val titleRes: Int) {
    BUNDLE(com.example.ffguide.R.string.type_bundles),
    GUN_SKIN(com.example.ffguide.R.string.type_gun_skins),
    EMOTE(com.example.ffguide.R.string.type_emotes),
    BACKPACK(com.example.ffguide.R.string.type_backpacks)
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
