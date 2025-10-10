package com.ref.rrs.profile

import android.net.Uri
import android.util.Log
import android.util.Patterns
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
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
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

import com.ref.rrs.profile.components.CustomProfileHeader
import com.ref.rrs.profile.components.ProfileForm
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark


@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
    onLogout: () -> Unit = {},
    bottomNavigation: @Composable () -> Unit = {},
) {

    val state by viewModel.uiState.collectAsState()

    val isFormValid = state.user.fullName.isNotBlank() &&
            state.user.email.isNotBlank() &&
            Patterns.EMAIL_ADDRESS.matcher(state.user.email).matches()


    val pickMedia = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            viewModel.updateImageUri(uri)
        }
    }

    val onImageChange: () -> Unit = {
        pickMedia.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
    }

    LaunchedEffect(state.errorMessage) {
        if (state.errorMessage != null) {
            Log.e("ProfileScreen", "Error: ${state.errorMessage}")
             viewModel.clearError()
        }
    }

    LaunchedEffect(state.saveSuccess) {
        if (state.saveSuccess) {
            Log.d("ProfileScreen", "Profile saved successfully!")
            viewModel.clearError()
        }
    }


    Scaffold(
        bottomBar = bottomNavigation,
        containerColor = Color(0xFFF6F2EC)
    ) { paddingValues ->
        Surface(modifier = modifier.fillMaxSize(), color = Color(0xFFF6F2EC)) {
            Box(modifier = Modifier.fillMaxSize()) {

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

                    CustomProfileHeader(
                        selectedImageUri = state.currentImageUri,
                        defaultImageRes = state.user.profileImageUrl,
                        isEditing = state.isEditing,
                        onEditClick = { viewModel.setEditing(true) },
                        onLogoutClick = { viewModel.logout(onLogout) },
                        onImageChange = onImageChange,
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    ProfileForm(
                        isEditing = state.isEditing,
                        fullName = state.user.fullName,
                        onFullNameChange = { viewModel.updateField("fullName", it) },
                        email = state.user.email,
                        onEmailChange = { viewModel.updateField("email", it) },
                        phoneNumber = state.user.phone,
                        onPhoneNumberChange = { viewModel.updateField("phone", it) },
                        phoneAlt = state.user.phoneAlt,
                        onPhoneAltChange = { viewModel.updateField("phoneAlt", it) },
                        address = state.user.address,
                        onAddressChange = { viewModel.updateField("address", it) },
                        isFormValid = isFormValid,
                        onSave = { viewModel.saveProfile() },
                        onCancel = {
                            viewModel.setEditing(false)
                            viewModel.resetToOriginal()
                        },
                    )
                }
            }
        }
    }
}
