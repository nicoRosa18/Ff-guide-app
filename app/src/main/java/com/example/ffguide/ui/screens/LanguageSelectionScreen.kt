package com.example.ffguide.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.example.ffguide.R
import com.example.ffguide.data.LanguageManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext

@HiltViewModel
class LanguageSelectionViewModel @Inject constructor(
    private val languageManager: LanguageManager
) : ViewModel() {
    fun setLanguage(languageCode: String, activity: android.app.Activity) {
        languageManager.setLanguage(languageCode, activity)
    }
}

@Composable
fun LanguageSelectionScreen(
    onLanguageSelected: () -> Unit,
    viewModel: LanguageSelectionViewModel = hiltViewModel()
) {
    // State to hold selected language code
    val selectedLanguage = remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val activity = context as? android.app.Activity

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

        // Language options – set selectedLanguage state
        LanguageButton(
            text = "🇺🇸 " + stringResource(R.string.language_english),
            languageCode = LanguageManager.LANG_ENGLISH,
            viewModel = viewModel,
            onLanguageSelected = { selectedLanguage.value = LanguageManager.LANG_ENGLISH }
        )
        Spacer(modifier = Modifier.height(16.dp))
        LanguageButton(
            text = "🇪🇸 " + stringResource(R.string.language_spanish),
            languageCode = LanguageManager.LANG_SPANISH,
            viewModel = viewModel,
            onLanguageSelected = { selectedLanguage.value = LanguageManager.LANG_SPANISH }
        )
        Spacer(modifier = Modifier.height(16.dp))
        LanguageButton(
            text = "🇧🇷 " + stringResource(R.string.language_portuguese),
            languageCode = LanguageManager.LANG_PORTUGUESE,
            viewModel = viewModel,
            onLanguageSelected = { selectedLanguage.value = LanguageManager.LANG_PORTUGUESE }
        )
        Spacer(modifier = Modifier.height(16.dp))
        LanguageButton(
            text = "🇮🇳 " + stringResource(R.string.language_hindi),
            languageCode = LanguageManager.LANG_HINDI,
            viewModel = viewModel,
            onLanguageSelected = { selectedLanguage.value = LanguageManager.LANG_HINDI }
        )
        Spacer(modifier = Modifier.height(24.dp))
        // Continue button – apply language and navigate home
        Button(
            onClick = {
                val lang = selectedLanguage.value
                if (lang != null && activity != null) {
                    viewModel.setLanguage(lang, activity)
                    onLanguageSelected()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50) // green
            )
        ) {
            Text(
                text = stringResource(R.string.continue_label),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

@Composable
fun LanguageButton(
    text: String,
    languageCode: String,
    viewModel: LanguageSelectionViewModel,
    onLanguageSelected: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    
    Button(
        onClick = {
            val activity = context as? android.app.Activity
            if (activity != null) {
                // Trigger the provided lambda to handle language selection
                onLanguageSelected()
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF1A1A2E)
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}
