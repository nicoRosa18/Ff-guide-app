package com.emulador.gameunlocker.navigation

import androidx.lifecycle.ViewModel
import com.emulador.gameunlocker.data.LanguageManager
import com.emulador.gameunlocker.data.AdMobManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AppNavigationViewModel @Inject constructor(
    val languageManager: LanguageManager,
    val adMobManager: AdMobManager
) : ViewModel()
