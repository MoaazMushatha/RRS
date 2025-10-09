package com.ref.rrs.notification


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.R
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark



@Composable
fun NotificationsScreen(
    modifier: Modifier = Modifier,
    notifications: List<NotificationItem> = emptyList(),
    onNotificationClick: (NotificationItem) -> Unit = {},
    onMarkAllAsRead: () -> Unit = {},
    bottomNavigation: @Composable () -> Unit = {}
) {
    Scaffold(
        bottomBar = bottomNavigation,
        containerColor = Color(0xFFF6F2EC)
    ) { paddingValues ->
        Surface(modifier = modifier.fillMaxSize(), color = Color(0xFFF6F2EC)) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Background decorative element
                Box(
                    modifier = Modifier
                        .size(360.dp)
                        .offset(x = (-80).dp, y = (-140).dp)
                        .shadow(
                            elevation = 16.dp,
                            shape = CircleShape,
                            spotColor = RrsOrangeDark
                        )
                        .clip(CircleShape)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(RrsOrange, Color.Transparent)
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 24.dp)
                        .padding(top = 16.dp, bottom = 16.dp)
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Notifications",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = RrsGray900
                        )


                        IconButton(
                            onClick = onMarkAllAsRead
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_launcher_foreground), // You'll need to add this icon
                                contentDescription = "Mark all as read",
                                tint = RrsOrange,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (notifications.isEmpty()) {
                        // Empty state
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.reach_logo),
                                contentDescription = "No notifications",
                                tint = RrsGray700,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "No notifications yet",
                                fontSize = 18.sp,
                                color = RrsGray700,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "We'll notify you when something new arrives",
                                fontSize = 14.sp,
                                color = RrsGray700,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    } else {
                        // Notifications list
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(notifications, key = { it.id }) { notification ->
                                NotificationCard(
                                    notification = notification,
                                    onClick = { onNotificationClick(notification) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Sample data for preview
val sampleNotifications = listOf(
    NotificationItem(
        id = 1,
        image = R.drawable.ic_launcher_background,
        title = "Order Confirmed",
        description = "Your order #12345 has been confirmed and is being processed",
        time = "2 min ago",
        isRead = false
    ),
    NotificationItem(
        id = 2,
        image = R.drawable.ic_launcher_background,
        title = "Out for Delivery",
        description = "Your order is out for delivery and will arrive today",
        time = "1 hour ago",
        isRead = true
    ),
    NotificationItem(
        id = 3,
        image = R.drawable.ic_launcher_background,
        title = "Special Offer",
        description = "Get 20% off on your next order with code SUMMER20",
        time = "3 hours ago",
        isRead = true
    ),
    NotificationItem(
        id = 4,
        image = R.drawable.ic_launcher_background,
        title = "Security Alert",
        description = "New login detected from a new device",
        time = "1 day ago",
        isRead = false
    ),
    NotificationItem(
        id = 5,
        image = R.drawable.ic_launcher_background,
        title = "Order Delivered",
        description = "Your order has been successfully delivered",
        time = "2 days ago",
        isRead = true
    )
)

@Preview(showSystemUi = true)
@Composable
private fun NotificationsScreenPreview() {
    RRSTheme {
        NotificationsScreen(
            notifications = sampleNotifications,
            onNotificationClick = {},
            onMarkAllAsRead = {},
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

@Preview(showSystemUi = true)
@Composable
private fun EmptyNotificationsScreenPreview() {
    RRSTheme {
        NotificationsScreen(
            notifications = sampleNotifications,
            onNotificationClick = {},
            onMarkAllAsRead = {},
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