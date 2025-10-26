package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SupervisedUserCircle
import androidx.compose.material.icons.filled.Title
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeCategory
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import java.util.*




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InitiativeForm(
    initiativeState: Initiative,
    coordinators: List<User>,
    executors: List<User>,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onCategoryChange: (InitiativeCategory) -> Unit,
    onStartDateChange: (Date) -> Unit,
    onEndDateChange: (Date) -> Unit,
    onCoordinatorChange: (User) -> Unit,
    onExecutorChange: (User) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showStartDatePicker by remember { mutableStateOf(false) }
    var showEndDatePicker by remember { mutableStateOf(false) }

    val startDatePickerState = rememberDatePickerState(initialSelectedDateMillis = initiativeState.startDate?.time)
    val endDatePickerState = rememberDatePickerState(initialSelectedDateMillis = initiativeState.endDate?.time)

    val dateFormatter = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }

    val customColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = RrsOrangeDark,
        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        cursorColor = RrsOrangeDark,
        focusedTextColor = RrsGray900,
        unfocusedTextColor = RrsGray900,
        focusedLabelColor = RrsOrangeDark,
        errorBorderColor = Color.Red.copy(alpha = 0.8f),
        errorLabelColor = Color.Red.copy(alpha = 0.8f)
    )

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {


        CustomOutlinedTextField(
            value = initiativeState.title,
            label = "Title *",
            icon = Icons.Default.Title,
            isError = initiativeState.title.isBlank(),
            onValueChange = onTitleChange,
            keyboardType = KeyboardType.Text,
            colors = customColors
        )


        CustomOutlinedTextField(
            value = initiativeState.description,
            label = "Description *",
            icon = Icons.Default.Description,
            isError = initiativeState.description.isBlank(),
            onValueChange = onDescriptionChange,
            keyboardType = KeyboardType.Text,
            singleLine = false,
            maxLines = 4,
            colors = customColors
        )


        CustomDropdownField(
            label = "Category *",
            selectedText = initiativeState.category.name.replaceFirstChar { it.uppercase() },
            options = InitiativeCategory.entries.map { it.name },
            onItemSelected = { selected ->
                InitiativeCategory.entries.find { it.name == selected }?.let { onCategoryChange(it) }
            },
            icon = Icons.Default.Category
        )


        CustomUserDropdown(
            label = "Coordinator *",
            users = coordinators,
            selectedId = initiativeState.coordinatorId,
            onUserSelected = onCoordinatorChange,
            icon = Icons.Default.SupervisedUserCircle
        )


        CustomUserDropdown(
            label = "Executor *",
            users = executors,
            selectedId = initiativeState.executorId,
            onUserSelected = onExecutorChange,
            icon = Icons.Default.Person
        )


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CustomDateField(
                label = "Start Date",
                date = initiativeState.startDate,
                dateFormatter = dateFormatter,
                colors = customColors,
                icon = Icons.Default.CalendarMonth,
                onClick = { showStartDatePicker = true },
                modifier = Modifier.weight(1f)
            )

            CustomDateField(
                label = "End Date",
                date = initiativeState.endDate,
                dateFormatter = dateFormatter,
                colors = customColors,
                icon = Icons.Default.CalendarMonth,
                onClick = { showEndDatePicker = true },
                modifier = Modifier.weight(1f)
            )
        }



        if (showStartDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showStartDatePicker = false },
                confirmButton = {
                    Button(
                        onClick = {
                            startDatePickerState.selectedDateMillis?.let {
                                onStartDateChange(Date(it))
                            }
                            showStartDatePicker = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                    ) { Text("OK", color = Color.White) }
                },
                dismissButton = {
                    TextButton(onClick = { showStartDatePicker = false }) {
                        Text("Cancel", color = RrsGray700)
                    }
                }
            ) { DatePicker(state = startDatePickerState) }
        }

        if (showEndDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showEndDatePicker = false },
                confirmButton = {
                    Button(
                        onClick = {
                            endDatePickerState.selectedDateMillis?.let {
                                onEndDateChange(Date(it))
                            }
                            showEndDatePicker = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                    ) { Text("OK", color = Color.White) }
                },
                dismissButton = {
                    TextButton(onClick = { showEndDatePicker = false }) {
                        Text("Cancel", color = RrsGray700)
                    }
                }
            ) { DatePicker(state = endDatePickerState) }
        }
    }
}






