package com.emulador.gameunlocker.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import android.widget.Toast

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyCodesScreen(
    onNavigateBack: () -> Unit
) {
    val codes = listOf(
        "FF11DAKX4WHV",
        "FF119MB3PFA5",
        "FF11NJN5YS3E",
        "FF1164XNJZ2V",
        "FFICJGW9NKYT",
        "FFPLOJEUFHSI",
        "WD2ATK3ZEA55",
        "FFIC33NTEUKA",
        "HFNSJ6W74Z48",
        "FFTILM659TYL",
        "FFML9KGFS5LM",
        "FFPLZJUDKPTJ",
        "FFGYBGD8H1H4",
        "XZJZE25WEFJJ",
        "FFCMCPSJ99S3",
        "FF9MJ31CXKRG",
        "FFW2Y7NQFV9S",
        "FFICMCPSBN9CU",
        "FFMCF8XLVNKC",
        "FFMC2SJLKXSB",
        "FFPLUFBVSLOT",
        "MCPW3D28VZD6",
        "ZZZ76NT3PDSH",
        "XZJZE25WEFJJ",
        "V427K98RUCHZ",
        "J3ZKQ57Z2P2P",
        "3IBBMSL7AK8G",
        "B3G7A22TWDR7X",
        "4ST1ZTBE2RP9",
        "6KWMFJVMQQYG",
        "EYH2W3XK8UPG",
        "FF7MUY4ME6SC",
        "U8S47JGJH5MG",
        "VNY3MQWNKEGU",
        "ZZATXB24QES8",
        "FFICDCTSL5FT"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(androidx.compose.ui.res.stringResource(com.emulador.gameunlocker.R.string.daily_codes), color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E)
                )
            )
        },
        containerColor = Color(0xFF1A1A2E)
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2A2140)),
                    modifier = Modifier.fillMaxSize()
                ) {
                    androidx.compose.foundation.layout.Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            androidx.compose.ui.res.stringResource(com.emulador.gameunlocker.R.string.codes_howto_title),
                            color = Color(0xFFFFB800),
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(4.dp))
                        Text(
                            androidx.compose.ui.res.stringResource(com.emulador.gameunlocker.R.string.codes_howto_body),
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }
            }
            item {
                Text(
                    androidx.compose.ui.res.stringResource(com.emulador.gameunlocker.R.string.codes_archive_title),
                    color = Color.White.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            items(codes.distinct()) { code ->
                CodeItem(code = code)
            }
        }
    }
}

@Composable
fun CodeItem(code: String) {
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A3E)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = code,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            
            androidx.compose.material3.TextButton(
                onClick = {
                    clipboardManager.setText(AnnotatedString(code))
                    Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text(
                    text = "COPY",
                    color = Color(0xFF00E5FF),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
