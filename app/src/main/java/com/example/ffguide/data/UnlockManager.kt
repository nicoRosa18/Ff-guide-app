package com.example.ffguide.data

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
    
    private val _unlockedItems = MutableStateFlow<Set<String>>(getUnlockedItemsFromPrefs())
    val unlockedItems: StateFlow<Set<String>> = _unlockedItems

    fun isUnlocked(itemId: String): Boolean {
        return _unlockedItems.value.contains(itemId)
    }

    fun unlockItem(itemId: String) {
        val current = _unlockedItems.value.toMutableSet()
        current.add(itemId)
        _unlockedItems.value = current
        saveUnlockedItem(itemId)
    }

    private fun getUnlockedItemsFromPrefs(): Set<String> {
        return prefs.getStringSet("unlocked_items", emptySet()) ?: emptySet()
    }

    private fun saveUnlockedItem(itemId: String) {
        val current = getUnlockedItemsFromPrefs().toMutableSet()
        current.add(itemId)
        prefs.edit().putStringSet("unlocked_items", current).apply()
    }
}
