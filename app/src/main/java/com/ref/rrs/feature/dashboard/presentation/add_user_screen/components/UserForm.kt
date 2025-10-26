package com.ref.rrs.feature.dashboard.presentation.add_user_screen.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.SupervisedUserCircle
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.feature.dashboard.domain.model.UserRole
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import androidx.compose.material3.ExposedDropdownMenuDefaults.TrailingIcon as DropdownTrailingIcon



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserForm(
    userState: User,
    onFullNameChange: (String) -> Unit,
    onRoleChange: (UserRole) -> Unit,
    onAddressChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onPhoneAltChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var passwordVisible by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }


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

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = userState.fullName,
            onValueChange = onFullNameChange,
            label = { Text("Full Name *") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Full Name Icon") },
            isError = userState.fullName.isBlank(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = customColors,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        )


        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = userState.role.name.replaceFirstChar { it.uppercase() },
                onValueChange = {},
                label = { Text("Role *") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.SupervisedUserCircle,
                        contentDescription = "Role Icon",
                        tint = RrsOrangeDark
                    )
                },

                trailingIcon = { DropdownTrailingIcon(expanded = expanded) },

                supportingText = {
                    Text(
                        text = "Current Role: ${userState.role.name.replaceFirstChar { it.uppercase() }}",
                        color = RrsGray900.copy(alpha = 0.7f)
                    )
                },

                singleLine = true,
                readOnly = true,

                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),

                shape = RoundedCornerShape(28.dp),
                colors = customColors
            )


            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color.White)
            ) {
                UserRole.entries.forEach { roleOption ->
                    val isSelected = roleOption == userState.role
                    val itemBackgroundColor = if (isSelected) {
                        RrsOrange.copy(alpha = 0.1f)
                    } else Color.Transparent

                    val itemTextColor = if (isSelected) RrsOrangeDark else RrsGray900

                    DropdownMenuItem(
                        text = {
                            Text(
                                text = roleOption.name.replaceFirstChar { it.uppercase() },
                                color = itemTextColor,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        },
                        onClick = {
                            onRoleChange(roleOption)
                            expanded = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(itemBackgroundColor)
                            .padding(vertical = 4.dp),
                        trailingIcon = if (isSelected) {
                            { Icon(Icons.Default.Check, contentDescription = "Selected", tint = RrsOrangeDark) }
                        } else null
                    )
                }
            }
        }

        OutlinedTextField(
            value = userState.address,
            onValueChange = onAddressChange,
            label = { Text("Address *") },
            leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = "Address Icon") },
            isError = userState.address.isBlank(),
            singleLine = false,
            maxLines = 3,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = customColors,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        )

        // 4. Phone
        OutlinedTextField(
            value = userState.phone,
            onValueChange = onPhoneChange,
            label = { Text("Phone Number *") },
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone Icon") },
            isError = userState.phone.isBlank(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = customColors,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        )

        // 5. Alternative Phone
        OutlinedTextField(
            value = userState.phoneAlt,
            onValueChange = onPhoneAltChange,
            label = { Text("Alternative Phone (Optional)") },
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Alt Phone Icon") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = customColors,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        )

        // 6. Email
        val isEmailValid = android.util.Patterns.EMAIL_ADDRESS.matcher(userState.email).matches()
        val showEmailError = userState.email.isNotBlank() && !isEmailValid
        OutlinedTextField(
            value = userState.email,
            onValueChange = onEmailChange,
            label = { Text("Email *") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email Icon") },
            isError = showEmailError,
            supportingText = if (showEmailError) {
                { Text("Invalid email format.") }
            } else null,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = customColors,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        )

        val isPasswordWeak = userState.password.isNotBlank() && userState.password.length < 6
        OutlinedTextField(
            value = userState.password,
            onValueChange = onPasswordChange,
            label = { Text("Password *") },
            leadingIcon = { Icon(Icons.Default.KeyboardArrowRight, contentDescription = "Password Leading Icon") },

            isError = isPasswordWeak,
            supportingText = if (isPasswordWeak) {
                { Text("Password must be at least 6 characters.") }
            } else null,
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = customColors,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible)
                            Icons.Default.Favorite
                        else
                            Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = if (passwordVisible) "Hide password" else "Show password",
                        tint = RrsOrangeDark
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        )
    }
}

