package com.example.ffguide.data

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
object AdConfig {
    
    // ==================== TEST IDs (REPLACE BEFORE PUBLISHING) ====================
    
    /**
     * Banner Ads - Displayed at bottom of content screens
     * Size: 320x50
     */
    const val BANNER_AD_UNIT_ID = "ca-app-pub-3940256099942544/6300978111" // TEST ID
    
    /**
     * Interstitial Ads - Full-screen ads shown between content
     * Shown after: game completion, major navigation
     */
    const val INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-3940256099942544/1033173712" // TEST ID
    
    /**
     * Rewarded Ads - User watches for rewards
     * Used for: extra plays, bonus points, free loot crates
     */
    const val REWARDED_AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917" // TEST ID
    
    /**
     * App Open Ads - Shown when app is opened/resumed
     */
    const val APP_OPEN_AD_UNIT_ID = "ca-app-pub-3940256099942544/3419835294" // TEST ID
    
    // ==================== PRODUCTION IDs (UNCOMMENT WHEN READY) ====================
    
    // TODO: Get your real Ad Unit IDs from AdMob console
    // const val BANNER_AD_UNIT_ID = "ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY"
    // const val INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY"
    // const val REWARDED_AD_UNIT_ID = "ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY"
    // const val APP_OPEN_AD_UNIT_ID = "ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY"
    
    // ==================== AD SETTINGS ====================
    
    /**
     * Minimum time between interstitial ads (milliseconds)
     * Google recommends: Don't show interstitials too frequently
     */
    const val INTERSTITIAL_MIN_INTERVAL_MS = 10000L // 10 seconds for testing
    
    /**
     * Enable test ads (shows test ads even with production IDs)
     * Set to false before publishing
     */
    const val USE_TEST_ADS = true
}
