package com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun BeneficiarySpecificUI(
    address: String,
    onAddressChange: (String) -> Unit,
    noOfPeople: Int,
    onNoOfPeopleChange: (Int) -> Unit,
    delivered: Boolean,
    onDeliveredChange: (Boolean) -> Unit,
    deliveredAt: Long,
    onDeliveredAtChange: (Long) -> Unit
) {
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    val sdf = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }

    OutlinedTextField(
        value = address,
        onValueChange = onAddressChange,
        label = { Text("Address") },
        singleLine = false,
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = RrsOrangeDark,
            unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedLabelColor = RrsOrangeDark,
            unfocusedLabelColor = RrsGray700,
            cursorColor = RrsOrangeDark
        ),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Text)
    )
    Spacer(modifier = Modifier.height(8.dp))
    OutlinedTextField(
        value = if (noOfPeople == 0) "" else noOfPeople.toString(),
        onValueChange = {
            onNoOfPeopleChange(
                if (it.trim().isBlank())
                    0
                else
                    it.toInt()
            )
        },
        label = { Text("Number of people") },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = RrsOrangeDark,
            unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedLabelColor = RrsOrangeDark,
            unfocusedLabelColor = RrsGray700,
            cursorColor = RrsOrangeDark
        ),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
    )
    Spacer(modifier = Modifier.height(8.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = delivered,
            onCheckedChange = onDeliveredChange,
            colors = CheckboxDefaults.colors(checkedColor = RrsOrange)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text("Delivered", color = RrsGray700)
        Spacer(modifier = Modifier.width(12.dp))
        if (delivered) {
            if (showDatePicker) {
                val datePickerColors = DatePickerDefaults.colors(
                    // surface
                    containerColor = Color.White,

                    // header / title
                    titleContentColor = RrsGray900,
                    headlineContentColor = RrsGray900,
                    navigationContentColor = RrsOrangeDark, // prev/next icons

                    // weekday / day labels
                    weekdayContentColor = RrsGray700,
                    subheadContentColor = RrsGray700,

                    // years (if year selector shown)
                    yearContentColor = RrsGray900,
                    disabledYearContentColor = RrsGray700.copy(alpha = 0.5f),
                    currentYearContentColor = RrsGray900,
                    selectedYearContentColor = Color.White,
                    selectedYearContainerColor = RrsOrange,
                    disabledSelectedYearContainerColor = RrsOrange.copy(
                        alpha = 0.2f
                    ),

                    // days
                    dayContentColor = RrsGray900,
                    disabledDayContentColor = RrsGray700.copy(alpha = 0.5f),
                    selectedDayContentColor = Color.White,
                    selectedDayContainerColor = RrsOrange,           // selected date background
                    disabledSelectedDayContentColor = Color.White.copy(
                        alpha = 0.6f
                    ),
                    disabledSelectedDayContainerColor = RrsOrange.copy(
                        alpha = 0.24f
                    ),

                    // today marker
                    todayContentColor = RrsOrangeDark,
                    todayDateBorderColor = RrsOrangeDark,

                    // selection range (if range selection used)
                    dayInSelectionRangeContentColor = RrsGray900,
                    dayInSelectionRangeContainerColor = RrsOrange.copy(
                        alpha = 0.12f
                    ),

                    // small UI tweaks
                    dividerColor = RrsGray700.copy(alpha = 0.12f),

                    // keep the date text field default look (optional)
                    dateTextFieldColors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        cursorColor = RrsOrangeDark,
                        focusedTextColor = RrsGray900,
                        unfocusedTextColor = RrsGray900,
                    )
                )
                DatePickerDialog(
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                onDeliveredAtChange(datePickerState.selectedDateMillis ?: 0L)
                                showDatePicker = false
                            },
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = RrsOrange
                            )
                        ) {
                            Text(
                                text = "Ok"
                            )
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = { showDatePicker = false },
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = RrsOrange
                            )
                        ) {
                            Text(
                                text = "Cancel"
                            )
                        }
                    },
                    colors = datePickerColors
                ) {
                    DatePicker(
                        state = datePickerState,
                        colors = datePickerColors
                    )
                }
            }
            val dateText =
                if (deliveredAt == 0L) "Pick date" else sdf.format(
                    deliveredAt
                )
            OutlinedButton(
                onClick = {
                    showDatePicker = true
                },
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(dateText)
            }
        }
    }
}