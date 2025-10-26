package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.feature.initiative.domain.model.MediaType
import com.ref.rrs.ui.theme.RrsOrange
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun DocumentCard(
    item: Media,
    deleteEnabled: Boolean,
    modifier: Modifier = Modifier,
    onOpen: (Media) -> Unit,
    onDelete: (Media) -> Unit
) {
    val dateFormatter = SimpleDateFormat("dd M, yyyy", Locale.ROOT)

    var menuExpanded by remember { mutableStateOf(false) }
    val documentExtension = extractFileExtensionFromUrl(item.fileUrl).uppercase()

    Box {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .padding(8.dp)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = { onOpen(item) },
                        onLongPress = { if(deleteEnabled) menuExpanded = true }
                    )
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            // document thumbnail
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(RrsOrange.copy(0.2f))
                    .clickable { onOpen(item) },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = documentExtension,
                        style = MaterialTheme.typography.titleLarge,
                        color = RrsOrange,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "DOC",
                        style = MaterialTheme.typography.bodySmall,
                        color = RrsOrange
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Middle: title + description + meta
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 4.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = documentExtension,
                    style = MaterialTheme.typography.titleLarge,
                    color = RrsOrange,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = dateFormatter.format(item.createdAt),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Right: actions
            IconButton(
                onClick = { onOpen(item) },
                modifier = Modifier.semantics { contentDescription = "Open document" }
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_open_in_new),
                    contentDescription = null
                )
            }
        }
        if(menuExpanded) {
            MediaItemDropMenu(
                expanded = menuExpanded,
                onDismiss = { menuExpanded = false },
                onDelete = {
                    menuExpanded = false
                    onDelete(item)
                }
            )
        }
    }
}

private fun extractFileExtensionFromUrl(fileUrl: String): String {
    val endIndex = fileUrl.indexOf('?') - 1
    var startIndex = endIndex - 1

    while(fileUrl[startIndex] != '.') {
        startIndex--
    }

    return fileUrl.substring(
        startIndex = startIndex + 1,
        endIndex = endIndex + 1
    )
}

@Preview(showBackground = true)
@Composable
private fun DocumentCardPreview() {
    val sample = Media(
        id = "",
        type = MediaType.DOCUMENT.toString(),
        createdAt = System.currentTimeMillis(),
        fileUrl = ""
    )

    MaterialTheme {
        Surface(modifier = Modifier.padding(12.dp)) {
            DocumentCard(item = sample, deleteEnabled = true, onOpen = {}, onDelete = {})
        }
    }
}