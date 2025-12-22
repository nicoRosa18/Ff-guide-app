package com.ombustudios.emuladorjuegosprro.ui.screens
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ombustudios.emuladorjuegosprro.data.ContentType
import com.ombustudios.emuladorjuegosprro.data.Rarity
import com.ombustudios.emuladorjuegosprro.data.UnlockManager
import com.ombustudios.emuladorjuegosprro.data.UnlockableItem
import com.ombustudios.emuladorjuegosprro.ui.components.BannerAdView
import com.ombustudios.emuladorjuegosprro.ui.theme.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

import javax.inject.Inject
import com.ombustudios.emuladorjuegosprro.data.AdMobManager
import android.app.Activity
import androidx.compose.ui.platform.LocalContext

@HiltViewModel
class UnlockViewModel @Inject constructor(
    private val unlockManager: UnlockManager,
    private val adMobManager: AdMobManager
) : ViewModel() {
    val unlockProgress: StateFlow<Map<String, Int>> = unlockManager.unlockProgress

    // Mock Data for Layout
    val items = listOf(
        // Gun Skins
        UnlockableItem("skin_cobra", com.ombustudios.emuladorjuegosprro.R.string.skin_cobra_name, com.ombustudios.emuladorjuegosprro.R.string.skin_cobra_desc, ContentType.GUN_SKIN, Rarity.LEGENDARY, 30, com.ombustudios.emuladorjuegosprro.R.drawable.skin_cobra),
        UnlockableItem("skin_draco", com.ombustudios.emuladorjuegosprro.R.string.skin_draco_name, com.ombustudios.emuladorjuegosprro.R.string.skin_draco_desc, ContentType.GUN_SKIN, Rarity.MYTHIC, 30),
        UnlockableItem("skin_megalodon", com.ombustudios.emuladorjuegosprro.R.string.skin_megalodon_name, com.ombustudios.emuladorjuegosprro.R.string.skin_megalodon_desc, ContentType.GUN_SKIN, Rarity.LEGENDARY, 30),
        UnlockableItem("skin_mp40_poker", com.ombustudios.emuladorjuegosprro.R.string.skin_mp40_poker_name, com.ombustudios.emuladorjuegosprro.R.string.skin_mp40_poker_desc, ContentType.GUN_SKIN, Rarity.EPIC, 30),
        UnlockableItem("skin_blue_draco", com.ombustudios.emuladorjuegosprro.R.string.skin_blue_draco_name, com.ombustudios.emuladorjuegosprro.R.string.skin_blue_draco_desc, ContentType.GUN_SKIN, Rarity.LEGENDARY, 45, com.ombustudios.emuladorjuegosprro.R.drawable.bluedracoak),
        UnlockableItem("skin_aug_quantic", com.ombustudios.emuladorjuegosprro.R.string.skin_aug_quantic_name, com.ombustudios.emuladorjuegosprro.R.string.skin_aug_quantic_desc, ContentType.GUN_SKIN, Rarity.MYTHIC, 45, com.ombustudios.emuladorjuegosprro.R.drawable.aug_quantic_unknown),
        UnlockableItem("skin_ump_booyah", com.ombustudios.emuladorjuegosprro.R.string.skin_ump_booyah_name, com.ombustudios.emuladorjuegosprro.R.string.skin_ump_booyah_desc, ContentType.GUN_SKIN, Rarity.EPIC, 45, com.ombustudios.emuladorjuegosprro.R.drawable.ump_booyah_day),
        UnlockableItem("skin_kord_killspark", com.ombustudios.emuladorjuegosprro.R.string.skin_kord_killspark_name, com.ombustudios.emuladorjuegosprro.R.string.skin_kord_killspark_desc, ContentType.GUN_SKIN, Rarity.LEGENDARY, 45, com.ombustudios.emuladorjuegosprro.R.drawable.kord_killspark_shinobi),
        
        // Bundles (Legacy)
        UnlockableItem("bundle_sakura", com.ombustudios.emuladorjuegosprro.R.string.bundle_sakura_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_sakura_desc, ContentType.BUNDLE, Rarity.EPIC, 45, com.ombustudios.emuladorjuegosprro.R.drawable.bundle_sakura),
        UnlockableItem("bundle_hiphop", com.ombustudios.emuladorjuegosprro.R.string.bundle_hiphop_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_hiphop_desc, ContentType.BUNDLE, Rarity.MYTHIC, 45, com.ombustudios.emuladorjuegosprro.R.drawable.hiphopbundle),
        
        // Bundles (Wiki Expanded)
        UnlockableItem("bundle_criminal_red", com.ombustudios.emuladorjuegosprro.R.string.bundle_criminal_red_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_criminal_red_desc, ContentType.BUNDLE, Rarity.LEGENDARY, 45, com.ombustudios.emuladorjuegosprro.R.drawable.redcriminalbundle),
        UnlockableItem("bundle_criminal_green", com.ombustudios.emuladorjuegosprro.R.string.bundle_criminal_green_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_criminal_green_desc, ContentType.BUNDLE, Rarity.MYTHIC, 50, com.ombustudios.emuladorjuegosprro.R.drawable.bundle_criminal_green),
        UnlockableItem("item_angelic_pants", com.ombustudios.emuladorjuegosprro.R.string.item_angelic_pants_name, com.ombustudios.emuladorjuegosprro.R.string.item_angelic_pants_desc, ContentType.BUNDLE, Rarity.LEGENDARY, 45, com.ombustudios.emuladorjuegosprro.R.drawable.item_angelic_pants),
        UnlockableItem("bundle_saitama_pajamas", com.ombustudios.emuladorjuegosprro.R.string.bundle_saitama_pajamas_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_saitama_pajamas_desc, ContentType.BUNDLE, Rarity.EPIC, 45, com.ombustudios.emuladorjuegosprro.R.drawable.saitamapajama),
        UnlockableItem("bundle_airspeed_ace", com.ombustudios.emuladorjuegosprro.R.string.bundle_airspeed_ace_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_airspeed_ace_desc, ContentType.BUNDLE, Rarity.RARE, 45, com.ombustudios.emuladorjuegosprro.R.drawable.airspeedacebundle),
        UnlockableItem("bundle_shadow_earthshaker", com.ombustudios.emuladorjuegosprro.R.string.bundle_shadow_earthshaker_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_shadow_earthshaker_desc, ContentType.BUNDLE, Rarity.RARE, 45, com.ombustudios.emuladorjuegosprro.R.drawable.shadowearth),
        UnlockableItem("bundle_hiphop_angel", com.ombustudios.emuladorjuegosprro.R.string.bundle_hiphop_angel_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_hiphop_angel_desc, ContentType.BUNDLE, Rarity.EPIC, 45),
        UnlockableItem("bundle_amber_megacypher", com.ombustudios.emuladorjuegosprro.R.string.bundle_amber_megacypher_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_amber_megacypher_desc, ContentType.BUNDLE, Rarity.LEGENDARY, 45),
        UnlockableItem("bundle_amplified_bassrock", com.ombustudios.emuladorjuegosprro.R.string.bundle_amplified_bassrock_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_amplified_bassrock_desc, ContentType.BUNDLE, Rarity.EPIC, 45),
        UnlockableItem("bundle_blue_dino", com.ombustudios.emuladorjuegosprro.R.string.bundle_blue_dino_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_blue_dino_desc, ContentType.BUNDLE, Rarity.RARE, 45),
        UnlockableItem("bundle_arctic_blue", com.ombustudios.emuladorjuegosprro.R.string.bundle_arctic_blue_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_arctic_blue_desc, ContentType.BUNDLE, Rarity.RARE, 45),
        UnlockableItem("bundle_breakdancer", com.ombustudios.emuladorjuegosprro.R.string.bundle_breakdancer_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_breakdancer_desc, ContentType.BUNDLE, Rarity.EPIC, 45),
        UnlockableItem("bundle_street_boy", com.ombustudios.emuladorjuegosprro.R.string.bundle_street_boy_name, com.ombustudios.emuladorjuegosprro.R.string.bundle_street_boy_desc, ContentType.BUNDLE, Rarity.RARE, 45),
        
        // Emotes
        UnlockableItem("emote_lol", com.ombustudios.emuladorjuegosprro.R.string.emote_lol_name, com.ombustudios.emuladorjuegosprro.R.string.emote_lol_desc, ContentType.EMOTE, Rarity.RARE, 25),
        UnlockableItem("emote_flowers", com.ombustudios.emuladorjuegosprro.R.string.emote_flowers_name, com.ombustudios.emuladorjuegosprro.R.string.emote_flowers_desc, ContentType.EMOTE, Rarity.EPIC, 25),
        UnlockableItem("emote_cobra", com.ombustudios.emuladorjuegosprro.R.string.emote_cobra_name, com.ombustudios.emuladorjuegosprro.R.string.emote_cobra_desc, ContentType.EMOTE, Rarity.LEGENDARY, 25),
        UnlockableItem("emote_threaten", com.ombustudios.emuladorjuegosprro.R.string.emote_threaten_name, com.ombustudios.emuladorjuegosprro.R.string.emote_threaten_desc, ContentType.EMOTE, Rarity.RARE, 25)
    )

    fun requestUnlock(activity: Activity, itemId: String) {
        val item = items.find { it.id == itemId } ?: return
        
        // Try to use Skip Credit first
        if (unlockManager.consumeAdSkip()) {
            viewModelScope.launch {
                unlockManager.incrementProgress(itemId, item.requiredAds)
            }
            return
        }

        // Show Rewarded Ad
        adMobManager.showRewardedAd(activity) {
            viewModelScope.launch {
                unlockManager.incrementProgress(itemId, item.requiredAds)
            }
        }
    }
    
    fun getProgress(itemId: String): Int {
        return unlockManager.getProgress(itemId)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SkinsScreen(
    viewModel: UnlockViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(ContentType.GUN_SKIN) }
    val progressMap by viewModel.unlockProgress.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.label_vault)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = stringResource(com.ombustudios.emuladorjuegosprro.R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = FFDarkGrey,
                    titleContentColor = FFGold,
                    navigationIconContentColor = FFGold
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
            // Tabs
            ScrollableTabRow(
                selectedTabIndex = ContentType.values().indexOf(selectedTab),
                containerColor = Color.Transparent,
                contentColor = FFGold,
                edgePadding = 0.dp,
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[ContentType.values().indexOf(selectedTab)]),
                        color = FFGold
                    )
                }
            ) {
                ContentType.values().forEach { type ->
                    Tab(
                        selected = selectedTab == type,
                        onClick = { selectedTab = type },
                        text = { 
                            Text(
                                text = stringResource(type.titleRes).uppercase(),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = if(selectedTab == type) FontWeight.Bold else FontWeight.Normal
                            ) 
                        }
                    )
                }
            }

            // Content Grid
            val context = LocalContext.current
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                val filteredItems = viewModel.items.filter { it.type == selectedTab }
                items(filteredItems) { item ->
                    val currentProgress = progressMap[item.id] ?: 0
                    UnlockItemCard(
                        item = item,
                        currentProgress = currentProgress,
                        onWatchAd = { 
                            if (context is Activity) {
                                viewModel.requestUnlock(context, item.id)
                            }
                        }
                    )
                }
            }

            // Ad Banner
            BannerAdView()
        }
    }
}

@Composable
fun UnlockItemCard(
    item: UnlockableItem,
    currentProgress: Int,
    onWatchAd: () -> Unit
) {
    val isUnlocked = currentProgress >= item.requiredAds
    val progressPercent = currentProgress.toFloat() / item.requiredAds.toFloat()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.75f),
        colors = CardDefaults.cardColors(containerColor = FFCardBackground),
        border = BorderStroke(1.dp, if (isUnlocked) FFGold else item.rarity.color.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Rarity Label
            Text(
                text = stringResource(item.rarity.labelRes).uppercase(),
                color = item.rarity.color,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            // Item Image
            if (item.imageRes != null) {
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(id = item.imageRes),
                    contentDescription = stringResource(item.nameRes),
                    modifier = Modifier
                        .size(80.dp)
                        .padding(4.dp),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color.Black.copy(alpha = 0.3f), shape = MaterialTheme.shapes.medium),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(item.nameRes).take(1), style = MaterialTheme.typography.displayMedium, color = Color.White)
                }
            }

            // Name
            Text(
                text = stringResource(item.nameRes),
                style = MaterialTheme.typography.titleSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )

            if (isUnlocked) {
                Button(
                    onClick = { /* TODO: Equip/View Detail */ },
                    colors = ButtonDefaults.buttonColors(containerColor = FFGold),
                    modifier = Modifier.fillMaxWidth().height(36.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.btn_equip), color = Color.Black, style = MaterialTheme.typography.labelLarge)
                }
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$currentProgress / ${item.requiredAds}",
                        color = Color.Gray,
                        style = MaterialTheme.typography.labelSmall
                    )
                    LinearProgressIndicator(
                        progress = progressPercent,
                        trackColor = Color.DarkGray,
                        color = FFOrange,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).height(4.dp)
                    )
                    Button(
                        onClick = onWatchAd,
                        colors = ButtonDefaults.buttonColors(containerColor = FFDarkGrey),
                        border = BorderStroke(1.dp, FFOrange),
                        modifier = Modifier.fillMaxWidth().height(36.dp),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(stringResource(com.ombustudios.emuladorjuegosprro.R.string.btn_unlock_plus), color = FFOrange, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}
