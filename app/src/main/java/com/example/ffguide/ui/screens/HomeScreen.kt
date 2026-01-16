package com.example.ffguide.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.example.ffguide.ui.components.BackgroundBox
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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.compose.ui.res.stringResource
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import com.example.ffguide.R
import com.example.ffguide.data.PointsManager
import com.example.ffguide.data.UnlockManager
import com.example.ffguide.navigation.Screen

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

    fun grantRateUsReward() {
        if (!pointsManager.isRateUsClaimed()) {
            pointsManager.earnPoints(15)
            pointsManager.setRateUsClaimed()
        }
    }

    fun earnRandomPoints(): Int {
        return pointsManager.earnRandomPoints()
    }

    fun spendPoints(amount: Int): Boolean {
        return pointsManager.spendPoints(amount)
    }

    fun isItemUnlocked(id: String): Boolean {
        // We will overload isUnlocked in UnlockManager or just check helper
        // Since we are adding IDs new, let's treat "unlocked" if id is in set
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
    onNavigateBack: () -> Unit
) {
    val points by viewModel.points.collectAsState()
    val adSkips by viewModel.adSkips.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current

    HomeScreenContent(
        points = points,
        adSkips = adSkips,
        onRateUs = {
             val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://play.google.com/store/apps/details?id=${context.packageName}")
            }
            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                // Ignore errors
            }
        },
        onClaimReward = {
            viewModel.grantRateUsReward()
        },
        onNavigateToEarnPoints = onNavigateToEarnPoints,
        onUnlockItem = { id ->
             val cost = if (id == "jujutsu_kaisen" || id == "diamonds") 100 else 150
             viewModel.spendPoints(cost)
             viewModel.unlockItem(id)
        },
        checkIfUnlocked = { id -> viewModel.isItemUnlocked(id) },
        onNavigateToSensitivity = onNavigateToSensitivity,
        onNavigateToJujutsuKaisen = onNavigateToJujutsuKaisen,
        onNavigateToWeapons = onNavigateToWeapons,
        onNavigateToSkins = onNavigateToSkins,
        onNavigateToMiniGames = onNavigateToMiniGames,
        onNavigateToPrivacyPolicy = onNavigateToPrivacyPolicy,
        onNavigateToDailyReward = onNavigateToDailyReward,
        onNavigateToDailyCodes = onNavigateToDailyCodes,
        onNavigateToRecoverAccount = onNavigateToRecoverAccount,
        onNavigateToCharacters = onNavigateToCharacters,
        onNavigateToMaps = onNavigateToMaps,
        onNavigateToVehicles = onNavigateToVehicles,
        onNavigateToPets = onNavigateToPets,
        onNavigateToRanking = onNavigateToRanking,
        onNavigateToTips = onNavigateToTips,
        onNavigateToDiamonds = onNavigateToDiamonds,
        onNavigateToMacros = onNavigateToMacros,
        onNavigateBack = onNavigateBack
    )
}

@Composable
fun HomeScreenContent(
    points: Int,
    adSkips: Int,
    onRateUs: () -> Unit,
    onClaimReward: () -> Unit,
    onNavigateToEarnPoints: () -> Unit,
    onUnlockItem: (String) -> Unit,
    checkIfUnlocked: (String) -> Boolean,
    onNavigateToSensitivity: () -> Unit,
    onNavigateToJujutsuKaisen: () -> Unit,
    onNavigateToWeapons: () -> Unit,
    onNavigateToSkins: () -> Unit,
    onNavigateToMiniGames: () -> Unit,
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
    onNavigateBack: () -> Unit
) {

    var showUnlockDialog by remember { mutableStateOf<String?>(null) }



    fun getUnlockCost(id: String): Int {
        return when (id) {
            "jujutsu_kaisen", "diamonds" -> 100
            "daily_codes" -> 75
            "recover_account" -> 125
            else -> 150
        }
    }

    if (showUnlockDialog != null) {
        val itemId = showUnlockDialog!!
        val cost = getUnlockCost(itemId)
        UnlockDialog(
            onDismiss = { showUnlockDialog = null },
            onConfirmUnlock = {
                onUnlockItem(itemId)
                showUnlockDialog = null
            },
            points = points,
            required = cost
        )
    }

    val menuItems = listOf(
        MenuItem(
            id = "jujutsu_kaisen",
            title = stringResource(R.string.jujutsu_title),
            subtitle = stringResource(R.string.jujutsu_subtitle),
            iconRes = R.drawable.jujutsu_kaisen_logo,
            gradient = listOf(
                Color(0xFFBF40BF), // Neon Purple
                Color(0xFFFF10F0)
            ),
            onClick = onNavigateToJujutsuKaisen
        ),
        MenuItem(
            id = "sensitivity",
            title = stringResource(R.string.sensitivity),
            subtitle = stringResource(R.string.sensitivity_subtitle),
            iconRes = R.drawable.sensibilidad,
            gradient = listOf(
                Color(0xFF39FF14), // Neon Green
                Color(0xFF00FF88)
            ),
            onClick = onNavigateToSensitivity
        ),
        MenuItem(
            id = "skins",
            title = stringResource(R.string.skins),
            subtitle = stringResource(R.string.skins_subtitle),
            iconRes = R.drawable.skins,
            gradient = listOf(
                Color(0xFF00D9FF), // Neon Blue
                Color(0xFF0099FF)
            ),
            onClick = onNavigateToSkins
        ),
        MenuItem(
            id = "diamonds",
            title = stringResource(R.string.diamonds),
            subtitle = stringResource(R.string.diamonds_subtitle),
            iconRes = R.drawable.diamantes,
            gradient = listOf(
                Color(0xFF00E5FF),
                Color(0xFF2979FF)
            ),
            onClick = onNavigateToDiamonds
        ),
        MenuItem(
            id = "macros",
            title = stringResource(R.string.macros),
            subtitle = stringResource(R.string.macros_subtitle),
            iconRes = R.drawable.macros,
            gradient = listOf(
                Color(0xFFFF3D00),
                Color(0xFFFF9100)
            ),
            onClick = onNavigateToMacros
        ),
        MenuItem(
            id = "daily_codes",
            title = stringResource(R.string.daily_codes),
            subtitle = stringResource(R.string.daily_codes_subtitle),
            iconRes = R.drawable.daily_codes_logo,
            gradient = listOf(
                Color(0xFF00C853), // Green
                Color(0xFF64DD17)
            ),
            onClick = onNavigateToDailyCodes
        ),
        MenuItem(
            id = "recover_account",
            title = stringResource(R.string.recover_account),
            subtitle = stringResource(R.string.recover_account_subtitle),
            iconRes = R.drawable.recover_account_logo,
            gradient = listOf(
                Color(0xFF2962FF), // Blue
                Color(0xFF448AFF)
            ),
            onClick = onNavigateToRecoverAccount
        ),
        MenuItem(
            id = "daily_rewards",
            title = stringResource(R.string.daily_rewards),
            subtitle = stringResource(R.string.daily_rewards_subtitle),
            iconRes = R.drawable.dailyrewards,
            gradient = listOf(
                Color(0xFFFF9500), // Orange
                Color(0xFFFF6B00)
            ),
            onClick = onNavigateToDailyReward
        ),
        MenuItem(
            id = "characters",
            title = stringResource(R.string.characters),
            subtitle = stringResource(R.string.characters_subtitle),
            iconRes = R.drawable.personajes,
            gradient = listOf(
                Color(0xFF00C9FF),
                Color(0xFF92FE9D)
            ),
            onClick = onNavigateToCharacters
        ),

        MenuItem(
            id = "vehicles",
            title = stringResource(R.string.vehicles),
            subtitle = stringResource(R.string.vehicles_subtitle),
            iconRes = R.drawable.vehiculos,
            gradient = listOf(
                Color(0xFFFF3B3B), // Red
                Color(0xFFFF6B6B)
            ),
            onClick = onNavigateToVehicles
        ),
        MenuItem(
            id = "pet_skills",
            title = stringResource(R.string.pet_skills),
            subtitle = stringResource(R.string.pet_skills_subtitle),
            iconRes = R.drawable.mascotas,
            // icon = Icons.Default.Favorite,
            gradient = listOf(
                Color(0xFFFF69B4), // Pink
                Color(0xFFFF1493)
            ),
            onClick = onNavigateToPets
        ),
        MenuItem(
            id = "mini_games",
            title = stringResource(R.string.mini_games),
            subtitle = stringResource(R.string.mini_games_subtitle),
            iconRes = R.drawable.minijuegos,
            gradient = listOf(
                Color(0xFFFF10F0), // Neon Pink
                Color(0xFFBF40BF)
            ),
            onClick = onNavigateToMiniGames
        ),
        MenuItem(
            id = "privacy_policy",
            title = stringResource(R.string.privacy_policy),
            subtitle = stringResource(R.string.privacy_policy_subtitle),
            icon = Icons.Default.Info,
            gradient = listOf(
                Color(0xFF1E2749),
                Color(0xFF2A3A5F)
            ),
            onClick = onNavigateToPrivacyPolicy
        ),
        MenuItem(
            id = "tips_tricks",
            title = stringResource(R.string.tips_tricks),
            subtitle = stringResource(R.string.tips_tricks_subtitle),
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFF7B68EE), // Purple
                Color(0xFF9370DB)
            ),
            onClick = onNavigateToTips
        )
    )



    BackgroundBox {
        // Space Background removed, using BackgroundBox
        /*
        Image(
            painter = painterResource(id = R.drawable.game_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        */
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header Card
            item(span = { GridItemSpan(2) }) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1A1A2E) // Dark blue-grey
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Back Arrow
                        androidx.compose.material3.IconButton(
                            onClick = onNavigateBack,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.app_name), // Premios FF
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Ultimate Companion",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                        
                        // Points Badge
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color(0xFF00E5FF), // Cyan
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
                    }
                }
            }

            // Weekly Ranking Widget
            item(span = { GridItemSpan(2) }) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp) // Approximate height to match a "widget" feel or grid item
                        .padding(vertical = 8.dp)
                        .clickable(onClick = onNavigateToRanking),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        // Background Image
                        Image(
                            painter = painterResource(id = R.drawable.ranking_widget),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        
                        // Scrim for text readability (Gradient at bottom)
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            Color.Black.copy(alpha = 0.9f)
                                        ),
                                        startY = 100f // Start gradient earlier or just let it default
                                    )
                                )
                        )
                        
                        // Content
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.Bottom, // Align to bottom
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Kept text for now, can be removed if image has text
                            Text(
                                text = stringResource(R.string.ranking_title).uppercase(),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Text(
                                text = stringResource(R.string.ranking_subtitle).uppercase(),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // Earn Points Widget
            item(span = { GridItemSpan(2) }) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    EarnPointsCard(
                         points = points,
                         onClick = onNavigateToEarnPoints
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Rate Us Widget
            item(span = { GridItemSpan(2) }) {
                RateUsCard(
                    onClick = {
                        onRateUs()
                        onClaimReward()
                    }
                )
            }

            // Menu Items
            val alwaysUnlockedIds = listOf("mini_games", "privacy_policy", "tips_tricks", "daily_rewards")
            items(menuItems.size) { index ->
                val item = menuItems[index]
                val isUnlocked = alwaysUnlockedIds.contains(item.id) || checkIfUnlocked(item.id)
                val cost = getUnlockCost(item.id)
                MenuCard(
                    item = item,
                    isLocked = !isUnlocked,
                    unlockCost = cost,
                    onClick = {
                        if (isUnlocked) {
                             item.onClick()
                        } else {
                             showUnlockDialog = item.id
                        }
                    }
                )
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
            points = 2500,
            adSkips = 5,
            onRateUs = {},
            onClaimReward = {},
            onNavigateToEarnPoints = {},
            onUnlockItem = {},
            checkIfUnlocked = { true },
            onNavigateToSensitivity = {},
        onNavigateToJujutsuKaisen = {},
        onNavigateToWeapons = {},
            onNavigateToSkins = {},
            onNavigateToMiniGames = {},
            onNavigateToPrivacyPolicy = {},
            onNavigateToDailyReward = {},
            onNavigateToDailyCodes = {},
            onNavigateToRecoverAccount = {},
            onNavigateToCharacters = {},
            onNavigateToMaps = {},
            onNavigateToVehicles = {},
            onNavigateToPets = {},
            onNavigateToRanking = {},
            onNavigateToTips = {},
            onNavigateToDiamonds = {},
            onNavigateToMacros = {},
            onNavigateBack = {}
        )
    }
}
