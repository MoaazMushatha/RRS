package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.create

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
import androidx.compose.runtime.derivedStateOf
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
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.components.InitiativeForm
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.launch


@Composable
fun CreateInitiativeScreen(
    modifier: Modifier = Modifier,
    onInitiativeCreated: () -> Unit = {},
    bottomNavigation: @Composable () -> Unit = {},
    viewModel: CreateInitiativeViewModel = hiltViewModel(),
) {

    val initiativeState by viewModel.initiativeState.collectAsState()
    val coordinators by viewModel.coordinators.collectAsState()
    val executors by viewModel.executors.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val successMessage by viewModel.successMessage.collectAsState()


    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val isFormValid by remember {
        derivedStateOf { viewModel.isFormValid(initiativeState) }

    }


    val titleText = if (viewModel.isEditMode) "Edit Initiative" else "Create New Initiative"
    val descText =
        if (viewModel.isEditMode) "Update the initiative information below" else "Fill in the initiative information below"

    val buttonText = if (viewModel.isEditMode) "Save Changes" else "Create Initiative"




    LaunchedEffect(errorMessage) {
        errorMessage?.let { message ->
            scope.launch {
                snackbarHostState.showSnackbar(message)
                viewModel.clearMessages()
            }
        }
    }

    LaunchedEffect(successMessage) {
        successMessage?.let { message ->
            scope.launch {
                snackbarHostState.showSnackbar(message)
                viewModel.clearMessages()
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
                        .clip(androidx.compose.foundation.shape.CircleShape)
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
                            text = titleText,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = RrsGray900
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = descText,
                            fontSize = 14.sp,
                            color = RrsGray700,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))


                    InitiativeForm(
                        initiativeState = initiativeState,
                        coordinators = coordinators,
                        executors = executors,
                        onTitleChange = viewModel::updateTitle,
                        onDescriptionChange = viewModel::updateDescription,
                        onCategoryChange = viewModel::updateCategory,
                        onStartDateChange = viewModel::updateStartDate,
                        onEndDateChange = viewModel::updateEndDate,
                        onCoordinatorChange = viewModel::updateCoordinator,
                        onExecutorChange = viewModel::updateExecutor,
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
                                    viewModel.saveInitiative(
                                        onSuccess = onInitiativeCreated,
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
                                shape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = RrsOrange,
                                    disabledContainerColor = RrsOrange.copy(alpha = 0.5f)
                                )
                            ) {
                                Text(
                                    text = buttonText,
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
private fun CreateInitiativeScreenPreview() {
    RRSTheme {
        CreateInitiativeScreen(
            onInitiativeCreated = {},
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