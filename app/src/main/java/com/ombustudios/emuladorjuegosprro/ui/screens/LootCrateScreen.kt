package com.ombustudios.emuladorjuegosprro.ui.screens

import android.app.Activity
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.ombustudios.emuladorjuegosprro.data.AdMobManager
import com.ombustudios.emuladorjuegosprro.data.LootCrateManager
import com.ombustudios.emuladorjuegosprro.data.LootItem
import com.ombustudios.emuladorjuegosprro.data.PointsManager
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class LootCrateViewModel @Inject constructor(
    private val lootCrateManager: LootCrateManager,
    private val pointsManager: PointsManager,
    private val adMobManager: AdMobManager
) : ViewModel() {
    val inventory: StateFlow<List<LootItem>> = lootCrateManager.inventory
    val points: StateFlow<Int> = pointsManager.points
    
    private val _lastOpenedItem = MutableStateFlow<LootItem?>(null)
    val lastOpenedItem: StateFlow<LootItem?> = _lastOpenedItem

    fun openCrateWithPoints(): Boolean {
        val item = lootCrateManager.openCrate(100)
        if (item != null) {
            _lastOpenedItem.value = item
            return true
        }
        return false
    }

    fun watchAdForCrate(activity: Activity) {
        adMobManager.showRewardedAd(activity) {
            val item = lootCrateManager.openCrate(0)
            _lastOpenedItem.value = item
        }
    }
    
    fun clearLastOpened() {
        _lastOpenedItem.value = null
    }
}

@Composable
fun LootCrateScreen(
    viewModel: LootCrateViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val inventory by viewModel.inventory.collectAsState()
    val points by viewModel.points.collectAsState()
    val lastOpenedItem by viewModel.lastOpenedItem.collectAsState()
    
    var isAnimating by remember { mutableStateOf(false) }
    
    LaunchedEffect(lastOpenedItem) {
        if (lastOpenedItem != null) {
            isAnimating = true
            delay(2000) // Show animation
            isAnimating = false
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.loot_title),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Points",
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$points",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Crate Area
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (isAnimating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(64.dp),
                            color = MaterialTheme.colorScheme.primary
                        )
                    } else if (lastOpenedItem != null) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.you_got),
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = lastOpenedItem!!.name,
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color(lastOpenedItem!!.rarity.color),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = lastOpenedItem!!.rarity.label,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(lastOpenedItem!!.rarity.color)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { viewModel.clearLastOpened() }) {
                                Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.collect))
                            }
                        }
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "📦",
                                style = MaterialTheme.typography.displayLarge
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                Button(
                                    onClick = { viewModel.openCrateWithPoints() },
                                    enabled = points >= 100
                                ) {
                                    Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.btn_open_points))
                                }
                                Button(
                                    onClick = {
                                        if (context is Activity) {
                                            viewModel.watchAdForCrate(context)
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.secondary
                                    )
                                ) {
                                    Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.btn_watch_ad))
                                }
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = stringResource(com.ombustudios.emuladorjuegosprro.R.string.inventory_label, inventory.size),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(inventory) { item ->
                    InventoryItemCard(item)
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = onNavigateBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.back))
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
}

@Composable
fun InventoryItemCard(item: LootItem) {
    Card(
        modifier = Modifier.aspectRatio(1f),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = androidx.compose.foundation.BorderStroke(2.dp, Color(item.rarity.color))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = item.name,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.rarity.label,
                style = MaterialTheme.typography.labelSmall,
                color = Color(item.rarity.color)
            )
        }
    }
}
