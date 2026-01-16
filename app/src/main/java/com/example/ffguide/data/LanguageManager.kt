package com.example.ffguide.data

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Build
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LanguageManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs = context.getSharedPreferences("language_prefs", Context.MODE_PRIVATE)
    
    companion object {
        private const val TAG = "LanguageManager"
        private const val KEY_LANGUAGE = "selected_language"
        private const val KEY_LANGUAGE_SELECTED = "language_selected"
        const val LANG_ENGLISH = "en"
        const val LANG_SPANISH = "es"
        const val LANG_PORTUGUESE = "pt"
        const val LANG_HINDI = "hi"
    }
    
    fun getSavedLanguage(): String {
        val lang = prefs.getString(KEY_LANGUAGE, LANG_ENGLISH) ?: LANG_ENGLISH
        Log.d(TAG, "getSavedLanguage: $lang")
        return lang
    }
    
    fun isLanguageSelected(): Boolean {
        return prefs.getBoolean(KEY_LANGUAGE_SELECTED, false)
    }
    
    fun setLanguage(languageCode: String, activity: Activity) {
        Log.d(TAG, "setLanguage called with: $languageCode")
        // Save selection
        prefs.edit()
            .putString(KEY_LANGUAGE, languageCode)
            .apply()
        
        // Use AppCompatDelegate for modern locale handling
        val appLocale = androidx.core.os.LocaleListCompat.forLanguageTags(languageCode)
        androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(appLocale)
        Log.d(TAG, "AppCompatDelegate locales set to: $appLocale")
        
        // Also apply legacy configuration for immediate effect
        // applyLocale(languageCode, activity)
        
        // Restart activity to apply changes
        activity.recreate()
    }
    
    fun confirmLanguageSelection() {
        prefs.edit().putBoolean(KEY_LANGUAGE_SELECTED, true).apply()
    }
    
    private fun applyLocale(languageCode: String, activity: Activity) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        
        val config = Configuration(activity.resources.configuration)
        config.setLocale(locale)
        
        activity.resources.updateConfiguration(config, activity.resources.displayMetrics)
        
        Log.d(TAG, "Locale applied: $languageCode, restarting activity...")
        // No explicit activity recreation here; navigation will handle it
        
    }
}
