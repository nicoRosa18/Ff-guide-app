package com.ombustudios.emuladorjuegosprro.ui.screens
import androidx.compose.material.icons.filled.ArrowBack

import android.app.Activity
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.ombustudios.emuladorjuegosprro.data.AdMobManager
import com.ombustudios.emuladorjuegosprro.data.DailyLimitManager
import com.ombustudios.emuladorjuegosprro.data.PointsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

data class Target(
    val id: Int,
    val x: Float,
    val y: Float,
    var isHit: Boolean = false
)

@HiltViewModel
class TargetShooterViewModel @Inject constructor(
    private val dailyLimitManager: DailyLimitManager,
    private val pointsManager: PointsManager,
    private val adMobManager: AdMobManager
) : ViewModel() {
    
    companion object {
        const val GAME_ID = "target_shooter"
        const val GAME_DURATION = 30 // seconds
        const val POINTS_PER_TARGET = 10
    }

    fun getRemainingPlays(): Int = dailyLimitManager.getRemainingPlays(GAME_ID)
    
    fun canPlay(): Boolean = dailyLimitManager.canPlay(GAME_ID)
    
    fun usePlay() = dailyLimitManager.usePlay(GAME_ID)
    
    fun addExtraPlay() = dailyLimitManager.addExtraPlay(GAME_ID)
    
    fun awardPoints(score: Int) {
        val points = score * POINTS_PER_TARGET
        pointsManager.earnPoints(points)
    }
    
    fun showInterstitial(activity: Activity, onDismissed: () -> Unit) {
        adMobManager.showInterstitialAd(activity, onDismissed)
    }
    
    fun watchAdForExtraPlay(activity: Activity, onSuccess: () -> Unit) {
        adMobManager.showRewardedAd(activity) {
            addExtraPlay()
            onSuccess()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TargetShooterGameScreen(
    viewModel: TargetShooterViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val context = LocalContext.current
    var gameState by remember { mutableStateOf<TargetGameState>(TargetGameState.Menu) }
    var score by remember { mutableStateOf(0) }
    var timeLeft by remember { mutableStateOf(TargetShooterViewModel.GAME_DURATION) }
    var targets by remember { mutableStateOf<List<Target>>(emptyList()) }
    var remainingPlays by remember { mutableStateOf(viewModel.getRemainingPlays()) }

    // Game timer
    LaunchedEffect(gameState) {
        if (gameState is TargetGameState.Playing) {
            while (timeLeft > 0 && gameState is TargetGameState.Playing) {
                delay(1000)
                timeLeft--
            }
            if (timeLeft == 0) {
                gameState = TargetGameState.GameOver(score)
                viewModel.awardPoints(score)
                if (context is Activity) {
                    viewModel.showInterstitial(context) {}
                }
            }
        }
    }

    // Spawn targets
    LaunchedEffect(gameState) {
        if (gameState is TargetGameState.Playing) {
            while (gameState is TargetGameState.Playing) {
                delay(1500) // Spawn every 1.5 seconds
                val newTarget = Target(
                    id = Random.nextInt(),
                    x = Random.nextFloat() * 0.8f + 0.1f, // 10-90% of screen width
                    y = Random.nextFloat() * 0.6f + 0.2f  // 20-80% of game area height
                )
                targets = targets + newTarget
                
                // Remove target after 3 seconds if not hit
                launch {
                    delay(3000)
                    targets = targets.filter { it.id != newTarget.id }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_target)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = stringResource(com.ombustudios.emuladorjuegosprro.R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (val state = gameState) {
                is TargetGameState.Menu -> {
                    MenuScreen(
                        remainingPlays = remainingPlays,
                        onStartGame = {
                            if (viewModel.canPlay()) {
                                viewModel.usePlay()
                                gameState = TargetGameState.Playing
                                score = 0
                                timeLeft = TargetShooterViewModel.GAME_DURATION
                                targets = emptyList()
                                remainingPlays = viewModel.getRemainingPlays()
                            }
                        },
                        onWatchAd = {
                            if (context is Activity) {
                                viewModel.watchAdForExtraPlay(context) {
                                    remainingPlays = viewModel.getRemainingPlays()
                                }
                            }
                        }
                    )
                }
                is TargetGameState.Playing -> {
                    PlayingScreen(
                        score = score,
                        timeLeft = timeLeft,
                        targets = targets,
                        onTargetHit = { target ->
                            if (!target.isHit) {
                                target.isHit = true
                                score++
                                targets = targets.filter { it.id != target.id }
                            }
                        }
                    )
                }
                is TargetGameState.GameOver -> {
                    GameOverScreen(
                        score = state.score,
                        pointsEarned = state.score * TargetShooterViewModel.POINTS_PER_TARGET,
                        onPlayAgain = {
                            remainingPlays = viewModel.getRemainingPlays()
                            gameState = TargetGameState.Menu
                        }
                    )
                }
            }
        }
    }
}

sealed class TargetGameState {
    object Menu : TargetGameState()
    object Playing : TargetGameState()
    data class GameOver(val score: Int) : TargetGameState()
}

@Composable
fun MenuScreen(
    remainingPlays: Int,
    onStartGame: () -> Unit,
    onWatchAd: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.target_instructions),
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.target_rules),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.plays_remaining, remainingPlays),
            style = MaterialTheme.typography.titleMedium,
            color = if (remainingPlays > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = onStartGame,
            enabled = remainingPlays > 0
        ) {
            Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.start_game))
        }
        
        if (remainingPlays == 0) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onWatchAd) {
                Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.watch_ad_extra))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Banner Ad
        AndroidView(
            factory = { context ->
                AdView(context).apply {
                    setAdSize(AdSize.BANNER)
                    adUnitId = "ca-app-pub-3940256099942544/6300978111" // Test Banner
                    loadAd(AdRequest.Builder().build())
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )
    }
}

@Composable
fun PlayingScreen(
    score: Int,
    timeLeft: Int,
    targets: List<Target>,
    onTargetHit: (Target) -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // HUD
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.score_format, score),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.time_format, timeLeft),
                    style = MaterialTheme.typography.titleLarge,
                    color = if (timeLeft <= 10) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // Game area with targets
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp, bottom = 16.dp, start = 16.dp, end = 16.dp)
        ) {
            targets.forEach { target ->
                TargetCircle(
                    target = target,
                    onClick = { onTargetHit(target) }
                )
            }
        }
    }
}

@Composable
fun TargetCircle(target: Target, onClick: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val xPos = maxWidth * target.x
        val yPos = maxHeight * target.y

        Box(
            modifier = Modifier
                .offset(x = xPos, y = yPos)
                .size((60 * scale).dp)
                .background(MaterialTheme.colorScheme.error, CircleShape)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .background(Color.White, CircleShape)
            )
        }
    }
}

@Composable
fun GameOverScreen(
    score: Int,
    pointsEarned: Int,
    onPlayAgain: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.game_over_excl),
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.targets_hit, score),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.points_earned, pointsEarned),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onPlayAgain) {
            Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.back_to_menu))
        }

        Spacer(modifier = Modifier.weight(1f))

        // Banner Ad
        AndroidView(
            factory = { context ->
                AdView(context).apply {
                    setAdSize(AdSize.BANNER)
                    adUnitId = "ca-app-pub-3940256099942544/6300978111" // Test Banner
                    loadAd(AdRequest.Builder().build())
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )
    }
}
