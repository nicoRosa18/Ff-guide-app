package com.example.ffguide.ui.screens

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
import androidx.compose.material.icons.filled.Send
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
import com.example.ffguide.R
import com.example.ffguide.ui.components.BannerAdView
import com.example.ffguide.ui.theme.FFBackground
import com.example.ffguide.ui.theme.FFCardBackground
import com.example.ffguide.ui.theme.FFDarkGrey

data class JkItem(
    val id: String,
    val nameRes: Int,
    val descRes: Int,
    val fullDescRes: Int,
    val cost: Int,
    val imageRes: Int? = null 
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JujutsuKaisenScreen(
    viewModel: JujutsuKaisenViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val points by viewModel.points.collectAsState()
    val unlockedItems by viewModel.unlockedItems.collectAsState()
    
    // Dialog states
    var showUnlockDialog by remember { mutableStateOf<JkItem?>(null) }
    var showPostUnlockDialog by remember { mutableStateOf<JkItem?>(null) }
    
    val items = listOf(
        JkItem("jk_gojo", R.string.jk_gojo_name, R.string.jk_gojo_desc, R.string.jk_gojo_full_desc, 40, R.drawable.satoru_gojo),
        JkItem("jk_ritual_red", R.string.jk_ritual_red_name, R.string.jk_ritual_red_desc, R.string.jk_ritual_red_full_desc, 30, R.drawable.ritual_red),
        JkItem("jk_yuji", R.string.jk_yuji_name, R.string.jk_yuji_desc, R.string.jk_yuji_full_desc, 30, R.drawable.yuji_itadori),
        JkItem("jk_megumi", R.string.jk_megumi_name, R.string.jk_megumi_desc, R.string.jk_megumi_full_desc, 30, R.drawable.megumi_fushiguro),
        JkItem("jk_nobara", R.string.jk_nobara_name, R.string.jk_nobara_desc, R.string.jk_nobara_full_desc, 30, R.drawable.nobara_kugisaki),
        JkItem("jk_sukuna", R.string.jk_sukuna_name, R.string.jk_sukuna_desc, R.string.jk_sukuna_full_desc, 30, R.drawable.ryomen_sukuna),
        JkItem("jk_truck", R.string.jk_truck_name, R.string.jk_truck_desc, R.string.jk_truck_full_desc, 20, R.drawable.jujutsu_monster_truck),
        JkItem("jk_nanami", R.string.jk_nanami_name, R.string.jk_nanami_desc, R.string.jk_nanami_full_desc, 20, R.drawable.nanami_glasses)
    )

    // Unlock Dialog
    if (showUnlockDialog != null) {
        val item = showUnlockDialog!!
        UnlockDialog2(
            onDismiss = { showUnlockDialog = null },
            onConfirmUnlock = {
                if (viewModel.spendPoints(item.cost)) {
                    viewModel.unlockItem(item.id)
                    showUnlockDialog = null
                    showPostUnlockDialog = item // Show post-unlock dialog
                }
            },
            points = points,
            required = item.cost
        )
    }

    // Post Unlock (Info & Email) Dialog
    if (showPostUnlockDialog != null) {
        val item = showPostUnlockDialog!!
        PostUnlockDialog(
            item = item,
            onDismiss = { showPostUnlockDialog = null }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.jujutsu_title)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                actions = {
                   // Points Badge
                   Surface(
                       shape = RoundedCornerShape(20.dp),
                       color = Color(0xFF00E5FF), 
                       modifier = Modifier.padding(end = 16.dp)
                   ) {
                       Row(
                           modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                           verticalAlignment = Alignment.CenterVertically
                       ) {
                           Text(
                               text = "$points",
                               style = MaterialTheme.typography.titleMedium,
                               fontWeight = FontWeight.Bold,
                               color = Color.Black
                           )
                       }
                   }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = FFDarkGrey,
                    titleContentColor = Color(0xFFBF40BF), 
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Brush.verticalGradient(listOf(FFBackground, FFDarkGrey)))
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(items) { item ->
                    val isLocked = !unlockedItems.contains(item.id)
                    JkItemCard(
                        item = item, 
                        isLocked = isLocked,
                        onClick = {
                            if (isLocked) {
                                showUnlockDialog = item
                            } else {
                                // If already unlocked, show info again
                                showPostUnlockDialog = item
                            }
                        }
                    )
                }
            }
            
            BannerAdView()
        }
    }
}

@Composable
fun JkItemCard(item: JkItem, isLocked: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = FFCardBackground),
        border = BorderStroke(1.dp, Color(0xFFBF40BF).copy(alpha = 0.5f))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (item.imageRes != null) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                
                // Gradient Scrim for text readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.9f)
                                ),
                                startY = 100f
                            )
                        )
                )
            }
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = if (item.imageRes != null) Arrangement.Bottom else Arrangement.Center
            ) {
                if (item.imageRes == null) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color.Black.copy(alpha = 0.3f), shape = MaterialTheme.shapes.medium),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(item.nameRes).take(1),
                            style = MaterialTheme.typography.displayMedium,
                            color = Color(0xFFFF10F0) 
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Text(
                    text = stringResource(item.nameRes),
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                
                Text(
                    text = stringResource(item.descRes),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray,
                    maxLines = 2,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }

            if (isLocked) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.7f)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Locked",
                            tint = Color.White,
                            modifier = Modifier.size(36.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${item.cost} ${stringResource(R.string.label_pts)}",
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

// Renamed to avoid conflicts if needed, or simply reused
@Composable
fun UnlockDialog2(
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

@Composable
fun PostUnlockDialog(
    item: JkItem,
    onDismiss: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var sent by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { 
            Text(
                if (sent) stringResource(R.string.info_sent) else stringResource(R.string.unlocked_success_title)
            ) 
        },
        text = {
            Column {
                // Image Header
                if (item.imageRes != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .background(Color.Black, shape = RoundedCornerShape(8.dp))
                    ) {
                        Image(
                            painter = painterResource(id = item.imageRes),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                if (sent) {
                     Text(
                         text = stringResource(R.string.unlock_final_msg),
                         color = MaterialTheme.colorScheme.primary,
                         style = MaterialTheme.typography.titleMedium,
                         fontWeight = FontWeight.Bold,
                         textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                         modifier = Modifier.fillMaxWidth()
                     )
                } else {
                    // Item Title
                    Text(
                        text = stringResource(item.nameRes),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Description
                    Text(
                        text = stringResource(item.fullDescRes),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Divider()
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Email Prompt
                    Text(
                        text = stringResource(R.string.unlocked_success_msg),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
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
            if (!sent) {
                Button(
                    onClick = { sent = true },
                    enabled = email.isNotEmpty() && email.contains("@")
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
            if (!sent) {
                TextButton(onClick = onDismiss) {
                   Text(stringResource(R.string.no)) // Or Cancel
                }
            }
        }
    )
}
