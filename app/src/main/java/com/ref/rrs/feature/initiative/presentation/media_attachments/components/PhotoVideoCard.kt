package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.ui.theme.RrsOrange
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun PhotoVideoCard(
    modifier: Modifier = Modifier,
    mediaItem: Media,
    isVideo: Boolean,
    deleteEnabled: Boolean,
    onClick: (Media) -> Unit,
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
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = { onClick(mediaItem) },
                    onLongPress = { if(deleteEnabled) menuExpanded = true }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        if(!isVideo) {
            AsyncImage(
                model = mediaItem.fileUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
            )
        } else {
            VideoThumbnailFromUrl(
                modifier = Modifier
                    .fillMaxSize(),
                url = mediaItem.fileUrl
            )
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
                onDelete = {
                    onDelete(mediaItem)
                    menuExpanded = false
                }
            )
        }
    }
}

@Composable
private fun VideoThumbnailFromUrl(
    url: String,
    modifier: Modifier = Modifier,
    timeUs: Long = 1000L,
    onError: ((Throwable) -> Unit)? = null
) {
    val bitmapState = produceState<Bitmap?>(initialValue = null, key1 = url, key2 = timeUs) {
        withContext(Dispatchers.IO) {
            val retriever = MediaMetadataRetriever()
            try {
                retriever.setDataSource(url, HashMap())
                val b = retriever.getFrameAtTime(timeUs, MediaMetadataRetriever.OPTION_CLOSEST)
                value = b
            } catch (e: Exception) {
                onError?.invoke(e)
                value = null
            } finally {
                try { retriever.release() } catch (_: Exception) {}
            }
        }
    }

    if (bitmapState.value != null) {
        Image(
            bitmap = bitmapState.value!!.asImageBitmap(),
            contentDescription = "thumbnail",
            modifier = modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = RrsOrange)
        }
    }
}