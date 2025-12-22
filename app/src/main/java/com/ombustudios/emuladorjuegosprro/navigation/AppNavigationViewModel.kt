package com.ombustudios.emuladorjuegosprro.navigation

import androidx.lifecycle.ViewModel
import com.ombustudios.emuladorjuegosprro.data.LanguageManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AppNavigationViewModel @Inject constructor(
    val languageManager: LanguageManager
) : ViewModel()
