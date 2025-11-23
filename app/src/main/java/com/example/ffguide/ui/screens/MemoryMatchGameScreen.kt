package com.example.ffguide.ui.screens

import android.app.Activity
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.example.ffguide.data.AdMobManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

data class MemoryCard(val id: Int, val content: String)

@HiltViewModel
class MemoryMatchViewModel @Inject constructor(
    private val adMobManager: AdMobManager
) : ViewModel() {
    fun showInterstitial(activity: Activity, onAdDismissed: () -> Unit) {
        adMobManager.showInterstitialAd(activity, onAdDismissed)
    }
}

@Composable
fun MemoryMatchGameScreen(
    viewModel: MemoryMatchViewModel = hiltViewModel()
) {
    var cards by remember { mutableStateOf(generateCards()) }
    var flippedCards by remember { mutableStateOf(listOf<Int>()) }
    var matchedPairs by remember { mutableStateOf(setOf<Int>()) }
    val context = LocalContext.current

    LaunchedEffect(matchedPairs.size) {
        if (matchedPairs.size == 8) { // 8 pairs for 16 cards
            if (context is Activity) {
                viewModel.showInterstitial(context) {
                    cards = generateCards()
                    flippedCards = emptyList()
                    matchedPairs = emptySet()
                }
            }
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Memory Match",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(cards.size) { index ->
                    val card = cards[index]
                    val isFlipped = flippedCards.contains(index) || matchedPairs.contains(card.id)

                    Card(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .clickable {
                                if (!isFlipped && flippedCards.size < 2) {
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
                                    flippedCards = listOf(index)
                                }
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isFlipped) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            if (isFlipped) {
                                Text(text = card.content, style = MaterialTheme.typography.headlineMedium)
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

fun generateCards(): List<MemoryCard> {
    val contents = listOf("A", "B", "C", "D", "E", "F", "G", "H")
    // Create pairs with same ID but unique objects
    val pairs = contents.flatMap { content -> 
        val id = content.hashCode()
        listOf(MemoryCard(id, content), MemoryCard(id, content)) 
    }
    return pairs.shuffled()
}
