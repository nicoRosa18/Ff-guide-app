package com.ombustudios.emuladorjuegosprro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import com.ombustudios.emuladorjuegosprro.R
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.ombustudios.emuladorjuegosprro.data.LanguageManager
import com.ombustudios.emuladorjuegosprro.ui.theme.FFGold
import com.ombustudios.emuladorjuegosprro.ui.theme.FFSilver
import androidx.compose.ui.platform.LocalContext
import com.ombustudios.emuladorjuegosprro.ui.components.BackgroundBox
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LanguageSelectionViewModel @Inject constructor(
    private val languageManager: LanguageManager
) : ViewModel() {
    fun setLanguage(languageCode: String, activity: android.app.Activity) {
        languageManager.setLanguage(languageCode, activity)
    }

    fun confirmSelection() {
        languageManager.confirmLanguageSelection()
    }
}

@Composable
fun LanguageSelectionScreen(
    onLanguageSelected: () -> Unit,
    viewModel: LanguageSelectionViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val activity = context as? android.app.Activity



    BackgroundBox {
        // Background Image managed by component

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
        Text(
            text = stringResource(R.string.select_language),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(48.dp))

        // Language options - 2 Yellow, 2 Gray
        
        // English - Yellow
        LanguageButton(
            text = "🇺🇸 " + stringResource(R.string.language_english),
            backgroundColor = FFGold,
            textColor = Color.Black,
            onClick = {
                activity?.let {
                    viewModel.setLanguage(LanguageManager.LANG_ENGLISH, it)
                    viewModel.confirmSelection()
                    onLanguageSelected()
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Spanish - Yellow
        LanguageButton(
            text = "🇪🇸 " + stringResource(R.string.language_spanish),
            backgroundColor = FFSilver,
            textColor = Color.Black,
            onClick = {
                activity?.let {
                    viewModel.setLanguage(LanguageManager.LANG_SPANISH, it)
                    viewModel.confirmSelection()
                    onLanguageSelected()
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Portuguese - Gray
        LanguageButton(
            text = "🇧🇷 " + stringResource(R.string.language_portuguese),
            backgroundColor = FFGold,
            textColor = Color.Black,
            onClick = {
                activity?.let {
                    viewModel.setLanguage(LanguageManager.LANG_PORTUGUESE, it)
                    viewModel.confirmSelection()
                    onLanguageSelected()
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Hindi - Gray
        LanguageButton(
            text = "🇮🇳 " + stringResource(R.string.language_hindi),
            backgroundColor = FFSilver,
            textColor = Color.Black,
            onClick = {
                activity?.let {
                    viewModel.setLanguage(LanguageManager.LANG_HINDI, it)
                    viewModel.confirmSelection()
                    onLanguageSelected()
                }
            }
        )
    }
    }
}

@Composable
fun LanguageButton(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        shape = RoundedCornerShape(2.dp), // Sharp corners as requested
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}
