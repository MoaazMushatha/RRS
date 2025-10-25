package com.ref.rrs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.ref.rrs.feature.initiative.presentation.InitiativeNavHost
import com.ref.rrs.ui.theme.RRSTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RRSTheme {
                InitiativeNavHost(
                    modifier = Modifier
                        .fillMaxSize(),
                    onBack = {}
                )
            }
        }
    }
}