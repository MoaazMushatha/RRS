package com.ref.rrs.profile.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.R
import com.ref.rrs.profile.ProfileFieldDisplay
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

@Composable
fun ProfileForm(
    isEditing: Boolean,
    firstName: String,
    onFirstNameChange: (String) -> Unit,
    lastName: String,
    onLastNameChange: (String) -> Unit,
    username: String,
    onUsernameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    phoneNumber: String,
    onPhoneNumberChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    passwordVisible: Boolean,
    onPasswordVisibilityChange: (Boolean) -> Unit,
    isFormValid: Boolean,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Name Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (isEditing) {
                // Editable First Name
                OutlinedTextField(
                    value = firstName,
                    onValueChange = onFirstNameChange,
                    label = { Text("First Name") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        cursorColor = RrsOrangeDark,
                        focusedTextColor = RrsGray900,
                        unfocusedTextColor = RrsGray900,
                        focusedLabelColor = RrsOrangeDark
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                )

                // Editable Last Name
                OutlinedTextField(
                    value = lastName,
                    onValueChange = onLastNameChange,
                    label = { Text("Last Name") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        cursorColor = RrsOrangeDark,
                        focusedTextColor = RrsGray900,
                        unfocusedTextColor = RrsGray900,
                        focusedLabelColor = RrsOrangeDark
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                )
            } else {
                // Display Only - First Name
                ProfileFieldDisplay(
                    label = "First Name",
                    value = firstName.ifEmpty { "-" },
                    modifier = Modifier.weight(1f)
                )

                // Display Only - Last Name
                ProfileFieldDisplay(
                    label = "Last Name",
                    value = lastName.ifEmpty { "-" },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Username
        if (isEditing) {
            OutlinedTextField(
                value = username,
                onValueChange = onUsernameChange,
                label = { Text("Username") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    cursorColor = RrsOrangeDark,
                    focusedTextColor = RrsGray900,
                    unfocusedTextColor = RrsGray900,
                    focusedLabelColor = RrsOrangeDark
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            )
        } else {
            ProfileFieldDisplay(
                label = "Username",
                value = username.ifEmpty { "-" },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Email
        if (isEditing) {
            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = { Text("Email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    cursorColor = RrsOrangeDark,
                    focusedTextColor = RrsGray900,
                    unfocusedTextColor = RrsGray900,
                    focusedLabelColor = RrsOrangeDark
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            )
        } else {
            ProfileFieldDisplay(
                label = "Email",
                value = email.ifEmpty { "-" },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Phone Number
        if (isEditing) {
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = onPhoneNumberChange,
                label = { Text("Phone Number") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    cursorColor = RrsOrangeDark,
                    focusedTextColor = RrsGray900,
                    unfocusedTextColor = RrsGray900,
                    focusedLabelColor = RrsOrangeDark
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            )
        } else {
            ProfileFieldDisplay(
                label = "Phone Number",
                value = phoneNumber.ifEmpty { "-" },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Password
        if (isEditing) {
            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChange,
                label = { Text("Password") },
                singleLine = true,
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    cursorColor = RrsOrangeDark,
                    focusedTextColor = RrsGray900,
                    unfocusedTextColor = RrsGray900,
                ),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { onPasswordVisibilityChange(!passwordVisible) }) {
                        Icon(
                            painter = if (passwordVisible)
                                painterResource(R.drawable.ic_launcher_foreground)
                            else
                                painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = if (passwordVisible) "Hide password" else "Show password",
                            tint = RrsOrangeDark
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                keyboardActions = KeyboardActions(onDone = {
                    if (isFormValid) onSave()
                })
            )
        } else {
            ProfileFieldDisplay(
                label = "Password",
                value = "●●●●●●●●",
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Action Buttons (only visible when editing)
        if (isEditing) {
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Cancel Button
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = RrsOrange
                    ),
                    border = androidx.compose.material3.ButtonDefaults.outlinedButtonBorder.copy(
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