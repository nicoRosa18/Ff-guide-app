package com.example.ffguide.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun ReflexGameScreen() {
    var gameState by remember { mutableStateOf(GameState.WAITING) }
    var reactionTime by remember { mutableStateOf(0L) }
    var startTime by remember { mutableStateOf(0L) }
    var endTime by remember { mutableStateOf(0L) }

    LaunchedEffect(gameState) {
        if (gameState == GameState.READY) {
            val delayTime = Random.nextLong(2000, 5000)
            delay(delayTime)
            gameState = GameState.GO
            startTime = System.currentTimeMillis()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            when (gameState) {
                GameState.WAITING -> {
                    Text(
                        text = "Reflex Test",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(onClick = { gameState = GameState.READY }) {
                        Text("Start")
                    }
                }
                GameState.READY -> {
                    Text(
                        text = "Get Ready...",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                GameState.GO -> {
                    Box(
                        modifier = Modifier
                            .size(200.dp)
                            .background(Color.Green, CircleShape)
                            .clickable {
                                endTime = System.currentTimeMillis()
                                reactionTime = endTime - startTime
                                gameState = GameState.FINISHED
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "TAP!",
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.Black
                        )
                    }
                }
                GameState.FINISHED -> {
                    Text(
                        text = "Reaction Time",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "${reactionTime}ms",
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(onClick = {
                        gameState = GameState.WAITING
                        reactionTime = 0
                    }) {
                        Text("Play Again")
                    }
                }
            }
        }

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

enum class GameState {
    WAITING, READY, GO, FINISHED
}
