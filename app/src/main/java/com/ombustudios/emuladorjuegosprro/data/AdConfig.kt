package com.ombustudios.emuladorjuegosprro.data

/**
 * Centralized Ad Configuration
 * 
 * IMPORTANT: Before publishing to Play Store:
 * 1. Replace ALL test IDs with your real AdMob Unit IDs
 * 2. Get your IDs from: https://apps.admob.com/
 * 
 * Google AdMob Policy Compliance:
 * - Ads must be clearly distinguishable from content
 * - Banner ads placed at top/bottom of screens (not inline with content)
 * - No accidental clicks (proper spacing)
 * - Rewarded ads clearly labeled
 */
import android.content.Context
import android.content.pm.PackageManager

object AdConfig {
    
    var BANNER_AD_UNIT_ID: String = ""
    var INTERSTITIAL_AD_UNIT_ID: String = ""
    var REWARDED_AD_UNIT_ID: String = ""
    var APP_OPEN_AD_UNIT_ID: String = ""
    
    fun initialize(context: Context) {
        try {
            val ai = context.packageManager.getApplicationInfo(context.packageName, PackageManager.GET_META_DATA)
            val bundle = ai.metaData
            BANNER_AD_UNIT_ID = bundle.getString("com.ombustudios.emuladorjuegosprro.BANNER_AD_UNIT_ID") ?: ""
            INTERSTITIAL_AD_UNIT_ID = bundle.getString("com.ombustudios.emuladorjuegosprro.INTERSTITIAL_AD_UNIT_ID") ?: ""
            REWARDED_AD_UNIT_ID = bundle.getString("com.ombustudios.emuladorjuegosprro.REWARDED_AD_UNIT_ID") ?: ""
            APP_OPEN_AD_UNIT_ID = bundle.getString("com.ombustudios.emuladorjuegosprro.APP_OPEN_AD_UNIT_ID") ?: ""
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    const val INTERSTITIAL_MIN_INTERVAL_MS = 10000L
    const val USE_TEST_ADS = true
}
