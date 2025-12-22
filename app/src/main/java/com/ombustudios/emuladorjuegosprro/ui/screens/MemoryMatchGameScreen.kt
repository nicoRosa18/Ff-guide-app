package com.ombustudios.emuladorjuegosprro.ui.screens

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import com.ombustudios.emuladorjuegosprro.R
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.ombustudios.emuladorjuegosprro.data.AdMobManager
import com.ombustudios.emuladorjuegosprro.data.PointsManager
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import javax.inject.Inject

data class MemoryCard(val id: Int, val content: String)

@HiltViewModel
class MemoryMatchViewModel @Inject constructor(
    private val adMobManager: AdMobManager,
    private val pointsManager: PointsManager
) : ViewModel() {
    fun showInterstitial(activity: Activity, onAdDismissed: () -> Unit) {
        adMobManager.showInterstitialAd(activity, onAdDismissed)
    }

    fun onGameWon() {
        pointsManager.earnPoints(100)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoryMatchGameScreen(
    viewModel: MemoryMatchViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    var cards by remember { mutableStateOf(generateCards()) }
    var flippedCards by remember { mutableStateOf(listOf<Int>()) }
    var matchedPairs by remember { mutableStateOf(setOf<Int>()) }
    val context = LocalContext.current

    LaunchedEffect(matchedPairs.size) {
        if (matchedPairs.size == 8) { // 8 pairs for 16 cards
            viewModel.onGameWon()
            // Delay slightly to show the last flip
            delay(500)
            
            if (context is Activity) {
                viewModel.showInterstitial(context) {
                    cards = generateCards()
                    flippedCards = emptyList()
                    matchedPairs = emptySet()
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.game_memory), color = Color.White) },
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
                    .background(Color.Black.copy(alpha = 0.7f))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Instructions Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF2A2A3A).copy(alpha = 0.9f)
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF00E5FF).copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = stringResource(R.string.instruction_title),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF00E5FF)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.memory_instruction),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
                
                // Game Grid
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        contentPadding = PaddingValues(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(cards.size) { index ->
                            val card = cards[index]
                            val isFlipped = flippedCards.contains(index) || matchedPairs.contains(card.id)
                            val isMatched = matchedPairs.contains(card.id)

                            Card(
                                modifier = Modifier
                                    .aspectRatio(1f)
                                    .clickable(enabled = !isFlipped) {
                                        if (flippedCards.size < 2) {
                                            flippedCards = flippedCards + index
                                            if (flippedCards.size == 2) {
                                                val firstIndex = flippedCards[0]
                                                val secondIndex = flippedCards[1]
                                                if (cards[firstIndex].id == cards[secondIndex].id) {
                                                    matchedPairs = matchedPairs + cards[firstIndex].id
                                                    flippedCards = emptyList()
                                                }
                                            }
                                        } else if (flippedCards.size == 2) {
                                            // Auto reset if clicking 3rd card logic (optional, but handling via click is robust)
                                            flippedCards = listOf(index)
                                        }
                                    },
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.Transparent
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            brush = if (isFlipped) {
                                                if (isMatched) Brush.radialGradient(listOf(Color(0xFF00FF88), Color(0xFF004411)))
                                                else Brush.radialGradient(listOf(Color(0xFF2979FF), Color(0xFF1A237E)))
                                            } else {
                                                Brush.linearGradient(listOf(Color(0xFF424242), Color(0xFF212121)))
                                            }
                                        )
                                        .border(
                                            width = if (isFlipped) 2.dp else 1.dp,
                                            color = if (isFlipped) Color.White else Color.Gray.copy(alpha = 0.5f),
                                            shape = RoundedCornerShape(8.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isFlipped) {
                                        Text(
                                            text = card.content,
                                            fontSize = 32.sp
                                        )
                                    } else {
                                        // Card Back Design (Question Mark or Logo)
                                        Text(
                                            text = "?",
                                            color = Color.White.copy(alpha = 0.2f),
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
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
                            adUnitId = com.ombustudios.emuladorjuegosprro.data.AdConfig.BANNER_AD_UNIT_ID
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

fun generateCards(): List<MemoryCard> {
    val emojis = listOf("🔫", "💣", "🛡️", "💊", "🎒", "🚁", "🚗", "💎")
    // Create pairs
    val pairs = emojis.flatMap { content -> 
        val id = content.hashCode()
        listOf(MemoryCard(id, content), MemoryCard(id, content)) 
    }
    return pairs.shuffled()
}
