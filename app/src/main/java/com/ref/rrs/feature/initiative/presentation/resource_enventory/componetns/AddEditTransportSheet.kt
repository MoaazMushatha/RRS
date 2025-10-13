package com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns

import android.widget.Toast
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.getSelectedDate
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ref.rrs.feature.initiative.domain.model.Transport
import com.ref.rrs.feature.initiative.domain.model.TransportStatus
import com.ref.rrs.feature.initiative.presentation.resource_enventory.util.Util.dateFormatter
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTransportSheet(
    initial: Transport?,
    onDismiss: () -> Unit,
    onSave: (Transport) -> Unit
) {
    var shippedName by remember { mutableStateOf(initial?.shippedItemName ?: "") }
    var capacityText by remember { mutableStateOf(initial?.capacityUnits?.toString() ?: "") }
    var eta by remember { mutableStateOf(initial?.eta) }
    var etaString by remember { mutableStateOf("") }
    var selectedStatus by remember { mutableStateOf(initial?.status ?: TransportStatus.IN_TRANSIT) }
    var phoneNumber by remember { mutableStateOf(initial?.phoneNumber ?: "") }

    var showDatePickerDialog by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val datePickerState = rememberDatePickerState()

    val context = LocalContext.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFFF6F2EC)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = shippedName,
                onValueChange = { shippedName = it },
                label = {
                    Text("Shipped item")
                },
                shape = RoundedCornerShape(percent = 100),
                singleLine = true,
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
                modifier = Modifier
                    .fillMaxWidth()
            )
            OutlinedTextField(
                value = capacityText,
                onValueChange = { capacityText = it.filter { ch -> ch.isDigit() } },
                label = {
                    Text("Capacity (units)")
                },
                shape = RoundedCornerShape(percent = 100),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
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
                modifier = Modifier
                    .fillMaxWidth()
            )
            OutlinedTextField(
                value = eta?.format(dateFormatter) ?: "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth(),
                label = { Text("ETA (Expected Time Arrival)") },
                shape = RoundedCornerShape(percent = 100),
                readOnly = true,
                interactionSource = remember { MutableInteractionSource() }
                    .also { interactionSource ->
                        LaunchedEffect(interactionSource) {
                            interactionSource.interactions.collect {
                                if (it is PressInteraction.Release) {
                                    showDatePickerDialog = true
                                }
                            }
                        }
                    },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange,
                    focusedLabelColor = RrsOrangeDark,
                    cursorColor = RrsOrange,
                    selectionColors = TextSelectionColors(
                        handleColor = RrsOrange,
                        backgroundColor = RrsOrange.copy(alpha = 0.2f)
                    )
                )
            )
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                modifier = Modifier
                    .fillMaxWidth(),
                label = { Text("Phone number") },
                shape = RoundedCornerShape(percent = 100),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange,
                    focusedLabelColor = RrsOrangeDark,
                    cursorColor = RrsOrange,
                    selectionColors = TextSelectionColors(
                        handleColor = RrsOrange,
                        backgroundColor = RrsOrange.copy(alpha = 0.2f)
                    )
                )
            )
            // status chips
            Text("Status")
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TransportStatus.entries.forEach { s ->
                    val status = when (s) {
                        TransportStatus.IN_TRANSIT -> "In Transit"
                        TransportStatus.DELIVERED -> "Delivered"
                    }
                    FilterChip(
                        selected = s == selectedStatus,
                        onClick = { selectedStatus = s },
                        label = { Text(status) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RrsOrange.copy(alpha = 0.2f),
                            selectedLabelColor = RrsOrangeDark
                        )
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = onDismiss,
                    colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                ) {
                    Text("Cancel")
                }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = {
                        if (shippedName.trim().isBlank()) {
                            Toast.makeText(context, "Shipped name is required", Toast.LENGTH_SHORT)
                                .show()
                            return@Button
                        }
                        if (capacityText.trim().isBlank()) {
                            Toast.makeText(context, "Capacity is required", Toast.LENGTH_SHORT)
                                .show()
                            return@Button
                        }
                        if(phoneNumber.trim().isBlank()) {
                            Toast.makeText(context, "Phone number is required", Toast.LENGTH_SHORT)
                                .show()
                            return@Button
                        }
                        if (etaString.isBlank()) {
                            Toast.makeText(context, "ETA is required", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        val item = Transport(
                            id = initial?.id ?: UUID.randomUUID().toString(),
                            shippedItemName = shippedName,
                            capacityUnits = capacityText.toInt(),
                            eta = eta,
                            assignments = emptyList(),
                            status = selectedStatus,
                            phoneNumber = phoneNumber
                        )
                        onSave(item)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                ) {
                    Text("Save")
                }
            }
        }
    }

    if (showDatePickerDialog) {
        DatePickerDialog(
            onDismissRequest = { showDatePickerDialog = false },
            confirmButton = {
                Button(
                    onClick = {
                        eta = datePickerState.getSelectedDate()
                        if (eta == null)
                            Toast.makeText(
                                context,
                                "You need to select a date for ETA!",
                                Toast.LENGTH_SHORT
                            ).show()
                        else {
                            etaString = eta!!.format(dateFormatter)
                            showDatePickerDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                ) {
                    Text("Ok")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDatePickerDialog = false },
                    colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                ) {
                    Text("Cancel")
                }
            },
            colors = DatePickerDefaults.colors(
                containerColor = Color(0xFFF6F2EC),
                selectedDayContainerColor = RrsOrange,
                todayDateBorderColor = RrsOrange,
                todayContentColor = RrsOrange
            )
        ) {
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    containerColor = Color(0xFFF6F2EC),
                    selectedDayContainerColor = RrsOrange,
                    todayDateBorderColor = RrsOrange,
                    todayContentColor = RrsOrange
                )
            )
        }
    }
}