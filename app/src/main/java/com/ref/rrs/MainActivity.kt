package com.ref.rrs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
<<<<<<< HEAD
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ref.rrs.ui.theme.RRSTheme

=======
import com.ref.rrs.ui.theme.RRSTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
>>>>>>> 8950330681d35b6522d065f45ea3c6befb050c39
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RRSTheme {
<<<<<<< HEAD

=======
                
>>>>>>> 8950330681d35b6522d065f45ea3c6befb050c39
            }
        }
    }
}