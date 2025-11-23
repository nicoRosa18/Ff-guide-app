package com.example.ffguide.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

data class SensitivityConfig(
    val name: String,
    val general: Int,
    val redDot: Int,
    val scope2x: Int,
    val scope4x: Int,
    val sniper: Int,
    val freeLook: Int
)

val sampleConfigs = listOf(
    SensitivityConfig("Pro Player 1", 100, 95, 90, 85, 70, 60),
    SensitivityConfig("Headshot King", 98, 90, 88, 80, 65, 50),
    SensitivityConfig("Balanced", 80, 75, 70, 65, 50, 50)
)

import androidx.compose.ui.res.stringResource
import com.example.ffguide.R

@Composable
fun SensitivityScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = stringResource(R.string.sensitivity_title),
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(sampleConfigs) { config ->
                SensitivityCard(config)
            }
        }

        // AdMob Banner Placeholder
        AndroidView(
            modifier = Modifier.fillMaxWidth(),
            factory = { context ->
                AdView(context).apply {
                    setAdSize(AdSize.BANNER)
                    adUnitId = "ca-app-pub-3940256099942544/6300978111" // Test Ad Unit ID
                    loadAd(AdRequest.Builder().build())
                }
            }
        )
    }
}

@Composable
fun SensitivityCard(config: SensitivityConfig) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = config.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            SensitivityRow(stringResource(R.string.general), config.general)
            SensitivityRow(stringResource(R.string.red_dot), config.redDot)
            SensitivityRow(stringResource(R.string.scope_2x), config.scope2x)
            SensitivityRow(stringResource(R.string.scope_4x), config.scope4x)
            SensitivityRow(stringResource(R.string.sniper_scope), config.sniper)
            SensitivityRow(stringResource(R.string.free_look), config.freeLook)
        }
    }
}

@Composable
fun SensitivityRow(label: String, value: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
    }
}
