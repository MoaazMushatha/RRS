package com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VolunteerSpecificUI(
    role: String,
    onRoleChange: (String) -> Unit,
    missionInput: String,
    onMissionInputChange: (String) -> Unit,
    assignedMissions: List<String>,
    onAssignedMissionsChange: (List<String>) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    /*Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        // Card-like anchor
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .shadow(6.dp, RoundedCornerShape(14.dp))
                .clickable { expanded = true }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(16.dp))
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .padding(horizontal = 14.dp, vertical = 12.dp)
                    .clickable { expanded = true },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Left icon
                Icon(
                    painter = painterResource(R.drawable.ic_people), // choose appropriate icon
                    contentDescription = null,
                    tint = RrsOrange,
                    modifier = Modifier.size(20.dp)
                )

                // Title (grows)
                Text(
                    text = role.trim().ifBlank { "Select a role" },
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (role.trim().isBlank()) RrsGray700 else RrsGray900
                )

                Icon(
                    painter = painterResource(R.drawable.ic_play_arrow), // add a chevron vector
                    contentDescription = "Open",
                    tint = RrsGray700,
                    modifier = Modifier
                        .size(15.dp)
                        .rotate(90f)
                )
            }
        }

        // Menu anchored to the same parent Box
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            // optional: add a small offset so menu visually starts below the card
            // offset = DpOffset(x = 0.dp, y = 4.dp)
        ) {
            val roles = listOf(
                "Driver",
                "Team Lead",
                "Volunteer",
                "Medic",
                "Logistics Coordinator",
                "Dispatcher",
                "Enumerator",
                "Field Officer",
                "Security",
                "Translator",
                "Photographer Assistant",
                "Warehouse Staff"
            )
            roles.forEach { r ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = r,
                            style = MaterialTheme.typography.bodyMedium,
                            color = RrsGray900
                        )
                    },
                    onClick = {
                        onRoleChange(r)
                        expanded = false
                    }
                )
            }
        }
    }*/
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            tonalElevation = 6.dp,

            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp), // Padding مناسب
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_people),
                    contentDescription = null,
                    tint = RrsOrangeDark,
                    modifier = Modifier.size(24.dp)
                )


                Text(
                    text = role.trim().ifBlank { "Select a role" },
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                    style = MaterialTheme.typography.titleMedium,
                    color = if (role.trim().isBlank()) RrsGray700 else RrsGray900
                )


                Icon(
                    painter = painterResource(R.drawable.ic_arrow_backward),
                    contentDescription = "Open",
                    tint = RrsGray700,
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(if (expanded) 90f else -90f)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth(0.85f)
        ) {
            val roles = listOf(
                "Driver",
                "Team Lead",
                "Volunteer",
                "Medic",
                "Logistics Coordinator",
                "Dispatcher",
                "Enumerator",
                "Field Officer",
                "Security",
                "Translator",
                "Photographer Assistant",
                "Warehouse Staff"
            )
            roles.forEach { roleOption ->
                val roleName = roleOption.replaceFirstChar { it.uppercase() }
                val isSelected = roleOption.equals(role, ignoreCase = true)

                DropdownMenuItem(
                    text = {
                        Text(
                            text = roleName,
                            color = if (isSelected) RrsOrangeDark else RrsGray900,
                            fontWeight = if (isSelected) androidx.compose.ui.text.font.FontWeight.SemiBold else androidx.compose.ui.text.font.FontWeight.Normal
                        )
                    },
                    onClick = {
                        onRoleChange(roleOption)
                        expanded = false
                    },
                    modifier = Modifier.background(if (isSelected) RrsOrange.copy(alpha = 0.1f) else Color.Transparent),
                    trailingIcon = if (isSelected) {
                        { Icon(painterResource(R.drawable.ic_check), contentDescription = "Selected", tint = RrsOrangeDark) }
                    } else null
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(10.dp))

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = missionInput,
            onValueChange = onMissionInputChange,
            label = { Text("Assign a new mission") },
            maxLines = 4,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = RrsOrangeDark,
                unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedLabelColor = RrsOrangeDark,
                unfocusedLabelColor = RrsGray700,
                cursorColor = RrsOrangeDark
            )
        )
        Button(
            onClick = {
                val trimmed = missionInput.trim()
                if (trimmed.isNotEmpty()) {
                    onAssignedMissionsChange(
                        assignedMissions
                            .toMutableList()
                            .apply {
                                add(index = 0, element = trimmed)
                            }.toList()
                    )
                    onMissionInputChange("")
                }
            },
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
        ) {
            Text("Add")
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    if (assignedMissions.isNotEmpty()) {
        LazyRow(
            contentPadding = PaddingValues(
                vertical = 8.dp,
                horizontal = 4.dp
            )
        ) {
            itemsIndexed(assignedMissions) { idx, m ->
                OutlinedButton(
                    onClick = {
                        onAssignedMissionsChange(assignedMissions - m)
                    },
                    modifier = Modifier
                        .widthIn(max = 150.dp)
                        .padding(end = 8.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, RrsOrange)
                ) {
                    Text(m, color = RrsOrange)
                }
            }
        }
    }
}