package com.emulador.gameunlocker.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emulador.gameunlocker.data.PointsManager
import com.emulador.gameunlocker.data.UnlockManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiamondsViewModel @Inject constructor(
    private val pointsManager: PointsManager,
    private val unlockManager: UnlockManager
) : ViewModel() {

    val points: StateFlow<Int> = pointsManager.points
    val unlockedItems: StateFlow<Set<String>> = unlockManager.unlockedItems

    fun spendPoints(amount: Int): Boolean {
        return pointsManager.spendPoints(amount)
    }

    fun unlockItem(itemId: String) {
        viewModelScope.launch {
            unlockManager.unlockItem(itemId)
        }
    }
}
