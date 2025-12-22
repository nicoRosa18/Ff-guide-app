package com.ombustudios.emuladorjuegosprro.data

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UnlockManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("unlock_prefs", Context.MODE_PRIVATE)
    
    // Map of ItemID -> Ads Watched Count
    private val _unlockProgress = MutableStateFlow<Map<String, Int>>(getUnlockProgressFromPrefs())
    val unlockProgress: StateFlow<Map<String, Int>> = _unlockProgress

    // Expose simply the set of items that have any progress (or fully unlocked if we track that separately)
    // For SensitivityScreen, we treat "unlocked" as present in the map with a specific value or just present if we use a boolean flag.
    // Let's implement fully unlocked items as those with a special high value or just track them.
    // For simplicity, let's say unlockItem sets progress to 999.
    
    // Derived flow for simple "is unlocked" checks (assuming existence in map implies interaction, but we need 100% unlocked)
    // Actually, SensitivityScreen expects a Set<String>.
    // Let's add a separate Set for manually unlocked items via points (distinct from ad progress).
    // Or unify them.
    
    private val _unlockedItems = MutableStateFlow<Set<String>>(getUnlockedSetFromPrefs())
    val unlockedItems: StateFlow<Set<String>> = _unlockedItems

    fun getProgress(itemId: String): Int {
        return _unlockProgress.value[itemId] ?: 0
    }

    fun isUnlocked(item: UnlockableItem): Boolean {
        // Check both ad progress and manual unlock
        val currentProgress = getProgress(item.id)
        return currentProgress >= item.requiredAds || _unlockedItems.value.contains(item.id)
    }

    fun incrementProgress(itemId: String, required: Int) {
        val currentMap = _unlockProgress.value.toMutableMap()
        val currentCount = currentMap[itemId] ?: 0
        
        if (currentCount < required) {
            val newCount = currentCount + 1
            currentMap[itemId] = newCount
            _unlockProgress.value = currentMap
            saveProgress(itemId, newCount)
            
            if (newCount >= required) {
                unlockItem(itemId)
            }
        }
    }
    
    fun unlockItem(itemId: String) {
        val currentSet = _unlockedItems.value.toMutableSet()
        if (!currentSet.contains(itemId)) {
            currentSet.add(itemId)
            _unlockedItems.value = currentSet
            saveUnlockedSet(currentSet)
        }
    }

    fun resetProgress(itemId: String) {
        val currentMap = _unlockProgress.value.toMutableMap()
        currentMap.remove(itemId)
        _unlockProgress.value = currentMap
        prefs.edit().remove("progress_$itemId").apply()
    }

    // JSON-like string storage "id:count,id:count" for simplicity or individual keys
    // Storing as individual keys "progress_ItemID" is easier
    
    private fun getUnlockProgressFromPrefs(): Map<String, Int> {
        val allEntries = prefs.all
        val progressMap = mutableMapOf<String, Int>()
        allEntries.forEach { (key, value) ->
            if (key.startsWith("progress_") && value is Int) {
                val itemId = key.removePrefix("progress_")
                progressMap[itemId] = value
            }
        }
        return progressMap
    }

    private fun saveProgress(itemId: String, progress: Int) {
        prefs.edit().putInt("progress_$itemId", progress).apply()
    }
    
    private fun getUnlockedSetFromPrefs(): Set<String> {
        val set = prefs.getStringSet("fully_unlocked_items", emptySet()) ?: emptySet()
        return set
    }
    
    private fun saveUnlockedSet(set: Set<String>) {
        prefs.edit().putStringSet("fully_unlocked_items", set).apply()
    }
    // Ad Skip Credits
    private val _adSkipCredits = MutableStateFlow(getAdSkipsFromPrefs())
    val adSkipCredits: StateFlow<Int> = _adSkipCredits

    fun grantAdSkips(amount: Int) {
        val current = _adSkipCredits.value
        val newBalance = current + amount
        _adSkipCredits.value = newBalance
        saveAdSkips(newBalance)
    }

    fun consumeAdSkip(): Boolean {
        val current = _adSkipCredits.value
        if (current > 0) {
            val newBalance = current - 1
            _adSkipCredits.value = newBalance
            saveAdSkips(newBalance)
            return true
        }
        return false
    }

    private fun getAdSkipsFromPrefs(): Int {
        return prefs.getInt("ad_skip_credits", 0)
    }

    private fun saveAdSkips(amount: Int) {
        prefs.edit().putInt("ad_skip_credits", amount).apply()
    }
}
