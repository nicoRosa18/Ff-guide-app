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
        unlockManager.grantAdSkips(5)
    }
}

data class MenuItem(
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
    onNavigateToWeapons: () -> Unit,
    onNavigateToSkins: () -> Unit,
    onNavigateToMiniGames: () -> Unit,
    onNavigateToPrivacyPolicy: () -> Unit,
    onNavigateToDailyReward: () -> Unit,
    onNavigateToCharacters: () -> Unit,
    onNavigateToMaps: () -> Unit,
    onNavigateToVehicles: () -> Unit,
    onNavigateToPets: () -> Unit,
    onNavigateToRanking: () -> Unit,
    onNavigateToTips: () -> Unit,
    onNavigateToDiamonds: () -> Unit,
    onNavigateToMacros: () -> Unit,
    onNavigateToRecovery: () -> Unit,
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
        onNavigateToSensitivity = onNavigateToSensitivity,
        onNavigateToWeapons = onNavigateToWeapons,
        onNavigateToSkins = onNavigateToSkins,
        onNavigateToMiniGames = onNavigateToMiniGames,
        onNavigateToPrivacyPolicy = onNavigateToPrivacyPolicy,
        onNavigateToDailyReward = onNavigateToDailyReward,
        onNavigateToCharacters = onNavigateToCharacters,
        onNavigateToMaps = onNavigateToMaps,
        onNavigateToVehicles = onNavigateToVehicles,
        onNavigateToPets = onNavigateToPets,
        onNavigateToRanking = onNavigateToRanking,
        onNavigateToTips = onNavigateToTips,
        onNavigateToDiamonds = onNavigateToDiamonds,
        onNavigateToMacros = onNavigateToMacros,
        onNavigateToRecovery = onNavigateToRecovery,
        onNavigateBack = onNavigateBack
    )
}

@Composable
fun HomeScreenContent(
    points: Int,
    adSkips: Int,
    onRateUs: () -> Unit,
    onClaimReward: () -> Unit,
    onNavigateToSensitivity: () -> Unit,
    onNavigateToWeapons: () -> Unit,
    onNavigateToSkins: () -> Unit,
    onNavigateToMiniGames: () -> Unit,
    onNavigateToPrivacyPolicy: () -> Unit,
    onNavigateToDailyReward: () -> Unit,
    onNavigateToCharacters: () -> Unit,
    onNavigateToMaps: () -> Unit,
    onNavigateToVehicles: () -> Unit,
    onNavigateToPets: () -> Unit,
    onNavigateToRanking: () -> Unit,
    onNavigateToTips: () -> Unit,
    onNavigateToDiamonds: () -> Unit,
    onNavigateToMacros: () -> Unit,
    onNavigateToRecovery: () -> Unit,
    onNavigateBack: () -> Unit
) {


    val menuItems = listOf(
        MenuItem(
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
            title = stringResource(R.string.weapons),
            subtitle = stringResource(R.string.weapons_subtitle),
            iconRes = R.drawable.armas,
            gradient = listOf(
                Color(0xFFBF40BF), // Neon Purple
                Color(0xFFFF10F0)
            ),
            onClick = onNavigateToWeapons
        ),
        MenuItem(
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
            title = stringResource(R.string.tips_tricks),
            subtitle = stringResource(R.string.tips_tricks_subtitle),
            icon = Icons.Default.Star,
            gradient = listOf(
                Color(0xFF7B68EE), // Purple
                Color(0xFF9370DB)
            ),
            onClick = onNavigateToTips
        ),
        MenuItem(
            title = stringResource(R.string.recovery_title),
            subtitle = stringResource(R.string.recovery_subtitle),
            icon = Icons.Default.Person,
            gradient = listOf(
                Color(0xFF8E2DE2),
                Color(0xFF4A00E0)
            ),
            onClick = onNavigateToRecovery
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

            // Rate Us Widget
            item(span = { GridItemSpan(2) }) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    RateAppCard(
                        adSkips = adSkips,
                        onRateClick = onRateUs,
                        onClaimClick = onClaimReward
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Daily Code Featured Button
            item(span = { GridItemSpan(2) }) {
                DailyCodeFeaturedCard(onClick = onNavigateToMacros)
            }

            // Account Recovery Featured Button
            item(span = { GridItemSpan(2) }) {
                RecoveryFeaturedCard(onClick = onNavigateToRecovery)
            }

            // Menu Items
            items(menuItems.size) { index ->
                MenuCard(menuItems[index])
            }
        }
    }
}

@Composable
fun MenuCard(item: MenuItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = item.onClick),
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
                    // Empty spacer to push text down, or nothing if we want title top/bottom?
                    // User probably wants the image visible. 
                    // Let's keep the standard layout but maybe add an icon overlay or just text at bottom.
                    // If full image, maybe we don't need top icon overlap.
                    Spacer(modifier = Modifier.weight(1f)) // Push text to bottom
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
            }
        }
    }
}

@Composable
fun RateAppCard(
    adSkips: Int,
    onRateClick: () -> Unit,
    onClaimClick: () -> Unit
) {
    var hasClickedRate by remember { mutableStateOf(false) }
    var showConfirmDialog by remember { mutableStateOf(false) }

    if (showConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmDialog = false },
            title = { Text(text = stringResource(R.string.rate_confirm_title)) },
            text = { Text(text = stringResource(R.string.rate_confirm_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClaimClick()
                        showConfirmDialog = false
                    }
                ) {
                    Text(stringResource(R.string.yes))
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmDialog = false }) {
                    Text(stringResource(R.string.no))
                }
            }
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier.background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF2E3192), // Deep Blue
                        Color(0xFF1BFFFF)  // Cyan accent
                    )
                )
            )
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Text Column (Left)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.rate_us_title), // "CALIFICANOS 5 ESTRELLAS"
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = stringResource(R.string.rate_us_subtitle), // "¡OBTEN 5 AD SKIPS...!"
                        style = MaterialTheme.typography.titleSmall, // Bigger than bodySmall
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        lineHeight = 18.sp // Tighter lines for impact
                    )
                }
                
                Spacer(modifier = Modifier.width(8.dp))
                
                // Right Side: Stars + 3D Button
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // 5 Stars Row (Black)
                    Row {
                        repeat(5) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color.Black, // Requested: Black
                                modifier = Modifier.size(20.dp) // Slightly bigger stars
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // 3D Clash Royale Style Button
                    val buttonColor = if (hasClickedRate) Color(0xFFFFD700) else Color.White
                    val shadowColor = if (hasClickedRate) Color(0xFFC6A500) else Color(0xFFCFD8DC) // Darker Gold or Grey
                    val buttonText = if (hasClickedRate) stringResource(R.string.claim_button) else stringResource(R.string.rate_button)
                    
                    Box(
                        modifier = Modifier
                            .height(48.dp) // Taller button
                            .width(130.dp)
                            .clickable {
                                if (hasClickedRate) {
                                    showConfirmDialog = true
                                } else {
                                    onRateClick()
                                    hasClickedRate = true
                                }
                            }
                    ) {
                        // Shadow Layer
                        Surface(
                            color = shadowColor,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(top = 6.dp) // Offset for 3D depth
                        ) {}
                        
                        // Foreground Layer
                        Surface(
                            color = buttonColor,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(bottom = 6.dp) // Push up to reveal shadow
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = buttonText,
                                    fontWeight = FontWeight.Black,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }
            }
        }
    }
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
            onNavigateToSensitivity = {},
            onNavigateToWeapons = {},
            onNavigateToSkins = {},
            onNavigateToMiniGames = {},
            onNavigateToPrivacyPolicy = {},
            onNavigateToDailyReward = {},
            onNavigateToCharacters = {},
            onNavigateToMaps = {},
            onNavigateToVehicles = {},
            onNavigateToPets = {},
            onNavigateToRanking = {},
            onNavigateToTips = {},
            onNavigateToDiamonds = {},
            onNavigateToMacros = {},
            onNavigateToRecovery = {},
            onNavigateBack = {}
        )
    }
}

@Composable
fun DailyCodeFeaturedCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFF6B00), // Vibrant Orange
                            Color(0xFFFF0080), // Hot Pink
                            Color(0xFFFF00FF)  // Magenta
                        )
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Side - Text
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = stringResource(R.string.daily_code_featured_title),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        fontSize = 20.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.daily_code_featured_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.95f),
                        fontSize = 13.sp
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                // Right Side - Button
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    modifier = Modifier
                        .height(50.dp)
                        .width(140.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = stringResource(R.string.btn_get_code),
                            fontWeight = FontWeight.Black,
                            style = MaterialTheme.typography.titleSmall,
                            color = Color(0xFFFF0080),
                            fontSize = 14.sp,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RecoveryFeaturedCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF8E2DE2), // Deep Purple
                            Color(0xFF4A00E0)  // Intense Blue/Violet
                        )
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Side - Text
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = stringResource(R.string.recovery_featured_title),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        fontSize = 20.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.recovery_featured_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.95f),
                        fontSize = 13.sp
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                // Right Side - Button
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    modifier = Modifier
                        .height(50.dp)
                        .width(140.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = stringResource(R.string.btn_recover_now),
                            fontWeight = FontWeight.Black,
                            style = MaterialTheme.typography.titleSmall,
                            color = Color(0xFF4A00E0),
                            fontSize = 14.sp,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}
