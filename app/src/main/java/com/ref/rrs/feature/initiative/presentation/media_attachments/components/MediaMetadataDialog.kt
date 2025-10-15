package com.ref.rrs.feature.initiative.presentation.media_attachments.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

@Composable
fun MediaMetadataDialog(
    initial: Media,
    onDismiss: () -> Unit,
    onSave: (Media) -> Unit
) {
    var title by remember { mutableStateOf(initial.title) }
    var description by remember { mutableStateOf(initial.description ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit metadata") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    shape = RoundedCornerShape(percent = 100),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    maxLines = 3,
                    shape = RoundedCornerShape(percent = 100),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val new = initial.copy(
                        title = title.trim().ifBlank { "Untitled" },
                        description = description.trim().ifBlank { null }
                    )
                    onSave(new)
                },
                colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
            ) {
                Text("Cancel")
            }
        },
        containerColor = Color(0xFFF6F2EC)
    )
}