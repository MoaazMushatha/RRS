package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Media

@Composable
fun PhotoVideoCard(
    modifier: Modifier = Modifier,
    mediaItem: Media,
    isVideo: Boolean,
    onClick: (Media) -> Unit,
    onEdit: (Media) -> Unit,
    onDelete: (Media) -> Unit,
) {
    var menuExpanded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(16.dp)
            )
            .clip(RoundedCornerShape(16.dp))
            /*.combinedClickable(
                onClick = { onClick(mediaItem) },
                onLongClick = { menuExpanded = true }
            )*/
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = { onClick(mediaItem) },
                    onLongPress = { menuExpanded = true }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(mediaItem.imageUrl),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
        )
        if (isVideo) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable { onClick(mediaItem) },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_play_arrow),
                    contentDescription = "Play video"
                )
            }
        }
        if(menuExpanded) {
            MediaItemDropMenu(
                expanded = menuExpanded,
                onDismiss = { menuExpanded = false },
                onEdit = {
                    onEdit(mediaItem)
                    menuExpanded = false
                },
                onDelete = {
                    onDelete(mediaItem)
                    menuExpanded = false
                }
            )
        }
    }
}