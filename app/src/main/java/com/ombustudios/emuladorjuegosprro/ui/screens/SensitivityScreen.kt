package com.ombustudios.emuladorjuegosprro.ui.screens

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ombustudios.emuladorjuegosprro.data.AdMobManager
import com.ombustudios.emuladorjuegosprro.data.UnlockManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.ui.res.stringResource
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView
import com.ombustudios.emuladorjuegosprro.ui.theme.*

data class SensitivitySetting(
    val id: String, 
    val name: String, 
    val value: Int, 
    val isPremium: Boolean = false, 
    val requiredAds: Int = 0
)

@HiltViewModel
class SensitivityViewModel @Inject constructor(
    private val unlockManager: UnlockManager,
    private val adMobManager: AdMobManager
) : ViewModel() {
    
    val unlockProgress: StateFlow<Map<String, Int>> = unlockManager.unlockProgress

    init {
        adMobManager.loadRewardedAd()
    }

    fun requestUnlock(activity: Activity, itemId: String, requiredAds: Int) {
        // Try to use Skip Credit first
        if (unlockManager.consumeAdSkip()) {
            viewModelScope.launch {
                unlockManager.incrementProgress(itemId, requiredAds)
            }
            return
        }

        // Show Rewarded Ad
        adMobManager.showRewardedAd(activity) {
            viewModelScope.launch {
                unlockManager.incrementProgress(itemId, requiredAds)
            }
        }
    }
    
    fun getProgress(itemId: String): Int {
        return unlockManager.getProgress(itemId)
    }
}

@Composable
fun SensitivityScreen(
    viewModel: SensitivityViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val progressMap by viewModel.unlockProgress.collectAsState()

    val settings = listOf(
        SensitivitySetting("gen", stringResource(com.ombustudios.emuladorjuegosprro.R.string.sens_general), 100),
        SensitivitySetting("red", stringResource(com.ombustudios.emuladorjuegosprro.R.string.sens_red_dot), 95),
        SensitivitySetting("2x", stringResource(com.ombustudios.emuladorjuegosprro.R.string.sens_2x), 90),
        SensitivitySetting("4x", stringResource(com.ombustudios.emuladorjuegosprro.R.string.sens_4x), 85),
        SensitivitySetting("pro_sens", stringResource(com.ombustudios.emuladorjuegosprro.R.string.sens_pro), 100, isPremium = true, requiredAds =15)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.sensitivity_title),
                style = MaterialTheme.typography.headlineMedium,
                color = FFGold,
                fontWeight = FontWeight.Bold
            )
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            items(settings) { setting ->
                val currentProgress = progressMap[setting.id] ?: 0
                val isUnlocked = !setting.isPremium || currentProgress >= setting.requiredAds
                
                SensitivityItem(
                    setting = setting,
                    isUnlocked = isUnlocked,
                    currentProgress = currentProgress,
                    onWatchAd = {
                        if (context is Activity) {
                            viewModel.requestUnlock(context, setting.id, setting.requiredAds)
                        }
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
    isUnlocked: Boolean,
    currentProgress: Int,
    onWatchAd: () -> Unit
) {
    val progressPercent = if (setting.isPremium) {
        currentProgress.toFloat() / setting.requiredAds.toFloat()
    } else {
        1f
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = FFCardBackground),
        border = BorderStroke(1.dp, if (isUnlocked) FFGold else FFOrange.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = setting.name, 
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                if (isUnlocked) {
                    Text(
                        text = "${stringResource(com.ombustudios.emuladorjuegosprro.R.string.label_value)} ${setting.value}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FFGold
                    )
                } else {
                    Text(
                        text = "${stringResource(com.ombustudios.emuladorjuegosprro.R.string.label_locked)}",
                        style = MaterialTheme.typography.bodyMedium, 
                        color = FFOrange
                    )
                }
            }
            
            if (!isUnlocked && setting.isPremium) {
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.padding(start = 8.dp)
                ) {
                    Text(
                        text = "$currentProgress / ${setting.requiredAds}",
                        color = Color.Gray,
                        style = MaterialTheme.typography.labelSmall
                    )
                    LinearProgressIndicator(
                        progress = progressPercent,
                        trackColor = Color.DarkGray,
                        color = FFOrange,
                        modifier = Modifier
                            .fillMaxWidth(0.3f)
                            .padding(vertical = 4.dp)
                            .height(4.dp)
                    )
                    Button(
                        onClick = onWatchAd,
                        colors = ButtonDefaults.buttonColors(containerColor = FFDarkGrey),
                        border = BorderStroke(1.dp, FFOrange),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            stringResource(com.ombustudios.emuladorjuegosprro.R.string.btn_unlock_plus),
                            color = FFOrange, 
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }
    }
}
