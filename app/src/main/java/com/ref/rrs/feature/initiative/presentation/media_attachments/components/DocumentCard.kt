package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.feature.initiative.domain.model.MediaType
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.math.abs

private val dateTimeFmt: DateTimeFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy • HH:mm")
    .withZone(ZoneId.systemDefault())

@Composable
fun DocumentCard(
    item: Media,
    modifier: Modifier = Modifier,
    onOpen: (Media) -> Unit,
    onEdit: (Media) -> Unit,
    onDelete: (Media) -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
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
                        onLongPress = { menuExpanded = true }
                    )
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            // document thumbnail
            val ext = deriveExtension(item)
            val bg = thumbnailBrush(item.title)
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(bg)
                    .clickable { onOpen(item) },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = ext,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "DOC",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Middle: title + description + meta
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 4.dp)
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                item.description?.takeIf { it.isNotBlank() }?.let {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = item.author,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = dateTimeFmt.format(item.createdAt),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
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
                onEdit = {
                    menuExpanded = false
                    onEdit(item)
                },
                onDelete = {
                    menuExpanded = false
                    onDelete(item)
                }
            )
        }
    }
}

@Composable
private fun thumbnailBrush(seed: String): Brush {
    // simple pleasant gradient based on hash
    val colors = listOf(
        Color(0xFF8ECAF0),
        Color(0xFFB39DDB),
        Color(0xFF90CAF9),
        Color(0xFFA5D6A7),
        Color(0xFFFFCC80)
    )
    val idx = (abs(seed.hashCode()) % colors.size)
    val c1 = colors[idx]
    val c2 = colors[(idx + 1) % colors.size]
    return Brush.verticalGradient(listOf(c1, c2))
}

private fun deriveExtension(item: Media): String {
    return "PDF"
}

@Preview(showBackground = true)
@Composable
private fun DocumentCardPreview() {
    val sample = Media(
        title = "Packing_List_SiteA.pdf",
        description = "Packing list for Site A distribution, includes quantities and batch numbers.",
        type = MediaType.DOCUMENT,
        createdAt = Instant.now().minusSeconds(3600 * 24),
        author = "Coordinator Jane"
    )

    MaterialTheme {
        Surface(modifier = Modifier.padding(12.dp)) {
            DocumentCard(item = sample, onOpen = {}, onEdit = {}, onDelete = {})
        }
    }
}