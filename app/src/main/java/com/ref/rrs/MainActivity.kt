package com.ref.rrs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ref.rrs.notification.NotificationsScreen
import com.ref.rrs.notification.sampleNotifications
import com.ref.rrs.profile.ProfileScreen
import com.ref.rrs.profile.data.ProfileState
import com.ref.rrs.ui.theme.RRSTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContent {
            RRSTheme {

                ProfileScreen(
                    profileState = ProfileState(
                        firstName = "John",
                        lastName = "Doe",
                        username = "johndoe",
                        email = "john.doe@example.com",
                        phoneNumber = "+1234567890",
                        password = "********"
                    ),
                    onSave = {},
                    onLogout = {},
                    bottomNavigation = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Bottom Navigation")
                        }
                    }
                )

            }
        }
    }
}