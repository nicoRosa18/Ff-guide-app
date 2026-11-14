package com.emulador.gameunlocker.data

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
    const val BANNER_AD_UNIT_ID = "ca-app-pub-6089181316732437/3862323266"

    /**
     * Interstitial Ads - Full-screen ads shown between content
     * Shown after: game completion, major navigation
     */
    const val INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-6089181316732437/2493401276"

    /**
     * Rewarded Ads - User watches for rewards
     * Used for: extra plays, bonus points, free loot crates
     */
    const val REWARDED_AD_UNIT_ID = "ca-app-pub-6089181316732437/4848101870"

    /**
     * App Open Ads - Shown when app is opened/resumed
     */
    const val APP_OPEN_AD_UNIT_ID = "ca-app-pub-6089181316732437/2478253127"
    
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
    const val INTERSTITIAL_MIN_INTERVAL_MS = 180_000L // 3 minutes between interstitials
    
    /**
     * Enable test ads (shows test ads even with production IDs)
     * Set to false before publishing
     */
    const val USE_TEST_ADS = true

    /** Hides every ad. Only for taking Play Store screenshots; must stay false in releases. */
    const val SCREENSHOT_MODE = false

    /** Minimum time between App Open ads. */
    const val APP_OPEN_MIN_INTERVAL_MS = 4 * 60 * 60 * 1000L // 4 hours

    /** No full-screen ad right after another one (e.g. user returns from an ad click). */
    const val FULLSCREEN_COOLDOWN_MS = 60_000L
}

/** Shared state so interstitial, rewarded and app-open ads never stack on top of each other. */
object FullScreenAdTracker {
    @Volatile var isShowing = false
    @Volatile var lastDismissedAt = 0L

    fun inCooldown(now: Long = System.currentTimeMillis()): Boolean =
        isShowing || now - lastDismissedAt < AdConfig.FULLSCREEN_COOLDOWN_MS

    fun onShown() { isShowing = true }
    fun onDismissed() {
        isShowing = false
        lastDismissedAt = System.currentTimeMillis()
    }
}
