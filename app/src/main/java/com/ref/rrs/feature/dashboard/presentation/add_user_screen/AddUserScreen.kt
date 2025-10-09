package com.ref.rrs.feature.dashboard.presentation.add_user_screen


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ref.rrs.feature.dashboard.presentation.add_user_screen.components.UserForm

import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.launch


@Composable
fun AddUserScreen(
    modifier: Modifier = Modifier,
    onUserAdded: () -> Unit = {},
    bottomNavigation: @Composable () -> Unit = {},
    viewModel: AddUserViewModel = hiltViewModel()
) {

    val userState by viewModel.userState.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()



    val isFormValid = remember(userState) {
        viewModel.isFormValid(userState)
    }

    LaunchedEffect(errorMessage) {
        errorMessage?.let { message ->
            scope.launch {
                snackbarHostState.showSnackbar(message)
                viewModel.clearError()
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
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

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Create New User",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = RrsGray900
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Fill in the user information below",
                            fontSize = 14.sp,
                            color = RrsGray700,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))


                    UserForm(
                        userState = userState,
                        onFullNameChange = viewModel::updateFullName,
                        onRoleChange = viewModel::updateRole,
                        onAddressChange = viewModel::updateAddress,
                        onPhoneChange = viewModel::updatePhone,
                        onPhoneAltChange = viewModel::updatePhoneAlt,
                        onEmailChange = viewModel::updateEmail,
                        onPasswordChange = viewModel::updatePassword,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(color = RrsOrange)
                        } else {
                            Button(
                                onClick = {
                                    viewModel.addUser(
                                        onSuccess = onUserAdded,
                                        onError = { message ->
                                            scope.launch {
                                                snackbarHostState.showSnackbar(message)
                                            }
                                        }
                                    )
                                },
                                enabled = isFormValid,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                shape = RoundedCornerShape(28.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = RrsOrange,
                                    disabledContainerColor = RrsOrange.copy(alpha = 0.5f)
                                )
                            ) {
                                Text(
                                    text = "Create User",
                                    color = Color.White,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(showSystemUi = true)
@Composable
private fun AddUserScreenPreview() {
    RRSTheme {
        AddUserScreen(
            onUserAdded = {},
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