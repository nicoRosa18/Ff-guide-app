package com.emulador.gameunlocker.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emulador.gameunlocker.R
import com.emulador.gameunlocker.data.PointsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AccountTier(
    val id: String,
    val nameRes: Int,
    val descRes: Int,
    val imageRes: Int,
    val cost: Int
)

@HiltViewModel
class AccountsViewModel @Inject constructor(
    private val pointsManager: PointsManager
) : ViewModel() {

    private val _points = MutableStateFlow(0)
    val points: StateFlow<Int> = _points.asStateFlow()

    private val _showUnlockDialog = MutableStateFlow<AccountTier?>(null)
    val showUnlockDialog: StateFlow<AccountTier?> = _showUnlockDialog.asStateFlow()

    private val _showPostUnlockDialog = MutableStateFlow<AccountTier?>(null)
    val showPostUnlockDialog: StateFlow<AccountTier?> = _showPostUnlockDialog.asStateFlow()

    private val _showInsufficientPointsDialog = MutableStateFlow(false)
    val showInsufficientPointsDialog: StateFlow<Boolean> = _showInsufficientPointsDialog.asStateFlow()

    init {
        viewModelScope.launch {
            pointsManager.points.collect {
                _points.value = it
            }
        }
    }

    val accountTiers = listOf(
        AccountTier("veterana", R.string.acc_veteran_name, R.string.acc_veteran_desc, R.drawable.account_veterana, 30),
        AccountTier("coleccionista", R.string.acc_collector_name, R.string.acc_collector_desc, R.drawable.account_coleccionista, 45),
        AccountTier("chetada", R.string.acc_cheat_name, R.string.acc_cheat_desc, R.drawable.account_chetada, 65),
        AccountTier("exclusiva", R.string.acc_exclusive_name, R.string.acc_exclusive_desc, R.drawable.account_exclusiva, 90),
        AccountTier("elite", R.string.acc_elite_name, R.string.acc_elite_desc, R.drawable.account_elite, 125),
        AccountTier("heroica", R.string.acc_heroic_name, R.string.acc_heroic_desc, R.drawable.account_heroica, 160),
        AccountTier("influencer", R.string.acc_influencer_name, R.string.acc_influencer_desc, R.drawable.account_influencer, 200)
    )

    fun onAccountClicked(tier: AccountTier) {
        _showUnlockDialog.value = tier
    }

    fun dismissUnlockDialog() {
        _showUnlockDialog.value = null
    }

    fun unlockAccount(tier: AccountTier) {
        if (_points.value >= tier.cost) {
            viewModelScope.launch {
                pointsManager.spendPoints(tier.cost)
                _showUnlockDialog.value = null
                _showPostUnlockDialog.value = tier
            }
        } else {
            _showUnlockDialog.value = null
            _showInsufficientPointsDialog.value = true
        }
    }

    fun dismissPostUnlockDialog() {
        _showPostUnlockDialog.value = null
    }

    fun dismissInsufficientPointsDialog() {
        _showInsufficientPointsDialog.value = false
    }
}
