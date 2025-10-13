package com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns

import android.widget.Toast
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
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
import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.presentation.resource_enventory.util.Util.dateFormatter
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditSupplySheet(
    initial: Supply?,
    onDismiss: () -> Unit,
    onSave: (Supply) -> Unit
) {
    val context = LocalContext.current

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showDatePickerDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    var name by remember { mutableStateOf(initial?.name ?: "") }
    var qtyText by remember { mutableStateOf(initial?.quantity?.toString() ?: "") }
    var supplierName by remember { mutableStateOf(initial?.supplierName ?: "") }
    var supplierAddress by remember { mutableStateOf(initial?.supplierAddress ?: "") }
    var supplierPhone by remember { mutableStateOf(initial?.supplierPhone ?: "") }
    var eta by remember { mutableStateOf(initial?.expectedArrival) }
    var etaString by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf(initial?.notes ?: "") }

    val isValid = remember(
        name,
        qtyText,
        etaString
    ) { name.isNotBlank() && qtyText.isNotBlank() && etaString.isNotBlank() }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFFF6F2EC)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name*") },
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
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = qtyText,
                    onValueChange = { qtyText = it.filter { ch -> ch.isDigit() } },
                    label = { Text("Quantity*") },
                    shape = RoundedCornerShape(percent = 100),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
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
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = eta?.format(dateFormatter) ?: "",
                    onValueChange = {},
                    label = { Text(text = "ETA (Expected Time Arrival)") },
                    readOnly = true,
                    shape = RoundedCornerShape(percent = 100),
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
            }
            item {
                OutlinedTextField(
                    value = supplierName,
                    onValueChange = { supplierName = it },
                    label = { Text("Supplier Name") },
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
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = supplierAddress,
                    onValueChange = { supplierAddress = it },
                    label = { Text("Supplier Address") },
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
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = supplierPhone,
                    onValueChange = {
                        supplierPhone =
                            it.filter { ch -> ch.isDigit() || ch == '+' || ch == '-' || ch == ' ' }
                    },
                    label = { Text("Supplier Phone") },
                    shape = RoundedCornerShape(percent = 100),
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
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes") },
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
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                Spacer(Modifier.height(8.dp))
            }
            item {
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
                            val item = Supply(
                                id = initial?.id ?: UUID.randomUUID().toString(),
                                name = name.trim(),
                                quantity = qtyText.toIntOrNull() ?: 0,
                                supplierName = supplierName.ifBlank { null },
                                supplierAddress = supplierAddress.ifBlank { null },
                                supplierPhone = supplierPhone.ifBlank { null },
                                expectedArrival = eta,
                                notes = notes.ifBlank { null }
                            )
                            onSave(item)
                        },
                        enabled = isValid,
                        colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }

    if (showDatePickerDialog) {
        DatePickerDialog(
            onDismissRequest = {
                etaString = ""
                showDatePickerDialog = false
            },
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
                    onClick = {
                        etaString = ""
                        showDatePickerDialog = false
                    },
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