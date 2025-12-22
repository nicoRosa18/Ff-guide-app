package com.ombustudios.emuladorjuegosprro.ui.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import com.ombustudios.emuladorjuegosprro.R
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.ombustudios.emuladorjuegosprro.data.AdMobManager
import com.ombustudios.emuladorjuegosprro.data.PointsManager
import com.ombustudios.emuladorjuegosprro.data.UnlockManager
import com.ombustudios.emuladorjuegosprro.ui.components.BackgroundBox
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class DiamondsViewModel @Inject constructor(
    private val adMobManager: AdMobManager,
    private val pointsManager: PointsManager,
    private val unlockManager: UnlockManager
) : ViewModel() {
    val points: StateFlow<Int> = pointsManager.points
    val unlockProgress: StateFlow<Map<String, Int>> = unlockManager.unlockProgress

    init {
        adMobManager.loadRewardedAd()
        adMobManager.loadInterstitialAd()
    }

    fun watchAd(activity: Activity, itemId: String, requiredAds: Int) {
        adMobManager.showRewardedAd(activity) {
            unlockManager.incrementProgress(itemId, requiredAds)
        }
    }

    fun claimReward(itemId: String, rewardAmount: Int) {
        pointsManager.earnPoints(rewardAmount)
        unlockManager.resetProgress(itemId)
    }

    fun showInterstitialAd(activity: Activity, onAdDismissed: () -> Unit) {
        adMobManager.showInterstitialAd(activity, onAdDismissed)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiamondsScreen(
    viewModel: DiamondsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val points by viewModel.points.collectAsState()
    val progressMap by viewModel.unlockProgress.collectAsState()
    var showSuccessDialog by remember { mutableStateOf(false) }
    var lastRewardAmount by remember { mutableStateOf(0) }

    BackgroundBox {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.diamonds),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        if (activity != null) {
                            viewModel.showInterstitialAd(activity, onNavigateBack)
                        } else {
                            onNavigateBack()
                        }
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    // Points Badge
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xFF00E5FF), // Cyan
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Points",
                                tint = Color.Black,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "$points",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White
                )
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.diamonds_earn_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.diamonds_earn_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                item {
                    val itemId = "diamond_pack_50"
                    val required = 100
                    val currentProgress = progressMap[itemId] ?: 0
                    DiamondRewardCard(
                        title = stringResource(R.string.diamonds_reward_50),
                        points = 100,
                        currentProgress = currentProgress,
                        requiredAds = required,
                        onWatchAd = {
                            if (activity != null) {
                                viewModel.watchAd(activity, itemId, required)
                            }
                        },
                        onClaim = {
                            viewModel.claimReward(itemId, 100)
                            lastRewardAmount = 100
                            showSuccessDialog = true
                        }
                    )
                }

                item {
                    val itemId = "diamond_pack_100"
                    val required = 200
                    val currentProgress = progressMap[itemId] ?: 0
                    DiamondRewardCard(
                        title = stringResource(R.string.diamonds_reward_100),
                        points = 200,
                        currentProgress = currentProgress,
                        requiredAds = required,
                        onWatchAd = {
                            if (activity != null) {
                                viewModel.watchAd(activity, itemId, required)
                            }
                        },
                        onClaim = {
                            viewModel.claimReward(itemId, 200)
                            lastRewardAmount = 200
                            showSuccessDialog = true
                        }
                    )
                }

                item {
                    val itemId = "diamond_pack_500"
                    val required = 300
                    val currentProgress = progressMap[itemId] ?: 0
                    DiamondRewardCard(
                        title = stringResource(R.string.diamonds_reward_500),
                        points = 500,
                        currentProgress = currentProgress,
                        requiredAds = required,
                        onWatchAd = {
                            if (activity != null) {
                                viewModel.watchAd(activity, itemId, required)
                            }
                        },
                        onClaim = {
                            viewModel.claimReward(itemId, 500)
                            lastRewardAmount = 500
                            showSuccessDialog = true
                        }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = stringResource(R.string.diamonds_footer_msg),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Banner Ad at Bottom
            BannerAdView()
        }
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            title = { Text(stringResource(R.string.diamonds_success_title)) },
            text = { Text(stringResource(R.string.diamonds_success_msg, lastRewardAmount)) },
            confirmButton = {
                TextButton(onClick = { showSuccessDialog = false }) {
                    Text(stringResource(R.string.btn_ok))
                }
            }
        )
    }
}

@Composable
fun DiamondRewardCard(
    title: String,
    points: Int,
    currentProgress: Int,
    requiredAds: Int,
    onWatchAd: () -> Unit,
    onClaim: () -> Unit
) {
    val isReady = currentProgress >= requiredAds
    val progressPercent = currentProgress.toFloat() / requiredAds.toFloat()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A2E).copy(alpha = 0.8f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "+$points Points",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF00E5FF)
                    )
                }

                if (isReady) {
                    Button(
                        onClick = onClaim,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF39FF14) // Neon Green for ready
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.diamonds_claim_reward),
                            color = Color.Black,
                            fontWeight = FontWeight.Black
                        )
                    }
                } else {
                    Button(
                        onClick = onWatchAd,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00E5FF)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.diamonds_watch_ad) + " (+1)",
                            color = Color.Black,
                            fontWeight = FontWeight.Black
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.diamonds_ads_count, currentProgress, requiredAds),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                    if (isReady) {
                        Text(
                            text = "READY",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF39FF14),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = progressPercent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(4.dp)),
                    color = if (isReady) Color(0xFF39FF14) else Color(0xFF00E5FF),
                    trackColor = Color.Transparent
                )
            }
        }
    }
}
