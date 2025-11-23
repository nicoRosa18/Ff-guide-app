package com.example.ffguide

import android.app.Application
import com.example.ffguide.data.AppOpenAdManager
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class FFGuideApp : Application() {
    
    @Inject
    lateinit var appOpenAdManager: AppOpenAdManager

    override fun onCreate() {
        super.onCreate()
    }
}
