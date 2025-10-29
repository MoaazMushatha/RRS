package com.ref.rrs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.ref.rrs.feature.RRSNavHost
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.notifications.notification.NotificationsScreen
import com.ref.rrs.ui.theme.RRSTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RRSTheme {
                setStatusBarColor(Color(0xFFF6F2EC))
                setNavigationBarColor(Color(0xFFF6F2EC))

                RRSNavHost(
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
        }
    }
}