package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil3.compose.AsyncImage
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.feature.initiative.domain.model.MediaType
import io.sanghun.compose.video.VideoPlayer
import io.sanghun.compose.video.uri.VideoPlayerMediaItem

@Composable
fun FullScreenMediaViewer(
    item: Media,
    onClose: () -> Unit
) {
    Dialog(
        onDismissRequest = onClose
    ) {
        if(item.type == MediaType.PHOTO.name) {
            AsyncImage(
                model = item.fileUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(16.dp))
            )
        } else if(item.type == MediaType.VIDEO.name) {
            VideoPlayer(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(16.dp)),
                mediaItems = listOf(
                    VideoPlayerMediaItem.NetworkMediaItem(
                        url = item.fileUrl
                    )
                )
            )
        }
    }
}