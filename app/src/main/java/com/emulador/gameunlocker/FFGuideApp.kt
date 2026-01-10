package com.emulador.gameunlocker

import android.app.Application
import android.content.Context
import com.emulador.gameunlocker.data.AppOpenAdManager
import com.emulador.gameunlocker.data.LanguageManager
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class FFGuideApp : Application() {
    
    @Inject
    lateinit var appOpenAdManager: AppOpenAdManager
    
    @Inject
    lateinit var languageManager: LanguageManager

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
    }
    
    override fun onCreate() {
        super.onCreate()
        com.emulador.gameunlocker.data.AdConfig.initialize(this)
        appOpenAdManager.loadAd(this)
        // Language will be applied through MainActivity
    }
}
