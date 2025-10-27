package com.ref.rrs.feature.notification

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
<<<<<<< HEAD
import com.github.marlonlom.utilities.timeago.TimeAgo
import com.ref.rrs.R
import com.ref.rrs.feature.dashboard.domain.model.Notification
=======
import com.ref.rrs.notification.NotificationItem
>>>>>>> 5f40ad29d6178b48ba6552af0b2b53d2562ac98f
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange





@Composable
fun NotificationCard(
    notification: Notification,
    onClick: () -> Unit,
    onToggleRead: () -> Unit
) {
    val cardAlpha = if (notification.isActive) 1f else 0.5f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(cardAlpha)
            .combinedClickable(
                onClick = onClick,
                onLongClick = onToggleRead
            ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            NotificationIcon(role = notification.role)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = notification.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = RrsGray900,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    val timeAgoText = TimeAgo.using(notification.createdAt)

                    Text(
                        text = timeAgoText,
                        fontSize = 12.sp,
                        color = RrsGray700,
                        maxLines = 1,
                        overflow = TextOverflow.Clip
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = notification.body,
                    fontSize = 14.sp,
                    color = RrsGray700,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            if (!notification.isRead) {
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(RrsOrange)
                )
            }
        }
    }
}





@Composable
fun NotificationIcon(role: String) {
    val iconRes = when (role) {
        "Coordinator" -> R.drawable.reach_logo
        "Executor" -> R.drawable.ic_launcher_background
        else -> R.drawable.ic_launcher_foreground
    }

    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(CircleShape)
            .background(RrsOrange.copy(alpha = 0.1f))
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = "Role Icon",
            modifier = Modifier
                .padding(10.dp)
                .size(30.dp)
        )
    }
}


