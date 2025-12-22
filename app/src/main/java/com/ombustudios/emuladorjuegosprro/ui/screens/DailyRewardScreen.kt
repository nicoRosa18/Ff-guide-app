package com.ombustudios.emuladorjuegosprro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.ombustudios.emuladorjuegosprro.data.DailyReward
import com.ombustudios.emuladorjuegosprro.data.DailyRewardManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView

@HiltViewModel
class DailyRewardViewModel @Inject constructor(
    private val dailyRewardManager: DailyRewardManager
) : ViewModel() {
    val currentStreak: StateFlow<Int> = dailyRewardManager.currentStreak
    val canClaimToday: StateFlow<Boolean> = dailyRewardManager.canClaimToday

    fun getTodayReward(): DailyReward? = dailyRewardManager.getTodayReward()
    
    fun getNextRewards(): List<DailyReward> = dailyRewardManager.getNextRewards(7)
    
    fun claimReward(): Boolean = dailyRewardManager.claimReward()
}

@Composable
fun DailyRewardScreen(
    viewModel: DailyRewardViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val streak by viewModel.currentStreak.collectAsState()
    val canClaim by viewModel.canClaimToday.collectAsState()
    val todayReward = viewModel.getTodayReward()
    val nextRewards = viewModel.getNextRewards()
    var showClaimedDialog by remember { mutableStateOf(false) }
    var claimedPoints by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_rewards_title),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_streak, streak),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Today's Reward Card
        if (todayReward != null && canClaim) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_today_reward),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_points_format, todayReward.points),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            if (viewModel.claimReward()) {
                                claimedPoints = todayReward.points
                                showClaimedDialog = true
                            }
                        }
                    ) {
                        Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.btn_claim_reward))
                    }
                }
            }
        } else if (!canClaim) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Claimed",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_come_back),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        // Upcoming Rewards Grid
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_schedule),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(nextRewards) { reward ->
                RewardDayCard(reward)
            }
        }

        // AdMob Banner (Policy Compliant)
        BannerAdView()
        
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onNavigateBack) {
            Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.back_to_home))
        }
    }

    if (showClaimedDialog) {
        AlertDialog(
            onDismissRequest = { showClaimedDialog = false },
            title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_claimed_title)) },
            text = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_claimed_msg, claimedPoints)) },
            confirmButton = {
                Button(onClick = { showClaimedDialog = false }) {
                    Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.btn_ok))
                }
            }
        )
    }
}

@Composable
fun RewardDayCard(reward: DailyReward) {
    Card(
        modifier = Modifier.aspectRatio(1f),
        colors = CardDefaults.cardColors(
            containerColor = if (reward.isClaimed) 
                MaterialTheme.colorScheme.surfaceVariant 
            else 
                MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.daily_day_format, reward.day),
                style = MaterialTheme.typography.labelSmall
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${reward.points}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
