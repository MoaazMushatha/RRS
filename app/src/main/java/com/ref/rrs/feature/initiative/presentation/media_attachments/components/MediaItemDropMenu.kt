package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MediaItemDropMenu(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    onDismiss: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    DropdownMenu(
        modifier = modifier,
        expanded = expanded,
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(16.dp)
    ) {
        DropdownMenuItem(
            text = {
                Text(
                    text = "Edit"
                )
            },
            onClick = { onEdit() }
        )
        DropdownMenuItem(
            text = {
                Text(
                    text = "Delete"
                )
            },
            onClick = { onDelete() }
        )
    }
}