package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.ref.rrs.feature.initiative.domain.model.Media

@Composable
fun FullScreenMediaViewer(
    item: Media,
    onClose: () -> Unit
) {
    /*AlertDialog(
        onDismissRequest = onClose,
        confirmButton = {},
        dismissButton = {},
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(placeholderBrush(item.title)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painterResource(R.drawable.ic_photo),
                        contentDescription = null,
                        modifier = Modifier.size(120.dp),
                        tint = Color.White.copy(alpha = 0.9f)
                    )
                }

                Spacer(Modifier.height(16.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text(item.title, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    Text(item.author)
                    Text(dateTimeFmt.format(item.createdAt))
                    Spacer(Modifier.height(16.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Button(
                            onClick = onEditMetadata,
                            modifier = Modifier
                                .weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                        ) {
                            Icon(
                                painterResource(R.drawable.ic_edit),
                                contentDescription = null
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Edit")
                        }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(
                            onClick = onDelete,
                            modifier = Modifier
                                .weight(1f),
                            colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                        ) {
                            Icon(
                                painterResource(R.drawable.ic_delete),
                                contentDescription = null
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Delete")
                        }
                    }
                }
            }
        },
        containerColor = Color(0xFFF6F2EC),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    )*/
    Dialog(
        onDismissRequest = onClose
    ) {
        Image(
            painter = painterResource(item.imageUrl),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(16.dp))
        )
    }
}