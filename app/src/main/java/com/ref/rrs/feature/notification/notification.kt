package com.ref.rrs.feature.notification

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
<<<<<<< HEAD
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
=======
>>>>>>> 5f40ad29d6178b48ba6552af0b2b53d2562ac98f
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
<<<<<<< HEAD
import androidx.compose.ui.text.style.TextOverflow
=======
>>>>>>> 5f40ad29d6178b48ba6552af0b2b53d2562ac98f
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ref.rrs.R
<<<<<<< HEAD
import com.ref.rrs.feature.dashboard.presentation.notification.NotificationsViewModel
=======
import com.ref.rrs.notification.NotificationItem
>>>>>>> 5f40ad29d6178b48ba6552af0b2b53d2562ac98f
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

<<<<<<< HEAD

=======
>>>>>>> 5f40ad29d6178b48ba6552af0b2b53d2562ac98f
@Composable
fun NotificationsScreen(
    viewModel: NotificationsViewModel = hiltViewModel(),
    bottomNavigation: @Composable () -> Unit = {},
) {
    val notifications by viewModel.notifications.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(bottomBar = bottomNavigation) { paddingValues ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Notifications",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                IconButton(onClick = { viewModel.markAllAsRead() }) {
                    Icon(
                        painterResource(R.drawable.reach_logo),
                        contentDescription = "Mark all",
                        tint = RrsOrange
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (isLoading) {
                Box(
                    Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
<<<<<<< HEAD
                    CircularProgressIndicator(color = RrsOrange)
                }
            } else if (notifications.isEmpty()) {
                EmptyNotificationView()
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(notifications, key = { it.id }) { notif ->
                        NotificationCard(
                            notification = notif,
                            onClick = {
                                viewModel.markAsRead(notif.id)
                            },
                            onToggleRead = {
                                viewModel.toggleRead(notif.id, notif.isRead)
=======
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
                                textAlign = TextAlign.Center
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
>>>>>>> 5f40ad29d6178b48ba6552af0b2b53d2562ac98f
                            }
                        )
                    }
                }

            }
        }
    }
}


@Composable
fun EmptyNotificationView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(RrsOrange.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = null,
                tint = RrsOrange,
                modifier = Modifier.size(50.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "لا يوجد إشعارات حاليًا",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = RrsGray900
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "عندما تصلك إشعارات حول المبادرات سيتم عرضها هنا",
            fontSize = 14.sp,
            color = RrsGray700,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}
