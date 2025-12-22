package com.ombustudios.emuladorjuegosprro.ui.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import com.ombustudios.emuladorjuegosprro.R
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ombustudios.emuladorjuegosprro.data.AdMobManager
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView
import com.ombustudios.emuladorjuegosprro.ui.theme.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecoveryViewModel @Inject constructor(
    private val adMobManager: AdMobManager
) : ViewModel() {
    
    private val _isSubmitted = MutableStateFlow(false)
    val isSubmitted: StateFlow<Boolean> = _isSubmitted
    
    private val _showSuccessDialog = MutableStateFlow(false)
    val showSuccessDialog: StateFlow<Boolean> = _showSuccessDialog

    init {
        adMobManager.loadRewardedAd()
    }

    fun submitRecoveryRequest(activity: Activity, email: String, accountId: String, linkType: String, reason: String) {
        adMobManager.showRewardedAd(activity) {
            viewModelScope.launch {
                // Simulate submission
                _isSubmitted.value = true
                _showSuccessDialog.value = true
            }
        }
    }
    
    fun dismissSuccessDialog() {
        _showSuccessDialog.value = false
    }
    
    fun resetForm() {
        _isSubmitted.value = false
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecoveryScreen(
    viewModel: RecoveryViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val isSubmitted by viewModel.isSubmitted.collectAsState()
    val showSuccessDialog by viewModel.showSuccessDialog.collectAsState()
    
    var email by remember { mutableStateOf("") }
    var accountId by remember { mutableStateOf("") }
    var linkType by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    
    // Success Dialog
    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.dismissSuccessDialog() },
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF00FF88),
                    modifier = Modifier.size(64.dp)
                )
            },
            title = {
                Text(
                    text = stringResource(R.string.recovery_success_title),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.recovery_success_message),
                    textAlign = TextAlign.Center
                )
            },
            confirmButton = {
                TextButton(onClick = { 
                    viewModel.dismissSuccessDialog()
                    onNavigateBack()
                }) {
                    Text(stringResource(R.string.btn_ok))
                }
            },
            containerColor = FFCardBackground,
            titleContentColor = Color(0xFF00FF88),
            textContentColor = Color.White
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        stringResource(R.string.recovery_title),
                        color = FFGold,
                        fontWeight = FontWeight.Bold
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                            tint = FFGold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = FFDarkGrey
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
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                
                // Info Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = FFCardBackground),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = FFOrange,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.recovery_info_title),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = FFGold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.recovery_info_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                if (!isSubmitted) {
                    // Form Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = FFCardBackground),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.recovery_form_title),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = FFGold
                            )
                            
                            Spacer(modifier = Modifier.height(20.dp))
                            
                            // Email Field
                            OutlinedTextField(
                                value = email,
                                onValueChange = { email = it },
                                label = { Text(stringResource(R.string.recovery_email_label)) },
                                placeholder = { Text(stringResource(R.string.recovery_email_placeholder)) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Email,
                                        contentDescription = null,
                                        tint = FFOrange
                                    )
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedBorderColor = FFOrange,
                                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                                    focusedLabelColor = FFOrange,
                                    unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                                    cursorColor = FFOrange
                                )
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Account ID Field
                            OutlinedTextField(
                                value = accountId,
                                onValueChange = { accountId = it },
                                label = { Text(stringResource(R.string.recovery_account_label)) },
                                placeholder = { Text(stringResource(R.string.recovery_account_placeholder)) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = FFOrange
                                    )
                                },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedBorderColor = FFOrange,
                                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                                    focusedLabelColor = FFOrange,
                                    unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                                    cursorColor = FFOrange
                                )
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))

                            // Link Type Field
                            OutlinedTextField(
                                value = linkType,
                                onValueChange = { linkType = it },
                                label = { Text(stringResource(R.string.recovery_link_label)) },
                                placeholder = { Text(stringResource(R.string.recovery_link_placeholder)) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = FFOrange
                                    )
                                },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedBorderColor = FFOrange,
                                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                                    focusedLabelColor = FFOrange,
                                    unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                                    cursorColor = FFOrange
                                )
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Reason Field
                            OutlinedTextField(
                                value = reason,
                                onValueChange = { reason = it },
                                label = { Text(stringResource(R.string.recovery_reason_label)) },
                                placeholder = { Text(stringResource(R.string.recovery_reason_placeholder)) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Email,
                                        contentDescription = null,
                                        tint = FFOrange
                                    )
                                },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedBorderColor = FFOrange,
                                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                                    focusedLabelColor = FFOrange,
                                    unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                                    cursorColor = FFOrange
                                )
                            )

                            Spacer(modifier = Modifier.height(24.dp))
                            
                            // Submit Button
                            Button(
                                onClick = {
                                    if (context is Activity) {
                                        viewModel.submitRecoveryRequest(context, email, accountId, linkType, reason)
                                    }
                                },
                                enabled = email.isNotBlank() && accountId.isNotBlank() && linkType.isNotBlank() && reason.isNotBlank(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = FFOrange,
                                    disabledContainerColor = Color.Gray
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.recovery_submit_button),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Text(
                                text = stringResource(R.string.recovery_ad_note),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.6f),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Instructions Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = FFCardBackground.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.recovery_instructions_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = FFGold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.recovery_instruction_1),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.recovery_instruction_2),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.recovery_instruction_3),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }
            
            // Banner Ad
            BannerAdView()
        }
    }
}
