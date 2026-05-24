package com.emulador.gameunlocker.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.emulador.gameunlocker.ui.components.BannerAdView
import com.emulador.gameunlocker.ui.theme.FFCardBackground
import com.emulador.gameunlocker.ui.theme.FFDarkGrey
import com.emulador.gameunlocker.R

data class DiamondItem(
    val id: String,
    val nameRes: Int,
    val descRes: Int,
    val fullDescRes: Int, // Added for post-unlock dialog
    val cost: Int,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiamondsScreen(
    viewModel: DiamondsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val points by viewModel.points.collectAsState()
    val unlockedItems by viewModel.unlockedItems.collectAsState()

    // Dialog states
    var showUnlockDialog by remember { mutableStateOf<DiamondItem?>(null) }
    var showPostUnlockDialog by remember { mutableStateOf<DiamondItem?>(null) }

    val items = listOf(
        DiamondItem("dia_100", R.string.dia_100_name, R.string.dia_100_desc, R.string.dia_100_full_desc, 150, R.drawable.diamond_pile),
        DiamondItem("dia_310", R.string.dia_310_name, R.string.dia_310_desc, R.string.dia_310_full_desc, 450, R.drawable.diamond_pile),
        DiamondItem("dia_520", R.string.dia_520_name, R.string.dia_520_desc, R.string.dia_520_full_desc, 750, R.drawable.diamond_bag),
        DiamondItem("dia_1060", R.string.dia_1060_name, R.string.dia_1060_desc, R.string.dia_1060_full_desc, 1500, R.drawable.diamond_bag),
        DiamondItem("dia_2180", R.string.dia_2180_name, R.string.dia_2180_desc, R.string.dia_2180_full_desc, 3000, R.drawable.diamond_chest),
        DiamondItem("dia_5600", R.string.dia_5600_name, R.string.dia_5600_desc, R.string.dia_5600_full_desc, 7500, R.drawable.diamond_chest),
        DiamondItem("dia_weekly", R.string.dia_weekly_name, R.string.dia_weekly_desc, R.string.dia_weekly_full_desc, 200, R.drawable.membership_weekly),
        DiamondItem("dia_monthly", R.string.dia_monthly_name, R.string.dia_monthly_desc, R.string.dia_monthly_full_desc, 600, R.drawable.membership_monthly),
        DiamondItem("dia_levelup", R.string.dia_levelup_name, R.string.dia_levelup_desc, R.string.dia_levelup_full_desc, 400, R.drawable.level_up_pass)
    )

    // Unlock Dialog
    if (showUnlockDialog != null) {
        val item = showUnlockDialog!!
        DiamondUnlockDialog(
            onDismiss = { showUnlockDialog = null },
            onConfirmUnlock = {
                if (viewModel.spendPoints(item.cost)) {
                    viewModel.unlockItem(item.id)
                    showUnlockDialog = null
                    showPostUnlockDialog = item
                }
            },
            points = points,
            required = item.cost
        )
    }

    // Post Unlock Dialog
    if (showPostUnlockDialog != null) {
        val item = showPostUnlockDialog!!
        DiamondPostUnlockDialog(
            item = item,
            onDismiss = { showPostUnlockDialog = null }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.diamonds)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                actions = {
                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .background(Color(0xFF2D2D2D), RoundedCornerShape(16.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.points_balance, points),
                            color = Color(0xFFFFD700),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            )
        },
        containerColor = Color.Transparent
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1E1E2E), // Dark Blue-Grey
                            Color(0xFF0F0F1E)  // Almost Black
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                // Info Banner
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF2A2A3A)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "💡",
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                        Column {
                            Text(
                                text = stringResource(R.string.diamonds_subtitle),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = stringResource(R.string.get_points_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(items) { item ->
                        val isUnlocked = unlockedItems.contains(item.id)
                        DiamondItemCard(
                            item = item,
                            isUnlocked = isUnlocked,
                            onClick = {
                                if (!isUnlocked) {
                                    showUnlockDialog = item
                                } else {
                                    showPostUnlockDialog = item
                                }
                            }
                        )
                    }
                    
                    item {
                        Spacer(modifier = Modifier.height(60.dp))
                    }
                }
                
                BannerAdView()
            }
        }
    }
}

@Composable
fun DiamondItemCard(
    item: DiamondItem,
    isUnlocked: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.8f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = FFCardBackground
        ),
        border = if (isUnlocked) BorderStroke(2.dp, Color(0xFFFFD700)) else null
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(Color.Black)
                ) {
                    Image(
                        painter = painterResource(item.imageRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop, // Or Fit depending on generic image
                        modifier = Modifier.fillMaxSize()
                    )
                    
                    if (!isUnlocked) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.6f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Locked",
                                tint = Color.White,
                                modifier = Modifier.size(48.dp)
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(FFDarkGrey)
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(item.nameRes),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    if (isUnlocked) {
                        Text(
                            text = stringResource(R.string.msg_unlocked),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF00FF00)
                        )
                    } else {
                        Text(
                            text = "${item.cost} pts",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFD700)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DiamondUnlockDialog(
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
                        text = stringResource(R.string.points_balance, points),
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

@Composable
fun DiamondPostUnlockDialog(
    item: DiamondItem,
    onDismiss: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var showSuccess by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { 
            Text(
                if (showSuccess) stringResource(R.string.info_sent)
                else stringResource(R.string.unlocked_success_title)
            ) 
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (showSuccess) {
                    Icon(
                        painter = painterResource(R.drawable.diamond_bag), // Default icon
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.unlock_final_msg),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Green
                    )
                } else {
                    Image(
                        painter = painterResource(item.imageRes),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .padding(bottom = 16.dp),
                        contentScale = ContentScale.Fit
                    )
                    Text(stringResource(item.fullDescRes)) // Full description
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(stringResource(R.string.unlocked_success_msg))
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text(stringResource(R.string.enter_email)) },
                        placeholder = { Text(stringResource(R.string.email_hint)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        confirmButton = {
            if (!showSuccess) {
                Button(
                    onClick = { showSuccess = true },
                    enabled = email.contains("@") && email.contains(".")
                ) {
                    Text(stringResource(R.string.send_info))
                }
            } else {
                Button(onClick = onDismiss) {
                    Text(stringResource(R.string.btn_ok))
                }
            }
        },
        dismissButton = {
            if (!showSuccess) {
                TextButton(onClick = onDismiss) {
                    Text(stringResource(R.string.back))
                }
            }
        }
    )
}
