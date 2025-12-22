package com.ombustudios.emuladorjuegosprro.data

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

enum class LootRarity(val label: String, val color: Long, val weight: Int) {
    COMMON("Common", 0xFFB0B0B0, 60),
    RARE("Rare", 0xFF00D9FF, 30),
    EPIC("Epic", 0xFFBF40BF, 9),
    LEGENDARY("Legendary", 0xFFFFD700, 1)
}

data class LootItem(
    val id: String,
    val name: String,
    val rarity: LootRarity,
    val imageRes: Int = 0 // Placeholder for now
)

@Singleton
class LootCrateManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val pointsManager: PointsManager
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("loot_crate_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    
    private val _inventory = MutableStateFlow<List<LootItem>>(loadInventory())
    val inventory: StateFlow<List<LootItem>> = _inventory

    private val possibleItems = listOf(
        // Common
        LootItem("c1", "Basic Shirt", LootRarity.COMMON),
        LootItem("c2", "Combat Pants", LootRarity.COMMON),
        LootItem("c3", "Standard Boots", LootRarity.COMMON),
        LootItem("c4", "Cap", LootRarity.COMMON),
        
        // Rare
        LootItem("r1", "Camo Jacket", LootRarity.RARE),
        LootItem("r2", "Tactical Mask", LootRarity.RARE),
        LootItem("r3", "Golden Eagle", LootRarity.RARE),
        
        // Epic
        LootItem("e1", "Neon Samurai", LootRarity.EPIC),
        LootItem("e2", "Cyber Punk Set", LootRarity.EPIC),
        
        // Legendary
        LootItem("l1", "Dragon Master", LootRarity.LEGENDARY),
        LootItem("l2", "Phoenix Wings", LootRarity.LEGENDARY)
    )

    fun openCrate(cost: Int = 0): LootItem? {
        if (cost > 0) {
            if (!pointsManager.spendPoints(cost)) {
                return null
            }
        }

        val item = generateRandomItem()
        addToInventory(item)
        return item
    }

    private fun generateRandomItem(): LootItem {
        val totalWeight = LootRarity.values().sumOf { it.weight }
        var randomValue = Random.nextInt(totalWeight)
        
        var selectedRarity = LootRarity.COMMON
        for (rarity in LootRarity.values()) {
            randomValue -= rarity.weight
            if (randomValue < 0) {
                selectedRarity = rarity
                break
            }
        }
        
        val itemsOfRarity = possibleItems.filter { it.rarity == selectedRarity }
        return itemsOfRarity.random()
    }

    private fun addToInventory(item: LootItem) {
        val currentList = _inventory.value.toMutableList()
        currentList.add(item)
        _inventory.value = currentList
        saveInventory(currentList)
    }

    private fun saveInventory(items: List<LootItem>) {
        val json = gson.toJson(items)
        prefs.edit().putString("inventory", json).apply()
    }

    private fun loadInventory(): List<LootItem> {
        val json = prefs.getString("inventory", null) ?: return emptyList()
        val type = object : TypeToken<List<LootItem>>() {}.type
        return gson.fromJson(json, type)
    }
}
