package com.example.ffguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.ffguide.ui.theme.FFGuideTheme
import com.example.ffguide.navigation.AppNavigation
import com.google.android.gms.ads.MobileAds
import com.example.ffguide.data.LanguageManager
import android.content.Context
import javax.inject.Inject
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize AdMob
        MobileAds.initialize(this) {}

        // Clear language selection flag for testing/debugging
        val prefs = getSharedPreferences("language_prefs", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("language_selected", false).apply()
            FFGuideTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
