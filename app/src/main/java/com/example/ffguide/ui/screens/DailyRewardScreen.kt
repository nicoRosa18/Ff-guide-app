package com.example.ffguide.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.example.ffguide.data.DailyReward
import com.example.ffguide.data.DailyRewardManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.example.ffguide.ui.components.BannerAdView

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
            text = "Daily Rewards",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = "Current Streak: $streak days",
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
                        text = "Today's Reward",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${todayReward.points} Points",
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
                        Text("Claim Reward")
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
                        text = "Come back tomorrow!",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        // Upcoming Rewards Grid
        Text(
            text = "Reward Schedule",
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
            Text("Back to Home")
        }
    }

    if (showClaimedDialog) {
        AlertDialog(
            onDismissRequest = { showClaimedDialog = false },
            title = { Text("Reward Claimed!") },
            text = { Text("You earned $claimedPoints points!") },
            confirmButton = {
                Button(onClick = { showClaimedDialog = false }) {
                    Text("OK")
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
                text = "Day ${reward.day}",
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
