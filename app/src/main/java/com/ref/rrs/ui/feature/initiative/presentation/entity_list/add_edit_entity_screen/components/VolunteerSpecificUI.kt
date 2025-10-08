package com.ref.rrs.ui.feature.initiative.presentation.entity_list.add_edit_entity_screen.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        // Card-like anchor
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            tonalElevation = 6.dp,
            modifier = Modifier
                .widthIn(min = 160.dp)
                .shadow(6.dp, RoundedCornerShape(14.dp))
                .clickable { expanded = true }
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 14.dp, vertical = 12.dp),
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