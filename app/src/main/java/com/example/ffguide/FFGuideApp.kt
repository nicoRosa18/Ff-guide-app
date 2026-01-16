package com.example.ffguide

import android.app.Application
import android.content.Context
import com.example.ffguide.data.AppOpenAdManager
import com.example.ffguide.data.LanguageManager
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
        // Language will be applied through MainActivity
    }
}
