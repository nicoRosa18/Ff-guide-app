package com.emulador.gameunlocker.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.emulador.gameunlocker.data.PointsManager
import com.emulador.gameunlocker.data.UnlockManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import androidx.compose.ui.res.stringResource
import com.emulador.gameunlocker.ui.components.BannerAdView
import com.emulador.gameunlocker.ui.sensitivity.SensiLabScreen

data class SensitivitySetting(val id: String, val name: String, val value: Int, val isPremium: Boolean = false, val cost: Int = 0)

@HiltViewModel
class SensitivityViewModel @Inject constructor(
    private val unlockManager: UnlockManager,
    private val pointsManager: PointsManager
) : ViewModel() {
    
    val unlockedItems: StateFlow<Set<String>> = unlockManager.unlockedItems
    val points: StateFlow<Int> = pointsManager.points

    fun buyItem(context: Context, itemId: String, cost: Int) {
        if (pointsManager.spendPoints(cost)) {
            unlockManager.unlockItem(itemId)
            Toast.makeText(context, context.getString(com.emulador.gameunlocker.R.string.msg_unlocked), Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, context.getString(com.emulador.gameunlocker.R.string.msg_low_points), Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
fun SensitivityScreen(
    viewModel: SensitivityViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val unlockedItems by viewModel.unlockedItems.collectAsState()
    val points by viewModel.points.collectAsState()

    SensiLabScreen(
        points = points,
        advancedUnlocked = unlockedItems.contains("pro_sens"),
        onUnlockAdvanced = { viewModel.buyItem(context, "pro_sens", 500) }
    )
}

@Composable
private fun LegacySensitivityList(
    viewModel: SensitivityViewModel,
    context: Context,
    unlockedItems: Set<String>,
    points: Int
) {
    val settings = listOf(
        SensitivitySetting("gen", stringResource(com.emulador.gameunlocker.R.string.sens_general), 100),
        SensitivitySetting("red", stringResource(com.emulador.gameunlocker.R.string.sens_red_dot), 95),
        SensitivitySetting("2x", stringResource(com.emulador.gameunlocker.R.string.sens_2x), 90),
        SensitivitySetting("4x", stringResource(com.emulador.gameunlocker.R.string.sens_4x), 85),
        SensitivitySetting("pro_sens", stringResource(com.emulador.gameunlocker.R.string.sens_pro), 100, isPremium = true, cost = 500)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        // Points Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(com.emulador.gameunlocker.R.string.sensitivity_title),
                style = MaterialTheme.typography.headlineMedium
            )
            Column(horizontalAlignment = Alignment.End) {
                Text(text = stringResource(com.emulador.gameunlocker.R.string.points, points), style = MaterialTheme.typography.titleMedium)
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            items(settings) { setting ->
                val isLocked = setting.isPremium && !unlockedItems.contains(setting.id)
                SensitivityItem(
                    setting = setting,
                    isLocked = isLocked,
                    onUnlockClick = {
                        viewModel.buyItem(context, setting.id, setting.cost)
                    }
                )
            }
        }
        
        // AdMob Banner (Policy Compliant)
        BannerAdView()
    }
}

@Composable
fun SensitivityItem(
    setting: SensitivitySetting,
    isLocked: Boolean,
    onUnlockClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = setting.name, style = MaterialTheme.typography.titleMedium)
                if (!isLocked) {
                    Text(text = "${stringResource(com.emulador.gameunlocker.R.string.label_value)} ${setting.value}", style = MaterialTheme.typography.bodyMedium)
                } else {
                    Text(text = "${stringResource(com.emulador.gameunlocker.R.string.label_locked)} (${setting.cost} pts)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error)
                }
            }
            
            if (isLocked) {
                Button(onClick = onUnlockClick) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "Buy")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(stringResource(com.emulador.gameunlocker.R.string.btn_buy))
                }
            }
        }
    }
}
