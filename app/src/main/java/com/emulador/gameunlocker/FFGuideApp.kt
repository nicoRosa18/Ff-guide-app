package com.emulador.gameunlocker

import android.app.Application
import android.content.Context
import com.emulador.gameunlocker.data.AdMobManager
import com.emulador.gameunlocker.data.AppOpenAdManager
import com.emulador.gameunlocker.data.LanguageManager
import android.util.Log
import com.google.android.gms.ads.MobileAds
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class FFGuideApp : Application() {
    
    @Inject
    lateinit var adMobManager: AdMobManager

    @Inject
    lateinit var appOpenAdManager: AppOpenAdManager

    @Inject
    lateinit var languageManager: LanguageManager

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
    }
    
    override fun onCreate() {
        super.onCreate()
        Log.d("FFGuideApp", "=== onCreate STARTED === packageName: $packageName")
        MobileAds.initialize(this) { status ->
            Log.d("AdMobDebug", "MobileAds.initialize callback fired: $status")
            Log.d("FFGuideApp", "=== MobileAds.initialize callback FIRED ===")
            appOpenAdManager.loadAd(this)
        }
        Log.d("FFGuideApp", "=== Calling adMobManager.initialize() ===")
        adMobManager.initialize()
        Log.d("FFGuideApp", "=== onCreate COMPLETED ===")
        // Language will be applied through MainActivity
    }
}
