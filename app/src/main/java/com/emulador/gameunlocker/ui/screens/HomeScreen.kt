package com.emulador.gameunlocker.ui.screens

import android.content.Intent
import android.net.Uri
import com.emulador.gameunlocker.ui.components.BackgroundBox
import androidx.compose.foundation.Image

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.compose.ui.res.stringResource
import androidx.compose.material3.Button
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.statusBarsPadding
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

import com.emulador.gameunlocker.R
import com.emulador.gameunlocker.data.PointsManager
import com.emulador.gameunlocker.data.UnlockManager
import com.emulador.gameunlocker.ui.home.CoachHomeScreen

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val pointsManager: PointsManager,
    private val unlockManager: UnlockManager
) : ViewModel() {
    val points: StateFlow<Int> = pointsManager.points
    val adSkips: StateFlow<Int> = unlockManager.adSkipCredits


    fun earnRandomPoints(): Int {
        return pointsManager.earnRandomPoints()
    }

    fun earnPoints(amount: Int) {
        pointsManager.earnPoints(amount)
    }

    fun spendPoints(amount: Int): Boolean {
        return pointsManager.spendPoints(amount)
    }

    val unlockedItems: StateFlow<Set<String>> = unlockManager.unlockedItems

    fun unlockWithPoints(id: String, cost: Int) {
        if (pointsManager.spendPoints(cost)) unlockManager.unlockItem(id)
    }

    fun isItemUnlocked(id: String): Boolean {
        // We will overload isUnlocked in UnlockManager or just check helper
        // Since we are adding IDs new, let'''s treat "unlocked" if id is in set
        // But for "Jujutsu" we used "jujutsu_kaisen" as id
        return unlockManager.unlockedItems.value.contains(id)
    }

    fun unlockItem(id: String) {
        unlockManager.unlockItem(id)
    }
}

data class MenuItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector? = null,
    val iconRes: Int? = null,
    val gradient: List<Color>,
    val onClick: () -> Unit
)

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigateToSensitivity: () -> Unit,
    onNavigateToGuides: () -> Unit,
    onNavigateToTraining: () -> Unit,
    onNavigateToRewards: () -> Unit,
    onNavigateToExtras: () -> Unit,
    onNavigateToJujutsuKaisen: () -> Unit,
    onNavigateToWeapons: () -> Unit,
    onNavigateToSkins: () -> Unit,
    onNavigateToMiniGames: () -> Unit,
    onNavigateToEarnPoints: () -> Unit,
    onNavigateToPrivacyPolicy: () -> Unit,
    onNavigateToDailyReward: () -> Unit,
    onNavigateToDailyCodes: () -> Unit,
    onNavigateToRecoverAccount: () -> Unit,
    onNavigateToCharacters: () -> Unit,
    onNavigateToMaps: () -> Unit,
    onNavigateToVehicles: () -> Unit,
    onNavigateToPets: () -> Unit,
    onNavigateToRanking: () -> Unit,
    onNavigateToTips: () -> Unit,
    onNavigateToDiamonds: () -> Unit,
    onNavigateToMacros: () -> Unit,
    onNavigateToAccounts: () -> Unit,
    onNavigateToGlossary: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val points by viewModel.points.collectAsState()
    val unlocked by viewModel.unlockedItems.collectAsState()

    HomeScreenContent(
        points = points,
        isUnlocked = { id -> id in unlocked },
        onUnlockItem = { id, cost -> viewModel.unlockWithPoints(id, cost) },
        onNavigateToEarnPoints = onNavigateToEarnPoints,
        onNavigateToSensitivity = onNavigateToSensitivity,
        onNavigateToGuides = onNavigateToGuides,
        onNavigateToTraining = onNavigateToTraining,
        onNavigateToJujutsuKaisen = onNavigateToJujutsuKaisen,
        onNavigateToWeapons = onNavigateToWeapons,
        onNavigateToSkins = onNavigateToSkins,
        onNavigateToMiniGames = onNavigateToMiniGames,
        onNavigateToPrivacyPolicy = onNavigateToPrivacyPolicy,
        onNavigateToDailyReward = onNavigateToDailyReward,
        onNavigateToDailyCodes = onNavigateToDailyCodes,
        onNavigateToCharacters = onNavigateToCharacters,
        onNavigateToMaps = onNavigateToMaps,
        onNavigateToVehicles = onNavigateToVehicles,
        onNavigateToPets = onNavigateToPets,
        onNavigateToRanking = onNavigateToRanking,
        onNavigateToTips = onNavigateToTips,
        onNavigateToDiamonds = onNavigateToDiamonds,
        onNavigateToGlossary = onNavigateToGlossary
    )
}

/** Only a few extras are locked behind points; all core guides are free. */
private val unlockCosts = mapOf(
    "jujutsu_kaisen" to 20,
    "diamonds" to 20
)

@Composable
private fun HomeSectionTitle(text: String) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = Color(0xFFFFB800),
        modifier = Modifier.padding(top = 12.dp, bottom = 2.dp)
    )
}

@Composable
fun HomeScreenContent(
    points: Int,
    isUnlocked: (String) -> Boolean,
    onUnlockItem: (String, Int) -> Unit,
    onNavigateToEarnPoints: () -> Unit,
    onNavigateToSensitivity: () -> Unit,
    onNavigateToGuides: () -> Unit,
    onNavigateToTraining: () -> Unit,
    onNavigateToJujutsuKaisen: () -> Unit,
    onNavigateToWeapons: () -> Unit,
    onNavigateToSkins: () -> Unit,
    onNavigateToMiniGames: () -> Unit,
    onNavigateToPrivacyPolicy: () -> Unit,
    onNavigateToDailyReward: () -> Unit,
    onNavigateToDailyCodes: () -> Unit,
    onNavigateToCharacters: () -> Unit,
    onNavigateToMaps: () -> Unit,
    onNavigateToVehicles: () -> Unit,
    onNavigateToPets: () -> Unit,
    onNavigateToRanking: () -> Unit,
    onNavigateToTips: () -> Unit,
    onNavigateToDiamonds: () -> Unit,
    onNavigateToGlossary: () -> Unit
) {
    var showUnlockDialog by remember { mutableStateOf<String?>(null) }

    showUnlockDialog?.let { itemId ->
        val cost = unlockCosts[itemId] ?: 0
        UnlockDialog(
            onDismiss = { showUnlockDialog = null },
            onConfirmUnlock = {
                onUnlockItem(itemId, cost)
                showUnlockDialog = null
            },
            points = points,
            required = cost
        )
    }

    val improveItems = listOf(
        MenuItem("guides", stringResource(R.string.home_guides_title), stringResource(R.string.home_guides_subtitle),
            iconRes = R.drawable.card_guides, gradient = listOf(Color(0xFFFF8A00), Color(0xFFE52E71)), onClick = onNavigateToGuides),
        MenuItem("training", stringResource(R.string.home_training_title), stringResource(R.string.home_training_subtitle),
            iconRes = R.drawable.card_training, gradient = listOf(Color(0xFF00C853), Color(0xFF00897B)), onClick = onNavigateToTraining),
        MenuItem("weapons", stringResource(R.string.weapons), stringResource(R.string.weapons_subtitle),
            iconRes = R.drawable.armas, gradient = listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B)), onClick = onNavigateToWeapons),
        MenuItem("maps", stringResource(R.string.maps), stringResource(R.string.maps_subtitle),
            iconRes = R.drawable.map_bermuda, gradient = listOf(Color(0xFF2962FF), Color(0xFF448AFF)), onClick = onNavigateToMaps),
        MenuItem("characters", stringResource(R.string.characters), stringResource(R.string.characters_subtitle),
            iconRes = R.drawable.personajes, gradient = listOf(Color(0xFF00C9FF), Color(0xFF92FE9D)), onClick = onNavigateToCharacters),
        MenuItem("pet_skills", stringResource(R.string.pet_skills), stringResource(R.string.pet_skills_subtitle),
            iconRes = R.drawable.mascotas, gradient = listOf(Color(0xFFFF69B4), Color(0xFFFF1493)), onClick = onNavigateToPets),
        MenuItem("vehicles", stringResource(R.string.vehicles), stringResource(R.string.vehicles_subtitle),
            iconRes = R.drawable.vehiculos, gradient = listOf(Color(0xFFFF3B3B), Color(0xFFFF6B6B)), onClick = onNavigateToVehicles),
        MenuItem("tips_tricks", stringResource(R.string.tips_tricks), stringResource(R.string.tips_tricks_subtitle),
            iconRes = R.drawable.card_tips, gradient = listOf(Color(0xFF7B68EE), Color(0xFF9370DB)), onClick = onNavigateToTips),
        MenuItem("glossary", stringResource(R.string.home_glossary_title), stringResource(R.string.home_glossary_subtitle),
            iconRes = R.drawable.card_glossary, gradient = listOf(Color(0xFF26C6DA), Color(0xFF00838F)), onClick = onNavigateToGlossary),
        MenuItem("mini_games", stringResource(R.string.mini_games), stringResource(R.string.home_minigames_subtitle),
            iconRes = R.drawable.minijuegos, gradient = listOf(Color(0xFFFF10F0), Color(0xFFBF40BF)), onClick = onNavigateToMiniGames)
    )

    val eventItems = listOf(
        MenuItem("daily_rewards", stringResource(R.string.daily_rewards), stringResource(R.string.daily_rewards_subtitle),
            iconRes = R.drawable.dailyrewards, gradient = listOf(Color(0xFFFF9500), Color(0xFFFF6B00)), onClick = onNavigateToDailyReward),
        MenuItem("daily_codes", stringResource(R.string.daily_codes), stringResource(R.string.daily_codes_subtitle),
            iconRes = R.drawable.daily_codes_logo, gradient = listOf(Color(0xFF00C853), Color(0xFF64DD17)), onClick = onNavigateToDailyCodes),
        MenuItem("skins", stringResource(R.string.skins), stringResource(R.string.skins_subtitle),
            iconRes = R.drawable.skins, gradient = listOf(Color(0xFF00D9FF), Color(0xFF0099FF)), onClick = onNavigateToSkins),
        MenuItem("jujutsu_kaisen", stringResource(R.string.jujutsu_title), stringResource(R.string.jujutsu_subtitle),
            iconRes = R.drawable.jujutsu_kaisen_logo, gradient = listOf(Color(0xFFBF40BF), Color(0xFFFF10F0)), onClick = onNavigateToJujutsuKaisen),
        MenuItem("diamonds", stringResource(R.string.diamonds), stringResource(R.string.diamonds_subtitle),
            iconRes = R.drawable.diamantes, gradient = listOf(Color(0xFF00E5FF), Color(0xFF2979FF)), onClick = onNavigateToDiamonds),
        MenuItem("privacy_policy", stringResource(R.string.privacy_policy), stringResource(R.string.privacy_policy_subtitle),
            icon = Icons.Default.Lock, gradient = listOf(Color(0xFF1E2749), Color(0xFF2A3A5F)), onClick = onNavigateToPrivacyPolicy)
    )

    fun open(item: MenuItem) {
        if (item.id in unlockCosts && !isUnlocked(item.id)) showUnlockDialog = item.id else item.onClick()
    }

    BackgroundBox {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Header
                item(span = { GridItemSpan(2) }) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.logo),
                                contentDescription = null,
                                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp))
                            )
                            Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp)) {
                                Text(
                                    text = stringResource(R.string.app_name),
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = stringResource(R.string.home_tagline),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = Color(0xFF00E5FF),
                                modifier = Modifier.clickable(onClick = onNavigateToEarnPoints)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.Star, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("$points", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                                }
                            }
                        }
                    }
                }

                // Featured: Sensi Lab
                item(span = { GridItemSpan(2) }) {
                    FeaturedCard(
                        imageRes = R.drawable.sensibilidad,
                        eyebrow = stringResource(R.string.home_featured),
                        title = stringResource(R.string.home_sensi_title),
                        subtitle = stringResource(R.string.home_sensi_subtitle),
                        onClick = onNavigateToSensitivity
                    )
                }

                item(span = { GridItemSpan(2) }) { HomeSectionTitle(stringResource(R.string.home_section_improve)) }
                items(improveItems.size) { i ->
                    val item = improveItems[i]
                    MenuCard(item = item, isLocked = false, onClick = { open(item) })
                }

                item(span = { GridItemSpan(2) }) {
                    FeaturedCard(
                        imageRes = R.drawable.ranking_widget,
                        eyebrow = stringResource(R.string.home_section_events),
                        title = stringResource(R.string.ranking_title),
                        subtitle = stringResource(R.string.home_ranking_subtitle),
                        onClick = onNavigateToRanking
                    )
                }

                item(span = { GridItemSpan(2) }) {
                    EarnPointsCard(points = points, onClick = onNavigateToEarnPoints)
                }

                item(span = { GridItemSpan(2) }) { HomeSectionTitle(stringResource(R.string.home_section_events)) }
                items(eventItems.size) { i ->
                    val item = eventItems[i]
                    val locked = item.id in unlockCosts && !isUnlocked(item.id)
                    MenuCard(item = item, isLocked = locked, unlockCost = unlockCosts[item.id], onClick = { open(item) })
                }

                item(span = { GridItemSpan(2) }) {
                    Text(
                        text = stringResource(R.string.home_disclaimer),
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif),
                        color = Color.White.copy(alpha = 0.5f),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
            com.emulador.gameunlocker.ui.components.BannerAdView()
        }
    }
}

@Composable
private fun FeaturedCard(imageRes: Int, eyebrow: String, title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(170.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier.fillMaxSize().background(
                    Brush.horizontalGradient(listOf(Color.Black.copy(alpha = 0.92f), Color.Black.copy(alpha = 0.15f)))
                )
            )
            Column(
                modifier = Modifier.fillMaxSize().padding(18.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(eyebrow.uppercase(), style = MaterialTheme.typography.labelMedium, color = Color(0xFFFFB800), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(title, style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Black)
                Spacer(modifier = Modifier.height(4.dp))
                Text(subtitle, style = MaterialTheme.typography.bodyMedium.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif), color = Color.White.copy(alpha = 0.85f), modifier = Modifier.fillMaxWidth(0.7f))
            }
        }
    }
}

@Composable
fun RateUsCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFD700) // Gold
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = Color.Black,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = stringResource(R.string.rate_us_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Black,
                    color = Color.Black
                )
                Text(
                    text = stringResource(R.string.rate_us_subtitle),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun MenuCard(item: MenuItem, isLocked: Boolean, unlockCost: Int? = null, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            // Background Image (if valid)
            if (item.iconRes != null) {
                Image(
                    painter = painterResource(id = item.iconRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                // Scrim for readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.8f)
                                )
                            )
                        )
                )
            } else {
                 // Standard Dark Background (only if no image)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xCC1A1A2E), // Dark blue-grey
                                    Color(0xCC0F0F1E)
                                )
                            )
                        )
                )
                
                // Header Gradient (only if no image)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = item.gradient.map { it.copy(alpha = 0.6f) }
                            )
                        )
                )
            }
            
            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                if (item.iconRes != null) {
                    // Empty spacer to push text down
                    Spacer(modifier = Modifier.weight(1f)) 
                } else if (item.icon != null) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
                
                Column {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = item.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
                
                if (isLocked) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.6f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Locked",
                                tint = Color.White.copy(alpha = 0.9f),
                                modifier = Modifier.size(40.dp)
                            )
                            if (unlockCost != null) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "$unlockCost ${stringResource(R.string.label_pts)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFFD700) // Gold color for cost
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EarnPointsCard(
    points: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFFD700), // Gold
                            Color(0xFFFF8C00)  // Dark Orange
                        )
                    )
                )
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                 Icon(
                    imageVector = Icons.Default.AddCircle, // Or Video
                    contentDescription = null,
                    tint = Color.Black,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = stringResource(R.string.get_points).uppercase(),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = Color.Black
                    )
                    Text(
                        text = stringResource(R.string.get_points_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black
                    )
                }
            }
        }
    }
}



@Composable
fun UnlockDialog(
    onDismiss: () -> Unit,
    onConfirmUnlock: () -> Unit,
    points: Int,
    required: Int
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.unlock_title)) },
        text = {
            Column {
                Text(stringResource(R.string.unlock_desc))
                Spacer(modifier = Modifier.height(8.dp))
                if (points < required) {
                    Text(
                        text = stringResource(R.string.unlock_insufficient),
                        color = Color.Red
                    )
                } else {
                     Text(
                        text = String.format(stringResource(R.string.points_balance), points),
                        color = Color.Green
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirmUnlock,
                enabled = points >= required
            ) {
                Text(stringResource(R.string.unlock_confirm, required))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.no))
            }
        }
    )
}

@androidx.compose.ui.tooling.preview.Preview
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreenContent(
            points = 120, isUnlocked = { false }, onUnlockItem = { _, _ -> },
            onNavigateToEarnPoints = {}, onNavigateToSensitivity = {}, onNavigateToGuides = {},
            onNavigateToTraining = {}, onNavigateToJujutsuKaisen = {}, onNavigateToWeapons = {},
            onNavigateToSkins = {}, onNavigateToMiniGames = {}, onNavigateToPrivacyPolicy = {},
            onNavigateToDailyReward = {}, onNavigateToDailyCodes = {}, onNavigateToCharacters = {},
            onNavigateToMaps = {}, onNavigateToVehicles = {}, onNavigateToPets = {},
            onNavigateToRanking = {}, onNavigateToTips = {}, onNavigateToDiamonds = {},
            onNavigateToGlossary = {}
        )
    }
}
