package com.example.ffguide.ui.screens

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.example.ffguide.R
import com.example.ffguide.data.AdMobManager
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class ReflexViewModel @Inject constructor(
    private val adMobManager: AdMobManager
) : ViewModel() {
    fun showInterstitial(activity: Activity) {
        adMobManager.showInterstitialAd(activity) {}
    }
}

enum class GameState {
    WAITING, READY, GO, FINISHED
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReflexGameScreen(
    viewModel: ReflexViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    var gameState by remember { mutableStateOf(GameState.WAITING) }
    var reactionTime by remember { mutableStateOf(0L) }
    var startTime by remember { mutableStateOf(0L) }
    var endTime by remember { mutableStateOf(0L) }
    val context = LocalContext.current

    LaunchedEffect(gameState) {
        if (gameState == GameState.READY) {
            val delayTime = Random.nextLong(2000, 5000)
            delay(delayTime)
            gameState = GameState.GO
            startTime = System.currentTimeMillis()
        }
        if (gameState == GameState.FINISHED) {
            if (context is Activity) {
                 // Delay slightly
                 delay(1000)
                 viewModel.showInterstitial(context)
            }
        }
    }

    Scaffold(
        topBar = {
             TopAppBar(
                title = { Text(stringResource(R.string.game_reflex), color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E).copy(alpha = 0.8f),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
             // Background Image
            Image(
                painter = painterResource(id = R.drawable.game_background),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            
            // Dark Overlay
            Box(
                 modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Instructions
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2A2A3A).copy(alpha = 0.9f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = stringResource(R.string.instruction_title),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF00FF88)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.reflex_instruction),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White
                        )
                    }
                }

                // Game Area
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    when (gameState) {
                        GameState.WAITING -> {
                            Button(
                                onClick = { gameState = GameState.READY },
                                modifier = Modifier
                                    .size(width = 240.dp, height = 80.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF00E5FF)
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Text(
                                    stringResource(R.string.start),
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            }
                        }
                        GameState.READY -> {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = stringResource(R.string.get_ready),
                                    style = MaterialTheme.typography.displayMedium,
                                    color = Color(0xFFFF3B3B), // Red
                                    fontWeight = FontWeight.Black
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                CircularProgressIndicator(color = Color.Red)
                            }
                        }
                        GameState.GO -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color(0xFF00FF88)) // Bright Green
                                    .clickable {
                                        endTime = System.currentTimeMillis()
                                        reactionTime = endTime - startTime
                                        gameState = GameState.FINISHED
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = stringResource(R.string.tap).uppercase(),
                                    style = MaterialTheme.typography.displayLarge,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Black
                                )
                            }
                        }
                        GameState.FINISHED -> {
                             Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = stringResource(R.string.reaction_time),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "${reactionTime}ms",
                                    style = MaterialTheme.typography.displayLarge,
                                    color = if (reactionTime < 300) Color(0xFF00FF88) else Color(0xFFFFD700), // Green for fast, Gold for ok
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (reactionTime < 250) "GODLIKE!" else if (reactionTime < 400) "Excellent!" else "Too Slow!",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                                Spacer(modifier = Modifier.height(32.dp))
                                Button(
                                    onClick = {
                                        gameState = GameState.WAITING
                                        reactionTime = 0
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E5FF))
                                ) {
                                    Text(stringResource(R.string.play_again), color = Color.Black)
                                }
                            }
                        }
                    }
                }

                // Banner Ad
                AndroidView(
                    factory = { context ->
                        AdView(context).apply {
                            setAdSize(AdSize.BANNER)
                            adUnitId = com.example.ffguide.data.AdConfig.BANNER_AD_UNIT_ID
                            loadAd(AdRequest.Builder().build())
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }
        }
    }
}
