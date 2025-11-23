package com.example.ffguide.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ffguide.navigation.Screen

import androidx.compose.ui.res.stringResource
import com.example.ffguide.R

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = stringResource(R.string.home_title))
        Button(onClick = { navController.navigate(Screen.Sensitivity.route) }) {
            Text(stringResource(R.string.btn_sensitivity))
        }
        Button(onClick = { navController.navigate(Screen.Weapons.route) }) {
            Text(stringResource(R.string.btn_weapons))
        }
        Button(onClick = { navController.navigate(Screen.Skins.route) }) {
            Text(stringResource(R.string.btn_skins))
        }
    }
}
