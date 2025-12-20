package com.example.ffguide.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ffguide.R
import androidx.lifecycle.ViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import com.example.ffguide.data.RankingManager

@HiltViewModel
class RankingViewModel @Inject constructor(
    private val rankingManager: RankingManager
) : ViewModel() {
    // Expose registration state
    var isRegistered by mutableStateOf(rankingManager.isRegistered())
        private set
        
    var username by mutableStateOf(rankingManager.getUsername())
        private set

    fun register(name: String, email: String) {
        rankingManager.registerUser(name, email)
        isRegistered = true
        username = name
    }
}

@Composable
fun RankingScreen(
    viewModel: RankingViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1E1E2E),
                        Color(0xFF0F0F1E)
                    )
                )
            )
    ) {
        if (!viewModel.isRegistered) {
            // Local state for the form inputs
            var inputName by remember { mutableStateOf("") }
            var inputEmail by remember { mutableStateOf("") }
            
            RegistrationForm(
                username = inputName,
                onUsernameChange = { inputName = it },
                email = inputEmail,
                onEmailChange = { inputEmail = it },
                onRegister = { viewModel.register(inputName, inputEmail) },
                onNavigateBack = onNavigateBack
            )
        } else {
            FullRankingList(
                currentUser = viewModel.username,
                onNavigateBack = onNavigateBack
            )
        }
    }
}

@Composable
fun RegistrationForm(
    username: String,
    onUsernameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    onRegister: () -> Unit,
    onNavigateBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text(
                text = stringResource(R.string.ranking_register_title),
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))

        Icon(
            imageVector = Icons.Default.Star, 
            contentDescription = null,
            tint = Color(0xFFFFD700),
            modifier = Modifier.size(80.dp)
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.ranking_join_title),
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = stringResource(R.string.ranking_join_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = username,
            onValueChange = onUsernameChange,
            label = { Text(stringResource(R.string.label_username)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF00D9FF),
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = Color(0xFF00D9FF),
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text(stringResource(R.string.label_email)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF00D9FF),
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = Color(0xFF00D9FF),
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onRegister,
            enabled = username.isNotBlank() && email.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF00D9FF)
            )
        ) {
            Text(
                text = stringResource(R.string.btn_continue),
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun FullRankingList(
    currentUser: String,
    onNavigateBack: () -> Unit
) {
    val mockUsers = listOf(
        RankingUser(1, "ProPlayer_99", 15420, true),
        RankingUser(2, "MasterFF", 14850, true),
        RankingUser(3, "KellyFan", 13200, false),
        RankingUser(4, "HeadshotKing", 12100, false),
        RankingUser(5, "BooyahMaster", 11500, false),
        // Add current user to the list for demo
        RankingUser(156, currentUser, 0, false)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Column {
                Text(
                    text = stringResource(R.string.ranking_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.ranking_season_info),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Prize Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color(0xFFFFD700), Color(0xFFFFA500))
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color.Black,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = stringResource(R.string.ranking_prize_label),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Black.copy(alpha = 0.8f)
                    )
                    Text(
                        text = stringResource(R.string.ranking_prize_value),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // List
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            mockUsers.forEach { user ->
                // Highlight current user
                val isMe = user.name == currentUser
                val backgroundColor = if (isMe) Color(0xFF00D9FF).copy(alpha = 0.2f) else Color.Black.copy(alpha = 0.3f)
                val borderColor = if (isMe) Color(0xFF00D9FF) else Color.Transparent

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(backgroundColor, RoundedCornerShape(8.dp))
                        .border(1.dp, borderColor, RoundedCornerShape(8.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Rank
                    Text(
                        text = "#${user.rank}",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (user.rank <= 3) Color(0xFFFFD700) else Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(40.dp)
                    )

                    // Name
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = user.name,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (isMe) {
                            Text(
                                text = stringResource(R.string.ranking_you),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF00D9FF)
                            )
                        }
                    }

                    // Points
                    Text(
                        text = "${user.points}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFF00FF88),
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
