package com.example.ffguide.navigation

import androidx.lifecycle.ViewModel
import com.example.ffguide.data.LanguageManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AppNavigationViewModel @Inject constructor(
    val languageManager: LanguageManager
) : ViewModel()
