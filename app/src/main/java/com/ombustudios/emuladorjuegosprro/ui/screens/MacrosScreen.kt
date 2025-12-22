package com.ombustudios.emuladorjuegosprro.ui.screens

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import com.ombustudios.emuladorjuegosprro.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class DailyCode(
    val code: String,
    val reward: String,
    val expiryDate: String
)

@HiltViewModel
class MacrosViewModel @Inject constructor(
    private val adMobManager: AdMobManager
) : ViewModel() {
    
    private val _adsWatched = MutableStateFlow(0)
    val adsWatched: StateFlow<Int> = _adsWatched
    
    private val _isCodeClaimed = MutableStateFlow(false)
    val isCodeClaimed: StateFlow<Boolean> = _isCodeClaimed
    
    private val _showClaimedDialog = MutableStateFlow(false)
    val showClaimedDialog: StateFlow<Boolean> = _showClaimedDialog

    init {
        adMobManager.loadRewardedAd()
        checkDailyReset()
    }

    private fun checkDailyReset() {
        // Reset progress daily (simplified - in production use SharedPreferences with date check)
        val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        // TODO: Implement proper daily reset with SharedPreferences
    }

    fun generateDailyCode(): DailyCode {
        val today = Calendar.getInstance()
        val random = Random(today.get(Calendar.DAY_OF_YEAR).toLong())
        
        // Generate a realistic-looking code
        val prefixes = listOf("FF", "BOOYAH", "FIRE", "ELITE", "MEGA", "ULTRA")
        val prefix = prefixes[random.nextInt(prefixes.size)]
        val numbers = (1000..9999).random()
        val suffix = ('A'..'Z').random()
        
        val code = "$prefix$numbers$suffix"
        
        val rewards = listOf(
            "500 Diamonds",
            "1000 Gold",
            "Legendary Weapon Crate",
            "Elite Pass Voucher",
            "Mystery Box x3"
        )
        
        val expiryDate = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(today.time)
        
        return DailyCode(
            code = code,
            reward = rewards[random.nextInt(rewards.size)],
            expiryDate = "Expires: $expiryDate 23:59"
        )
    }

    fun watchAdForCode(activity: Activity) {
        adMobManager.showRewardedAd(activity) {
            viewModelScope.launch {
                _adsWatched.value += 1
                
                // Check if today is an "unlucky day" (1 in 4 chance based on day of year)
                val today = Calendar.getInstance()
                val dayOfYear = today.get(Calendar.DAY_OF_YEAR)
                val isUnluckyDay = (dayOfYear % 4 == 0) // 25% of days are unlucky
                
                if (isUnluckyDay) {
                    // On unlucky days, code is claimed after just 2 ads
                    if (_adsWatched.value >= 2 && !_isCodeClaimed.value) {
                        _isCodeClaimed.value = true
                        _showClaimedDialog.value = true
                    }
                } else {
                    // On normal days, code is claimed after 12-14 ads
                    if (_adsWatched.value >= 12 && !_isCodeClaimed.value) {
                        val claimThreshold = (12..14).random()
                        if (_adsWatched.value >= claimThreshold) {
                            _isCodeClaimed.value = true
                            _showClaimedDialog.value = true
                        }
                    }
                }
            }
        }
    }
    
    fun dismissClaimedDialog() {
        _showClaimedDialog.value = false
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MacrosScreen(
    viewModel: MacrosViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val adsWatched by viewModel.adsWatched.collectAsState()
    val isCodeClaimed by viewModel.isCodeClaimed.collectAsState()
    val showClaimedDialog by viewModel.showClaimedDialog.collectAsState()
    
    val dailyCode = remember { viewModel.generateDailyCode() }
    
    // Show "Already Claimed" Dialog
    if (showClaimedDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.dismissClaimedDialog() },
            icon = {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = FFOrange,
                    modifier = Modifier.size(48.dp)
                )
            },
            title = {
                Text(
                    text = stringResource(R.string.code_already_claimed_title),
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.code_already_claimed_message),
                    textAlign = TextAlign.Center
                )
            },
            confirmButton = {
                TextButton(onClick = { viewModel.dismissClaimedDialog() }) {
                    Text(stringResource(R.string.btn_ok))
                }
            },
            containerColor = FFCardBackground,
            titleContentColor = FFGold,
            textContentColor = Color.White
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        stringResource(R.string.macros),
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
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header Info
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = FFCardBackground),
                        border = BorderStroke(1.dp, FFGold)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = null,
                                tint = FFGold,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.daily_code_title),
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = FFGold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stringResource(R.string.daily_code_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                // Daily Code Card
                item {
                    DailyCodeCard(
                        dailyCode = dailyCode,
                        adsWatched = adsWatched,
                        isCodeClaimed = isCodeClaimed,
                        onWatchAd = {
                            if (context is Activity) {
                                viewModel.watchAdForCode(context)
                            }
                        }
                    )
                }

                // Instructions
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = FFCardBackground.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.how_to_redeem),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = FFGold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.redeem_step_1),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stringResource(R.string.redeem_step_2),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stringResource(R.string.redeem_step_3),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            // Banner Ad
            BannerAdView()
        }
    }
}

@Composable
fun DailyCodeCard(
    dailyCode: DailyCode,
    adsWatched: Int,
    isCodeClaimed: Boolean,
    onWatchAd: () -> Unit
) {
    val requiredAds = 15
    val progress = adsWatched.toFloat() / requiredAds.toFloat()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isCodeClaimed) FFCardBackground.copy(alpha = 0.5f) else FFCardBackground
        ),
        border = BorderStroke(2.dp, if (isCodeClaimed) Color.Gray else FFOrange),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Reward Info
            Text(
                text = stringResource(R.string.todays_reward),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = dailyCode.reward,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = FFGold,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Code Display
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = if (isCodeClaimed) Color.DarkGray else Color(0xFF2A2A3E),
                border = BorderStroke(1.dp, if (isCodeClaimed) Color.Gray else FFGold)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val displayCode = if (isCodeClaimed) {
                        stringResource(R.string.code_claimed)
                    } else {
                        // Show partially hidden code: first 3 chars + *** + last 3 chars
                        val code = dailyCode.code
                        if (code.length > 6) {
                            "${code.take(3)}***${code.takeLast(3)}"
                        } else {
                            code
                        }
                    }
                    
                    Text(
                        text = displayCode,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Black,
                        color = if (isCodeClaimed) Color.Gray else FFGold,
                        letterSpacing = 4.sp,
                        textAlign = TextAlign.Center
                    )
                    if (!isCodeClaimed) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = dailyCode.expiryDate,
                            style = MaterialTheme.typography.bodySmall,
                            color = FFOrange,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            if (!isCodeClaimed) {
                // Progress
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.unlock_code_progress, adsWatched, requiredAds),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = progress,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = FFOrange,
                        trackColor = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Watch Ad Button
                    Button(
                        onClick = onWatchAd,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = FFOrange),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.watch_ad_unlock_code),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            } else {
                // Already Claimed Message
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.DarkGray.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.code_already_claimed_short),
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
