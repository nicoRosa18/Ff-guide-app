package com.emulador.gameunlocker.ui.screens
import com.emulador.gameunlocker.R


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun AccountsScreen(
    onNavigateBack: () -> Unit,
    viewModel: AccountsViewModel = hiltViewModel()
) {
    val points by viewModel.points.collectAsState()
    val showUnlockDialog by viewModel.showUnlockDialog.collectAsState()
    val showPostUnlockDialog by viewModel.showPostUnlockDialog.collectAsState()
    val showInsufficientPointsDialog by viewModel.showInsufficientPointsDialog.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF6A1B9A),
                                Color(0xFF4A148C)
                            )
                        )
                    )
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    Text(
                        text = stringResource(R.string.accounts_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    PointsDisplay(points = points)
                }
            }

            // Subtitle area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.accounts_subtitle),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.acc_full_desc),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            // Account List
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(viewModel.accountTiers) { tier ->
                    AccountCard(
                        tier = tier,
                        onClick = { viewModel.onAccountClicked(tier) }
                    )
                }
            }
        }

        // Dialogs
        if (showUnlockDialog != null) {
            val tier = showUnlockDialog!!
            
            AlertDialog(
                onDismissRequest = { viewModel.dismissUnlockDialog() },
                title = { Text(stringResource(R.string.unlock_title)) },
                text = {
                    Column {
                        Text(stringResource(R.string.unlock_desc) + " ${tier.cost} pts")
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { viewModel.unlockAccount(tier) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE65100))
                    ) {
                        Text(stringResource(R.string.unlock_confirm, tier.cost))
                    }
                },
                dismissButton = {
                    TextButton(onClick = { viewModel.dismissUnlockDialog() }) {
                        Text(stringResource(R.string.back))
                    }
                }
            )
        }

        if (showPostUnlockDialog != null) {
            PostUnlockDialog(
                tier = showPostUnlockDialog!!,
                onDismiss = { viewModel.dismissPostUnlockDialog() }
            )
        }

        if (showInsufficientPointsDialog) {
            AlertDialog(
                onDismissRequest = { viewModel.dismissInsufficientPointsDialog() },
                title = { Text(text = "Ups!") },
                text = { Text(stringResource(R.string.unlock_insufficient)) },
                confirmButton = {
                    Button(onClick = { viewModel.dismissInsufficientPointsDialog() }) {
                        Text(stringResource(R.string.btn_ok))
                    }
                }
            )
        }
    }
}

@Composable
fun AccountCard(
    tier: AccountTier,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = tier.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(id = tier.nameRes),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(id = tier.descRes),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.LightGray
                )
            }
            
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Locked",
                    tint = Color(0xFFFFD700), // Gold
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "${tier.cost} pts",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFFFFD700),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun PointsDisplay(points: Int) {
    Box(
        modifier = Modifier
            .padding(start = 16.dp)
            .background(Color(0xFF2D2D2D), RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$points pts", 
            color = Color(0xFFFFD700),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun PostUnlockDialog(
    tier: AccountTier,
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
                        painter = painterResource(tier.imageRes),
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
                        painter = painterResource(tier.imageRes),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp) // Smaller than full screen
                            .padding(bottom = 8.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Text(
                        text = stringResource(tier.nameRes),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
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
