package com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen

import android.annotation.SuppressLint
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.entity_list.EntityListNavHostViewModel
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.components.BeneficiarySpecificUI
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.components.VolunteerSpecificUI
import com.ref.rrs.feature.initiative.presentation.entity_list.util.EntityType
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

@SuppressLint("UnrememberedMutableState")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditEntityScreen(
    entityType: EntityType,
    onBack: (AddEditEntityScreenViewModel.UiAction.NavigateUp?) -> Unit,
    initiativeScreenViewModel: InitiativeScreenViewModel,
    sharedViewModel: EntityListNavHostViewModel,
    viewModel: AddEditEntityScreenViewModel = hiltViewModel()
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    val state by viewModel.state.collectAsStateWithLifecycle()
    val sharedState by initiativeScreenViewModel.state.collectAsStateWithLifecycle()
    val uiAction = viewModel.uiAction

    val context = LocalContext.current

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri == null) {
            Toast.makeText(context, "No picked image!", Toast.LENGTH_SHORT).show()
        } else {
            viewModel.onAction(AddEditEntityScreenAction.OnImageUriChange(uri))
        }
    }

    LaunchedEffect(Unit) {
        when (entityType) {
            EntityType.BENEFICIARY -> (sharedViewModel.entity as? Entity.Beneficiary)?.let {
                viewModel.apply {
                    onAction(AddEditEntityScreenAction.OnEditModeStateChange(true))
                    onAction(AddEditEntityScreenAction.OnNameChange(it.name))
                    onAction(AddEditEntityScreenAction.OnPhoneChange(it.phone))
                    onAction(AddEditEntityScreenAction.OnPhoneAltChange(it.phoneAlt))
                    onAction(
                        AddEditEntityScreenAction.OnBeneficiarySpecificDataChange(
                            address = it.address,
                            delivered = it.delivered,
                            deliveredAt = it.deliveredAt,
                            noOfPeople = it.noOfPeople
                        )
                    )
                    onAction(AddEditEntityScreenAction.OnNotesChange(it.notes))
                    onAction(AddEditEntityScreenAction.OnImageUrlChange(it.imageUrl))
                }
            }

            EntityType.VOLUNTEER -> (sharedViewModel.entity as? Entity.Volunteer)?.let {
                viewModel.apply {
                    onAction(AddEditEntityScreenAction.OnEditModeStateChange(true))
                    onAction(AddEditEntityScreenAction.OnNameChange(it.name))
                    onAction(AddEditEntityScreenAction.OnPhoneChange(it.phone))
                    onAction(AddEditEntityScreenAction.OnPhoneAltChange(it.phoneAlt))
                    onAction(
                        AddEditEntityScreenAction.OnVolunteerSpecificDataChange(
                            role = it.role,
                            assignedMissions = it.assignedMissions
                        )
                    )
                    onAction(AddEditEntityScreenAction.OnNotesChange(it.notes))
                    onAction(AddEditEntityScreenAction.OnImageUrlChange(it.imageUrl))
                }
            }

            EntityType.PHOTOGRAPHER -> (sharedViewModel.entity as? Entity.Photographer)?.let {
                viewModel.apply {
                    onAction(AddEditEntityScreenAction.OnEditModeStateChange(true))
                    onAction(AddEditEntityScreenAction.OnNameChange(it.name))
                    onAction(AddEditEntityScreenAction.OnPhoneChange(it.phone))
                    onAction(AddEditEntityScreenAction.OnPhoneAltChange(it.phoneAlt))
                    onAction(AddEditEntityScreenAction.OnNotesChange(it.notes))
                    onAction(AddEditEntityScreenAction.OnImageUrlChange(it.imageUrl))
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        uiAction.collect { action ->
            when (action) {
                is AddEditEntityScreenViewModel.UiAction.ShowToast -> {
                    Toast.makeText(context, action.message, Toast.LENGTH_SHORT).show()
                }

                is AddEditEntityScreenViewModel.UiAction.NavigateUp -> onBack(action)
            }
        }
    }

    // validation
    val saveEnabled by derivedStateOf {
        state.name.trim().isNotEmpty() &&
                when (entityType) {
                    EntityType.BENEFICIARY -> state.address.trim().isNotEmpty()
                    EntityType.VOLUNTEER -> state.role.trim().isNotEmpty() && state.phone.trim()
                        .isNotEmpty()

                    EntityType.PHOTOGRAPHER -> state.phone.trim().isNotEmpty()
                }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color(0xFFF6F2EC),
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (state.isEditMode) "Edit ${entityType.displayName}" else "New ${entityType.displayName}",
                        style = MaterialTheme.typography.headlineMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { onBack(null) }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_backward),
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF6F2EC),
                    titleContentColor = Color(0xFF1F2933),
                    navigationIconContentColor = Color(0xFF1F2933)
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .shadow(elevation = 8.dp, shape = CircleShape)
                            .clip(CircleShape)
                            .background(Color.White)
                            .clickable(role = Role.Button) {
                                imagePickerLauncher.launch(
                                    PickVisualMediaRequest.Builder()
                                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        .build()
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        if (state.imageUri != null) {
                            AsyncImage(
                                model = state.imageUri,
                                contentDescription = "The image",
                                modifier = Modifier
                                    .fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else if (state.imageUrl.isNotBlank()) {
                            AsyncImage(
                                model = state.imageUrl,
                                contentDescription = "The image",
                                modifier = Modifier
                                    .fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_camera),
                                    contentDescription = "pick",
                                    tint = RrsOrangeDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("Add photo", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier
                            .fillMaxSize(),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                // common inputs
                                OutlinedTextField(
                                    value = state.name,
                                    onValueChange = {
                                        viewModel.onAction(
                                            AddEditEntityScreenAction.OnNameChange(
                                                it
                                            )
                                        )
                                    },
                                    label = { Text("Name") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(28.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                        focusedLabelColor = RrsOrangeDark,
                                        unfocusedLabelColor = RrsGray700,
                                        cursorColor = RrsOrangeDark
                                    ),
                                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                OutlinedTextField(
                                    value = state.phone,
                                    onValueChange = {
                                        viewModel.onAction(
                                            AddEditEntityScreenAction.OnPhoneChange(
                                                it
                                            )
                                        )
                                    },
                                    label = { Text("Phone") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(28.dp),
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Phone,
                                        imeAction = ImeAction.Next
                                    ),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                        focusedLabelColor = RrsOrangeDark,
                                        unfocusedLabelColor = RrsGray700,
                                        cursorColor = RrsOrangeDark
                                    ),
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                OutlinedTextField(
                                    value = state.phoneAlt,
                                    onValueChange = {
                                        viewModel.onAction(
                                            AddEditEntityScreenAction.OnPhoneAltChange(
                                                it
                                            )
                                        )
                                    },
                                    label = { Text("Alt phone (optional)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(28.dp),
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Phone,
                                        imeAction = ImeAction.Next
                                    ),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                        focusedLabelColor = RrsOrangeDark,
                                        unfocusedLabelColor = RrsGray700,
                                        cursorColor = RrsOrangeDark
                                    ),
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                when (entityType) {
                                    EntityType.BENEFICIARY -> {
                                        BeneficiarySpecificUI(
                                            address = state.address,
                                            onAddressChange = {
                                                viewModel.onAction(
                                                    AddEditEntityScreenAction.OnBeneficiarySpecificDataChange(
                                                        address = it,
                                                        noOfPeople = state.noOfPeople,
                                                        delivered = state.delivered,
                                                        deliveredAt = state.deliveredAt
                                                    )
                                                )
                                            },
                                            noOfPeople = state.noOfPeople,
                                            onNoOfPeopleChange = {
                                                viewModel.onAction(
                                                    AddEditEntityScreenAction.OnBeneficiarySpecificDataChange(
                                                        address = state.address,
                                                        noOfPeople = it,
                                                        delivered = state.delivered,
                                                        deliveredAt = state.deliveredAt
                                                    )
                                                )
                                            },
                                            delivered = state.delivered,
                                            onDeliveredChange = {
                                                viewModel.onAction(
                                                    AddEditEntityScreenAction.OnBeneficiarySpecificDataChange(
                                                        address = state.address,
                                                        noOfPeople = state.noOfPeople,
                                                        delivered = it,
                                                        deliveredAt = state.deliveredAt
                                                    )
                                                )
                                            },
                                            deliveredAt = state.deliveredAt,
                                            onDeliveredAtChange = {
                                                viewModel.onAction(
                                                    AddEditEntityScreenAction.OnBeneficiarySpecificDataChange(
                                                        address = state.address,
                                                        noOfPeople = state.noOfPeople,
                                                        delivered = state.delivered,
                                                        deliveredAt = it
                                                    )
                                                )
                                            }
                                        )
                                    }

                                    EntityType.VOLUNTEER -> {
                                        VolunteerSpecificUI(
                                            role = state.role,
                                            onRoleChange = {
                                                viewModel.onAction(
                                                    AddEditEntityScreenAction.OnVolunteerSpecificDataChange(
                                                        role = it,
                                                        assignedMissions = state.assignedMissions
                                                    )
                                                )
                                            },
                                            missionInput = state.missionInput,
                                            onMissionInputChange = {
                                                viewModel.onAction(
                                                    AddEditEntityScreenAction.OnMissionInputChange(
                                                        it
                                                    )
                                                )
                                            },
                                            assignedMissions = state.assignedMissions,
                                            onAssignedMissionsChange = {
                                                viewModel.onAction(
                                                    AddEditEntityScreenAction.OnVolunteerSpecificDataChange(
                                                        role = state.role,
                                                        assignedMissions = it
                                                    )
                                                )
                                            }
                                        )
                                    }

                                    EntityType.PHOTOGRAPHER -> {
                                        Spacer(modifier = Modifier)
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                OutlinedTextField(
                                    value = state.notes,
                                    onValueChange = {
                                        viewModel.onAction(
                                            AddEditEntityScreenAction.OnNotesChange(
                                                it
                                            )
                                        )
                                    },
                                    label = { Text("Notes (optional)") },
                                    singleLine = false,
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                        focusedLabelColor = RrsOrangeDark,
                                        unfocusedLabelColor = RrsGray700,
                                        cursorColor = RrsOrangeDark
                                    ),
                                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Text)
                                )
                            }

                            Column {
                                Spacer(
                                    modifier = Modifier
                                        .height(1.dp)
                                        .background(Color(0xFFF0EFEF))
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    if (state.isEditMode) {
                                        OutlinedButton(
                                            onClick = {
                                                when (sharedViewModel.entity) {
                                                    is Entity.Beneficiary -> {
                                                        viewModel.onAction(
                                                            AddEditEntityScreenAction.OnBeneficiaryDeleted(
                                                                initiativeId = sharedState.initiative?.id!!,
                                                                beneficiaryId = sharedViewModel.entity?.id!!
                                                            )
                                                        )
                                                    }

                                                    is Entity.Photographer -> {
                                                        viewModel.onAction(
                                                            AddEditEntityScreenAction.OnPhotographerDeleted(
                                                                initiativeId = sharedState.initiative?.id!!,
                                                                photographerId = sharedViewModel.entity?.id!!
                                                            )
                                                        )
                                                    }

                                                    is Entity.Volunteer -> {
                                                        viewModel.onAction(
                                                            AddEditEntityScreenAction.OnVolunteerDeleted(
                                                                initiativeId = sharedState.initiative?.id!!,
                                                                volunteerId = sharedViewModel.entity?.id!!
                                                            )
                                                        )
                                                    }

                                                    null -> {}
                                                }
                                            },
                                            modifier = Modifier.weight(1f),
                                            shape = RoundedCornerShape(28.dp),
                                            border = BorderStroke(width = 1.dp, color = RrsOrange)
                                        ) {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_delete),
                                                contentDescription = "delete",
                                                tint = RrsOrange
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text("Delete", color = RrsOrange)
                                        }
                                    } else {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }

                                    Button(
                                        onClick = {
                                            handleOnSave(
                                                entityType,
                                                state.delivered,
                                                state.deliveredAt,
                                                sharedViewModel.entity,
                                                state.name,
                                                state.phone,
                                                state.phoneAlt,
                                                state.address,
                                                state.noOfPeople,
                                                state.notes,
                                                state.imageUrl,
                                                state.role,
                                                state.assignedMissions,
                                                onSave = {
                                                    when (it) {
                                                        is Entity.Photographer -> {
                                                            viewModel.onAction(
                                                                AddEditEntityScreenAction.OnPhotographerSaved(
                                                                    initiativeId = sharedState.initiative?.id!!,
                                                                    photographer = it
                                                                )
                                                            )
                                                        }

                                                        is Entity.Beneficiary -> {
                                                            viewModel.onAction(
                                                                AddEditEntityScreenAction.OnBeneficiarySaved(
                                                                    initiativeId = sharedState.initiative?.id!!,
                                                                    beneficiary = it
                                                                )
                                                            )
                                                        }

                                                        is Entity.Volunteer -> {
                                                            viewModel.onAction(
                                                                AddEditEntityScreenAction.OnVolunteerSaved(
                                                                    initiativeId = sharedState.initiative?.id!!,
                                                                    volunteer = it
                                                                )
                                                            )
                                                        }
                                                    }
                                                }
                                            )
                                        },
                                        enabled = saveEnabled,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(28.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                                    ) {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_save),
                                            contentDescription = "Save",
                                            tint = Color.White
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            if (state.isEditMode) "Update" else "Create",
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (state.loading) {
                CircularProgressIndicator(color = RrsOrange)
            }
        }
    }
}

private fun handleOnSave(
    entityType: EntityType,
    delivered: Boolean,
    deliveredAt: Long,
    item: Entity?,
    name: String,
    phone: String,
    phoneAlt: String,
    address: String,
    noOfPeople: Int,
    notes: String,
    imageUrl: String,
    role: String,
    assignedMissions: List<String>,
    onSave: (Entity) -> Unit
) {
    val result = when (entityType) {
        EntityType.BENEFICIARY -> {
            val timestamp =
                if (delivered) (if (deliveredAt == 0L) System.currentTimeMillis() else deliveredAt) else 0L
            Entity.Beneficiary(
                id = (item as? Entity.Beneficiary)?.id ?: "",
                name = name.trim(),
                phone = phone.trim(),
                phoneAlt = phoneAlt.trim(),
                address = address.trim(),
                noOfPeople = noOfPeople,
                delivered = delivered,
                deliveredAt = timestamp,
                notes = notes.trim(),
                imageUrl = imageUrl
            )
        }

        EntityType.VOLUNTEER -> {
            Entity.Volunteer(
                id = (item as? Entity.Volunteer)?.id ?: "",
                name = name.trim(),
                role = role.trim(),
                phone = phone.trim(),
                phoneAlt = phoneAlt.trim(),
                assignedMissions = assignedMissions,
                notes = notes.trim(),
                imageUrl = imageUrl
            )
        }

        EntityType.PHOTOGRAPHER -> {
            Entity.Photographer(
                id = (item as? Entity.Photographer)?.id ?: "",
                name = name.trim(),
                phone = phone.trim(),
                phoneAlt = phoneAlt.trim(),
                notes = notes.trim(),
                imageUrl = imageUrl
            )
        }
    }
    onSave(result)
}

/* ----------------- Previews ----------------- */

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddBeneficiary() {
    AddEditEntityScreen(
        entityType = EntityType.BENEFICIARY,
        onBack = {},
        initiativeScreenViewModel = hiltViewModel(),
        sharedViewModel = viewModel()
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddVolunteer() {
    AddEditEntityScreen(
        entityType = EntityType.VOLUNTEER,
        onBack = {},
        initiativeScreenViewModel = hiltViewModel(),
        sharedViewModel = viewModel()
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddPhotographer() {
    AddEditEntityScreen(
        entityType = EntityType.PHOTOGRAPHER,
        onBack = {},
        initiativeScreenViewModel = hiltViewModel(),
        sharedViewModel = viewModel()
    )
}