package com.ref.rrs.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.ref.rrs.profile.components.CustomProfileHeader
import com.ref.rrs.profile.components.ProfileForm
import com.ref.rrs.profile.data.ProfileState
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark






@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    profileState: ProfileState = ProfileState(),
    onSave: (ProfileState) -> Unit = {},
    onLogout: () -> Unit = {},
    bottomNavigation: @Composable () -> Unit = {}
) {
    var isEditing by remember { mutableStateOf(false) }
    var firstName by remember { mutableStateOf(profileState.firstName) }
    var lastName by remember { mutableStateOf(profileState.lastName) }
    var username by remember { mutableStateOf(profileState.username) }
    var email by remember { mutableStateOf(profileState.email) }
    var phoneNumber by remember { mutableStateOf(profileState.phoneNumber) }
    var password by remember { mutableStateOf(profileState.password) }
    var passwordVisible by remember { mutableStateOf(false) }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    // Launcher لاختيار الصورة من الاستوديو
    val pickMedia = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            selectedImageUri = uri
        }
    }

    val isFormValid = firstName.isNotBlank() &&
            lastName.isNotBlank() &&
            username.isNotBlank() &&
            email.isNotBlank() &&
            phoneNumber.isNotBlank()

    // دالة لفتح الاستوديو واختيار الصورة
    val onImageChange: () -> Unit = {
        pickMedia.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
    }

    Scaffold(
        bottomBar = bottomNavigation,
        containerColor = Color(0xFFF6F2EC)
    ) { paddingValues ->
        Surface(modifier = modifier.fillMaxSize(), color = Color(0xFFF6F2EC)) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Background decorative element
                Box(
                    modifier = Modifier
                        .size(360.dp)
                        .align(Alignment.TopStart)
                        .offset(x = (-80).dp, y = (-140).dp)
                        .shadow(
                            elevation = 16.dp,
                            shape = CircleShape,
                            spotColor = RrsOrangeDark
                        )
                        .clip(CircleShape)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(RrsOrange, Color.Transparent)
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp)
                        .padding(top = 16.dp, bottom = 16.dp)
                ) {
                    // Profile Header مخصص يعرض الصورة المختارة
                    CustomProfileHeader(
                        selectedImageUri = selectedImageUri,
                        defaultImageRes = profileState.profileImage,
                        isEditing = isEditing,
                        onEditClick = {
                            isEditing = true
                            // Clear password field when starting to edit
                            password = ""
                        },
                        onLogoutClick = onLogout,
                        onImageChange = onImageChange,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    ProfileForm(
                        isEditing = isEditing,
                        firstName = firstName,
                        onFirstNameChange = { firstName = it },
                        lastName = lastName,
                        onLastNameChange = { lastName = it },
                        username = username,
                        onUsernameChange = { username = it },
                        email = email,
                        onEmailChange = { email = it },
                        phoneNumber = phoneNumber,
                        onPhoneNumberChange = { phoneNumber = it },
                        password = password,
                        onPasswordChange = { password = it },
                        passwordVisible = passwordVisible,
                        onPasswordVisibilityChange = { passwordVisible = it },
                        isFormValid = isFormValid,
                        onSave = {
                            onSave(
                                ProfileState(
                                    firstName = firstName,
                                    lastName = lastName,
                                    username = username,
                                    email = email,
                                    phoneNumber = phoneNumber,
                                    password = password,
                                    profileImage = profileState.profileImage // يمكنك حفظ URI هنا
                                )
                            )
                            isEditing = false
                        },
                        onCancel = {
                            isEditing = false
                            // Reset to original values
                            firstName = profileState.firstName
                            lastName = profileState.lastName
                            username = profileState.username
                            email = profileState.email
                            phoneNumber = profileState.phoneNumber
                            password = profileState.password
                            selectedImageUri = null // إعادة تعيين الصورة المختارة
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}


@Preview(showSystemUi = true)
@Composable
private fun ProfileScreenPreview() {
    RRSTheme {

        ProfileScreen(
            profileState = ProfileState(
                firstName = "John",
                lastName = "Doe",
                username = "johndoe",
                email = "john.doe@example.com",
                phoneNumber = "+1234567890",
                password = "********"
            ),
            onSave = {},
            onLogout = {},
            bottomNavigation = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Bottom Navigation")
                }
            }
        )
    }
}
//
//data class ProfileState(
//    val firstName: String = "",
//    val lastName: String = "",
//    val username: String = "",
//    val email: String = "",
//    val phoneNumber: String = "",
//    val password: String = "********", // Default masked password
//    val profileImage: Int? = R.drawable.reach_logo
//)
//
//@Composable
//fun ProfileScreen(
//    modifier: Modifier = Modifier,
//    profileState: ProfileState = ProfileState(),
//    onSave: (ProfileState) -> Unit = {},
//    onImageChange: () -> Unit = {},
//) {
//    var isEditing by remember { mutableStateOf(false) }
//    var firstName by remember { mutableStateOf(profileState.firstName) }
//    var lastName by remember { mutableStateOf(profileState.lastName) }
//    var username by remember { mutableStateOf(profileState.username) }
//    var email by remember { mutableStateOf(profileState.email) }
//    var phoneNumber by remember { mutableStateOf(profileState.phoneNumber) }
//    var password by remember { mutableStateOf(profileState.password) }
//    var passwordVisible by remember { mutableStateOf(false) }
//
//    val isFormValid = firstName.isNotBlank() &&
//            lastName.isNotBlank() &&
//            username.isNotBlank() &&
//            email.isNotBlank() &&
//            phoneNumber.isNotBlank()
//
//    Surface(modifier = modifier.fillMaxSize(), color = Color(0xFFF6F2EC)) {
//        Box(modifier = Modifier.fillMaxSize()) {
//            // Background decorative element
//            Box(
//                modifier = Modifier
//                    .size(360.dp)
//                    .offset(x = (-80).dp, y = (-140).dp)
//                    .shadow(
//                        elevation = 16.dp,
//                        shape = CircleShape,
//                        spotColor = RrsOrangeDark
//                    )
//                    .clip(CircleShape)
//                    .background(
//                        brush = Brush.verticalGradient(
//                            colors = listOf(RrsOrange, Color.Transparent)
//                        )
//                    )
//            )
//
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(horizontal = 24.dp)
//                    .padding(top = 80.dp, bottom = 28.dp),
//                verticalArrangement = Arrangement.SpaceBetween
//            ) {
//                // Profile Header with Image and Edit Button
//                Column(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Box(
//                        modifier = Modifier
//                            .size(120.dp)
//                            .shadow(
//                                elevation = 16.dp,
//                                shape = CircleShape
//                            )
//                            .clip(CircleShape)
//                            .background(Color.White)
//                    ) {
//                        Image(
//                            painter = painterResource(profileState.profileImage ?: R.drawable.reach_logo),
//                            contentDescription = "Profile Image",
//                            contentScale = ContentScale.Crop,
//                            modifier = Modifier
//                                .size(120.dp)
//                                .clip(CircleShape)
//                                .clickable { if (isEditing) onImageChange() }
//                        )
//
//                        // Edit icon overlay for image (only visible when editing)
//                        if (isEditing) {
//                            Box(
//                                modifier = Modifier
//                                    .align(Alignment.BottomEnd)
//                                    .size(36.dp)
//                                    .clip(CircleShape)
//                                    .background(RrsOrange)
//                                    .clickable { onImageChange() },
//                                contentAlignment = Alignment.Center
//                            ) {
//                                Icon(
//                                    painter = painterResource(R.drawable.ic_launcher_foreground), // You'll need to add this icon
//                                    contentDescription = "Edit Profile Image",
//                                    tint = Color.White,
//                                    modifier = Modifier.size(18.dp)
//                                )
//                            }
//                        }
//                    }
//
//                    Spacer(modifier = Modifier.height(16.dp))
//
//                    Row(
//                        verticalAlignment = Alignment.CenterVertically,
//                        horizontalArrangement = Arrangement.Center
//                    ) {
//                        Text(
//                            text = "Profile Settings",
//                            fontSize = 28.sp,
//                            fontWeight = FontWeight.Bold,
//                            color = RrsGray900
//                        )
//
//                        Spacer(modifier = Modifier.width(12.dp))
//
//                        // Edit Toggle Button
//                        IconButton(
//                            onClick = {
//                                isEditing = !isEditing
//                                if (!isEditing) {
//                                    // Reset to original values when canceling edit
//                                    firstName = profileState.firstName
//                                    lastName = profileState.lastName
//                                    username = profileState.username
//                                    email = profileState.email
//                                    phoneNumber = profileState.phoneNumber
//                                    password = profileState.password
//                                } else {
//                                    // Clear password field when starting to edit
//                                    password = ""
//                                }
//                            },
//                            modifier = Modifier
//                                .size(40.dp)
//                                .background(
//                                    color = if (isEditing) RrsOrange else RrsGray700,
//                                    shape = CircleShape
//                                )
//                        ) {
//                            Icon(
//                                painter = if (isEditing)
//                                    painterResource(R.drawable.ic_launcher_background)
//                                else
//                                    painterResource(R.drawable.ic_launcher_foreground),
//                                contentDescription = if (isEditing) "Cancel Edit" else "Edit Profile",
//                                tint = Color.White,
//                                modifier = Modifier.size(20.dp)
//                            )
//                        }
//                    }
//
//                    Spacer(modifier = Modifier.height(8.dp))
//
//                    Text(
//                        text = if (isEditing) "Edit your personal information" else "View your personal information",
//                        fontSize = 14.sp,
//                        color = RrsGray700
//                    )
//                }
//
//                // Profile Form
//                Column(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .weight(1f),
//                    verticalArrangement = Arrangement.spacedBy(12.dp)
//                ) {
//                    // Name Row
//                    Row(
//                        modifier = Modifier.fillMaxWidth(),
//                        horizontalArrangement = Arrangement.spacedBy(12.dp)
//                    ) {
//                        if (isEditing) {
//                            // Editable First Name
//                            OutlinedTextField(
//                                value = firstName,
//                                onValueChange = { firstName = it },
//                                label = { Text("First Name") },
//                                singleLine = true,
//                                modifier = Modifier.weight(1f),
//                                shape = RoundedCornerShape(28.dp),
//                                colors = OutlinedTextFieldDefaults.colors(
//                                    focusedBorderColor = RrsOrangeDark,
//                                    unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
//                                    focusedContainerColor = Color.White,
//                                    unfocusedContainerColor = Color.White,
//                                    cursorColor = RrsOrangeDark,
//                                    focusedTextColor = RrsGray900,
//                                    unfocusedTextColor = RrsGray900,
//                                    focusedLabelColor = RrsOrangeDark
//                                ),
//                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
//                            )
//
//                            // Editable Last Name
//                            OutlinedTextField(
//                                value = lastName,
//                                onValueChange = { lastName = it },
//                                label = { Text("Last Name") },
//                                singleLine = true,
//                                modifier = Modifier.weight(1f),
//                                shape = RoundedCornerShape(28.dp),
//                                colors = OutlinedTextFieldDefaults.colors(
//                                    focusedBorderColor = RrsOrangeDark,
//                                    unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
//                                    focusedContainerColor = Color.White,
//                                    unfocusedContainerColor = Color.White,
//                                    cursorColor = RrsOrangeDark,
//                                    focusedTextColor = RrsGray900,
//                                    unfocusedTextColor = RrsGray900,
//                                    focusedLabelColor = RrsOrangeDark
//                                ),
//                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
//                            )
//                        } else {
//                            // Display Only - First Name
//                            ProfileFieldDisplay(
//                                label = "First Name",
//                                value = firstName.ifEmpty { "Not set" },
//                                modifier = Modifier.weight(1f)
//                            )
//
//                            // Display Only - Last Name
//                            ProfileFieldDisplay(
//                                label = "Last Name",
//                                value = lastName.ifEmpty { "Not set" },
//                                modifier = Modifier.weight(1f)
//                            )
//                        }
//                    }
//
//                    // Username
//                    if (isEditing) {
//                        OutlinedTextField(
//                            value = username,
//                            onValueChange = { username = it },
//                            label = { Text("Username") },
//                            singleLine = true,
//                            modifier = Modifier.fillMaxWidth(),
//                            shape = RoundedCornerShape(28.dp),
//                            colors = OutlinedTextFieldDefaults.colors(
//                                focusedBorderColor = RrsOrangeDark,
//                                unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
//                                focusedContainerColor = Color.White,
//                                unfocusedContainerColor = Color.White,
//                                cursorColor = RrsOrangeDark,
//                                focusedTextColor = RrsGray900,
//                                unfocusedTextColor = RrsGray900,
//                                focusedLabelColor = RrsOrangeDark
//                            ),
//                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
//                        )
//                    } else {
//                        ProfileFieldDisplay(
//                            label = "Username",
//                            value = username.ifEmpty { "Not set" },
//                            modifier = Modifier.fillMaxWidth()
//                        )
//                    }
//
//                    // Email
//                    if (isEditing) {
//                        OutlinedTextField(
//                            value = email,
//                            onValueChange = { email = it },
//                            label = { Text("Email") },
//                            singleLine = true,
//                            modifier = Modifier.fillMaxWidth(),
//                            shape = RoundedCornerShape(28.dp),
//                            colors = OutlinedTextFieldDefaults.colors(
//                                focusedBorderColor = RrsOrangeDark,
//                                unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
//                                focusedContainerColor = Color.White,
//                                unfocusedContainerColor = Color.White,
//                                cursorColor = RrsOrangeDark,
//                                focusedTextColor = RrsGray900,
//                                unfocusedTextColor = RrsGray900,
//                                focusedLabelColor = RrsOrangeDark
//                            ),
//                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
//                        )
//                    } else {
//                        ProfileFieldDisplay(
//                            label = "Email",
//                            value = email.ifEmpty { "Not set" },
//                            modifier = Modifier.fillMaxWidth()
//                        )
//                    }
//
//                    // Phone Number
//                    if (isEditing) {
//                        OutlinedTextField(
//                            value = phoneNumber,
//                            onValueChange = { phoneNumber = it },
//                            label = { Text("Phone Number") },
//                            singleLine = true,
//                            modifier = Modifier.fillMaxWidth(),
//                            shape = RoundedCornerShape(28.dp),
//                            colors = OutlinedTextFieldDefaults.colors(
//                                focusedBorderColor = RrsOrangeDark,
//                                unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
//                                focusedContainerColor = Color.White,
//                                unfocusedContainerColor = Color.White,
//                                cursorColor = RrsOrangeDark,
//                                focusedTextColor = RrsGray900,
//                                unfocusedTextColor = RrsGray900,
//                                focusedLabelColor = RrsOrangeDark
//                            ),
//                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
//                        )
//                    } else {
//                        ProfileFieldDisplay(
//                            label = "Phone Number",
//                            value = phoneNumber.ifEmpty { "Not set" },
//                            modifier = Modifier.fillMaxWidth()
//                        )
//                    }
//
//                    // Password
//                    if (isEditing) {
//                        OutlinedTextField(
//                            value = password,
//                            onValueChange = { password = it },
//                            label = { Text("Password") },
//                            singleLine = true,
//                            shape = RoundedCornerShape(28.dp),
//                            modifier = Modifier.fillMaxWidth(),
//                            colors = OutlinedTextFieldDefaults.colors(
//                                focusedBorderColor = RrsOrangeDark,
//                                unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
//                                focusedContainerColor = Color.White,
//                                unfocusedContainerColor = Color.White,
//                                cursorColor = RrsOrangeDark,
//                                focusedTextColor = RrsGray900,
//                                unfocusedTextColor = RrsGray900,
//                            ),
//                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
//                            trailingIcon = {
//                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
//                                    Icon(
//                                        painter = if (passwordVisible)
//                                            painterResource(R.drawable.ic_launcher_foreground)
//                                        else
//                                            painterResource(R.drawable.ic_launcher_background),
//                                        contentDescription = if (passwordVisible) "Hide password" else "Show password",
//                                        tint = RrsOrangeDark
//                                    )
//                                }
//                            },
//                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
//                            keyboardActions = KeyboardActions(onDone = {
//                                if (isFormValid) onSave(
//                                    ProfileState(
//                                        firstName = firstName,
//                                        lastName = lastName,
//                                        username = username,
//                                        email = email,
//                                        phoneNumber = phoneNumber,
//                                        password = password
//                                    )
//                                )
//                            })
//                        )
//                    } else {
//                        ProfileFieldDisplay(
//                            label = "Password",
//                            value = "********",
//                            modifier = Modifier.fillMaxWidth()
//                        )
//                    }
//                }
//
//                // Save Button (only visible when editing)
//                if (isEditing) {
//                    Column(modifier = Modifier.fillMaxWidth()) {
//                        Button(
//                            onClick = {
//                                onSave(
//                                    ProfileState(
//                                        firstName = firstName,
//                                        lastName = lastName,
//                                        username = username,
//                                        email = email,
//                                        phoneNumber = phoneNumber,
//                                        password = password
//                                    )
//                                )
//                                isEditing = false
//                            },
//                            enabled = isFormValid,
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .height(56.dp),
//                            shape = RoundedCornerShape(28.dp),
//                            colors = ButtonDefaults.buttonColors(
//                                containerColor = if (isFormValid) RrsOrange else RrsOrange.copy(alpha = 0.5f)
//                            )
//                        ) {
//                            Text(text = "Save Changes", color = Color.White, fontWeight = FontWeight.SemiBold)
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//
//@Preview(showSystemUi = true)
//@Composable
//private fun ProfileScreenPreview() {
//    RRSTheme {
//        ProfileScreen(
//            profileState = ProfileState(
//                firstName = "John",
//                lastName = "Doe",
//                username = "johndoe",
//                email = "john.doe@example.com",
//                phoneNumber = "+1234567890",
//                password = "********"
//            ),
//            onSave = {},
//            onImageChange = {}
//        )
//    }
//}
//
//@Preview(showSystemUi = true)
//@Composable
//private fun ProfileScreenEditingPreview() {
//    RRSTheme {
//        ProfileScreen(
//            profileState = ProfileState(
//                firstName = "John",
//                lastName = "Doe",
//                username = "johndoe",
//                email = "john.doe@example.com",
//                phoneNumber = "+1234567890",
//                password = "********"
//            ),
//            onSave = {},
//            onImageChange = {}
//        )
//    }
//}


