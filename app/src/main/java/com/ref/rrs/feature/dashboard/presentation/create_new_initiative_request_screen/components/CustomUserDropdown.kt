package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomUserDropdown(
    label: String,
    users: List<User>,
    selectedId: String?,
    onUserSelected: (User) -> Unit,
    icon: ImageVector,
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedUser = users.find { it.uid == selectedId }

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
        OutlinedTextField(
            value = selectedUser?.fullName ?: "Select $label",
            onValueChange = {},
            label = { Text(label) },
            leadingIcon = { Icon(icon, contentDescription = null, tint = RrsOrangeDark) },
            trailingIcon = { DropdownTrailingIcon(expanded) },
            singleLine = true,
            readOnly = true,
            enabled = users.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            shape = RoundedCornerShape(28.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = RrsOrangeDark,
                unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.LightGray.copy(alpha = 0.3f)
            ),
            supportingText = {
                when {
                    users.isEmpty() -> Text(
                        "Please add $label first",
                        color = Color.Red.copy(alpha = 0.8f)
                    )
                    selectedUser != null -> Text(
                        "Selected: ${selectedUser.fullName}",
                        color = RrsGray700
                    )
                }
            }
        )

        if (users.isNotEmpty()) {
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color.White)
            ) {
                users.forEach { user ->
                    val isSelected = user.uid == selectedUser?.uid
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = user.fullName,
                                color = if (isSelected) RrsOrangeDark else RrsGray900,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        },
                        onClick = {
                            onUserSelected(user)
                            expanded = false
                        },
                        trailingIcon = if (isSelected) {
                            {
                                Icon(
                                    Icons.Default.Check,
                                    contentDescription = null,
                                    tint = RrsOrangeDark
                                )
                            }
                        } else null,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}



