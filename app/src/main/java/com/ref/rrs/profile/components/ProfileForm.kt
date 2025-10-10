package com.ref.rrs.profile.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun getProfileTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = RrsOrangeDark,
    unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
    focusedContainerColor = Color.White,
    unfocusedContainerColor = Color.White,
    cursorColor = RrsOrangeDark,
    focusedTextColor = RrsGray900,
    unfocusedTextColor = RrsGray900,
    focusedLabelColor = RrsOrangeDark
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileForm(
    isEditing: Boolean,
    fullName: String,
    onFullNameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    phoneNumber: String,
    onPhoneNumberChange: (String) -> Unit,
    phoneAlt: String,
    onPhoneAltChange: (String) -> Unit,
    address: String,
    onAddressChange: (String) -> Unit,
    isFormValid: Boolean,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val customColors = getProfileTextFieldColors()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {


        if (isEditing) {
            OutlinedTextField(
                value = fullName,
                onValueChange = onFullNameChange,
                label = { Text("Full Name") },
                leadingIcon = {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = RrsOrangeDark
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = customColors,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            )
        } else {
            ProfileFieldDisplay(
                label = "Full Name",
                value = fullName.ifEmpty { "-" },
                leadingIcon = Icons.Default.Person,
                modifier = Modifier.fillMaxWidth()
            )
        }



        if (isEditing) {
            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = { Text("Email") },
                leadingIcon = {
                    Icon(
                        Icons.Default.Email,
                        contentDescription = null,
                        tint = RrsOrangeDark
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = customColors,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            )
        } else {
            ProfileFieldDisplay(
                label = "Email",
                value = email.ifEmpty { "-" },
                leadingIcon = Icons.Default.Email,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Phone Number
        if (isEditing) {
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = onPhoneNumberChange,
                label = { Text("Phone Number") },
                leadingIcon = {
                    Icon(
                        Icons.Default.Phone,
                        contentDescription = null,
                        tint = RrsOrangeDark
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = customColors,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            )
        } else {
            ProfileFieldDisplay(
                label = "Phone Number",
                value = phoneNumber.ifEmpty { "-" },
                leadingIcon = Icons.Default.Phone,
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (isEditing) {
            OutlinedTextField(
                value = phoneAlt,
                onValueChange = onPhoneAltChange,
                label = { Text("Alternative Phone") },
                leadingIcon = {
                    Icon(
                        Icons.Default.Phone,
                        contentDescription = null,
                        tint = RrsOrangeDark
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = customColors,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            )
        } else {
            ProfileFieldDisplay(
                label = "Alternative Phone",
                value = phoneAlt.ifEmpty { "-" },
                leadingIcon = Icons.Default.Phone,
                modifier = Modifier.fillMaxWidth()
            )
        }


        if (isEditing) {
            OutlinedTextField(
                value = address,
                onValueChange = onAddressChange,
                label = { Text("Address") },
                leadingIcon = {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = RrsOrangeDark
                    )
                },
                singleLine = false,
                maxLines = 3,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = customColors,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            )
        } else {
            ProfileFieldDisplay(
                label = "Address",
                value = address.ifEmpty { "-" },
                leadingIcon = Icons.Default.LocationOn,
                modifier = Modifier.fillMaxWidth()
            )
        }



        if (isEditing) {
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = RrsOrange
                    ),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(RrsOrange, RrsOrange)
                        )
                    )
                ) {
                    Text(
                        text = "Cancel",
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // Save Button
                Button(
                    onClick = onSave,
                    enabled = isFormValid,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFormValid) RrsOrange else RrsOrange.copy(alpha = 0.5f)
                    )
                ) {
                    Text(
                        text = "Save",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

