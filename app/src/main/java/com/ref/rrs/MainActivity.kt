package com.ref.rrs

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ref.rrs.feature.dashboard.presentation.DashboardNavHost
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.create.CreateInitiativeScreen
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.DashboardScreen
import com.ref.rrs.ui.theme.RRSTheme
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("CoroutineCreationDuringComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RRSTheme {
                DashboardNavHost()
            }
        }
    }
}