package com.ref.rrs

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import com.ref.rrs.feature.authentication.presentation.login_screen.LoginScreen
import com.ref.rrs.ui.theme.RRSTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RRSTheme {

                LoginScreen(
                    onLoginSuccess = {
                        Log.d("TAG", "onLoginSuccess")
                    },
                    onForgotPassword = {
                        Log.d("TAG", "onForgotPassword")
                    }
                )
            }
        }
    }
}