package com.emulador.gameunlocker.ui.screens

import androidx.lifecycle.ViewModel
import com.emulador.gameunlocker.data.PointsManager
import com.emulador.gameunlocker.data.UnlockManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class JujutsuKaisenViewModel @Inject constructor(
    private val pointsManager: PointsManager,
    private val unlockManager: UnlockManager
) : ViewModel() {
    val points: StateFlow<Int> = pointsManager.points
    val unlockedItems: StateFlow<Set<String>> = unlockManager.unlockedItems

    fun isItemUnlocked(id: String): Boolean {
        return unlockManager.unlockedItems.value.contains(id)
    }

    fun unlockItem(id: String) {
        unlockManager.unlockItem(id)
    }
    
    fun spendPoints(amount: Int): Boolean {
        return pointsManager.spendPoints(amount)
    }
}
