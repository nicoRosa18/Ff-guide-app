package com.emulador.gameunlocker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import android.util.Log
import com.emulador.gameunlocker.data.AdConfig
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError

/**
 * Reusable Banner Ad Component
 * 
 * Google AdMob Policy Compliance:
 * - Clearly labeled as "Advertisement"
 * - Placed at bottom of screen (not inline with content)
 * - Proper spacing to avoid accidental clicks
 * - Visually distinct from app content
 */
@Composable
fun BannerAdView(
    modifier: Modifier = Modifier
) {
    if (AdConfig.SCREENSHOT_MODE) return
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF1A1A2E)) // Dark background to separate from content
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Ad Label (Google Policy Requirement)
        Text(
            text = "Advertisement",
            style = MaterialTheme.typography.labelSmall,
            fontSize = 10.sp,
            color = Color.White.copy(alpha = 0.5f),
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 2.dp)
        )
        
        // Banner Ad
        AndroidView(
            factory = { context ->
                AdView(context).apply {
                    setAdSize(AdSize.BANNER)
                    adUnitId = AdConfig.BANNER_AD_UNIT_ID
                    adListener = object : AdListener() {
                        override fun onAdLoaded() {
                            Log.d("AdMobDebug", "Banner LOADED successfully")
                        }
                        override fun onAdFailedToLoad(error: LoadAdError) {
                            Log.e("AdMobDebug", "Banner FAILED — code:${error.code} msg:${error.message} domain:${error.domain}")
                        }
                        override fun onAdOpened() {
                            Log.d("AdMobDebug", "Banner OPENED")
                        }
                    }
                    Log.d("AdMobDebug", "Banner requesting ad — unit: ${AdConfig.BANNER_AD_UNIT_ID}")
                    loadAd(AdRequest.Builder().build())
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        )
    }
}
