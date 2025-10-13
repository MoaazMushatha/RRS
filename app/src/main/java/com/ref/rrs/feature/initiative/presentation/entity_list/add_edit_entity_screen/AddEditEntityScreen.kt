package com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.components.BeneficiarySpecificUI
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.components.VolunteerSpecificUI
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

@SuppressLint("UnrememberedMutableState")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditEntityScreen(
    entityType: EntityType,
    item: Entity?,
    onPickPhoto: () -> Unit,
    onSave: (Entity) -> Unit,
    onDelete: (Entity) -> Unit,
    onBack: () -> Unit
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    // -- fields used by all entity types
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var phoneAlt by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var photoRes by remember { mutableStateOf<Int?>(null) }

    // -- beneficiary-specific
    var address by remember { mutableStateOf("") }
    var noOfPeople by remember { mutableIntStateOf(0) }
    var delivered by remember { mutableStateOf(false) }
    var deliveredAt by remember { mutableLongStateOf(0L) } // 0 = none

    // -- volunteer-specific
    var role by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var assignedMissions by remember { mutableStateOf(listOf<String>()) }
    var missionInput by remember { mutableStateOf("") }

    // -- photographer-specific
    var attachments by remember { mutableStateOf(listOf<String>()) }
    var photographerStatus by remember { mutableStateOf("") }

    val isEditMode = item != null

    LaunchedEffect(Unit) {
        when (entityType) {
            EntityType.BENEFICIARY -> (item as? Entity.Beneficiary)?.let {
                name = it.name
                phone = it.phone
                phoneAlt = it.phoneAlt ?: ""
                address = it.address
                delivered = it.delivered
                deliveredAt = if (it.delivered) it.deliveredAt else 0L
                notes = it.notes ?: ""
                photoRes = it.image
            }

            EntityType.VOLUNTEER -> (item as? Entity.Volunteer)?.let {
                name = it.name
                role = it.role
                phone = it.phone
                phoneAlt = it.phoneAlt ?: ""
                status = it.status
                assignedMissions = it.assignedMissions
                notes = it.notes ?: ""
                photoRes = it.image
            }

            EntityType.PHOTOGRAPHER -> (item as? Entity.Photographer)?.let {
                name = it.name
                phone = it.phone
                phoneAlt = it.phoneAlt ?: ""
                photographerStatus = it.status
                attachments = it.attachments
                notes = it.notes ?: ""
                photoRes = it.image
            }
        }
    }

    // validation rules
    val saveEnabled by derivedStateOf {
        name.trim().isNotEmpty() &&
                when (entityType) {
                    EntityType.BENEFICIARY -> address.trim().isNotEmpty()
                    EntityType.VOLUNTEER -> role.trim().isNotEmpty() && phone.trim().isNotEmpty()
                    EntityType.PHOTOGRAPHER -> phone.trim().isNotEmpty()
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
                        text = if (isEditMode) "Edit ${entityType.displayName}" else "New ${entityType.displayName}",
                        style = MaterialTheme.typography.headlineMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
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
                        .clickable(role = Role.Button) { onPickPhoto() },
                    contentAlignment = Alignment.Center
                ) {
                    if (photoRes != null) {
                        Image(
                            painter = painterResource(photoRes!!),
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
                                value = name,
                                onValueChange = { name = it },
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
                                value = phone,
                                onValueChange = { phone = it },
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
                                value = phoneAlt,
                                onValueChange = { phoneAlt = it },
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
                                        address = address,
                                        onAddressChange = { address = it },
                                        noOfPeople = noOfPeople,
                                        onNoOfPeopleChange = { noOfPeople = it },
                                        delivered = delivered,
                                        onDeliveredChange = { delivered = it },
                                        deliveredAt = deliveredAt,
                                        onDeliveredAtChange = { deliveredAt = it }
                                    )
                                }

                                EntityType.VOLUNTEER -> {
                                    VolunteerSpecificUI(
                                        role = role,
                                        onRoleChange = { role = it },
                                        missionInput = missionInput,
                                        onMissionInputChange = { missionInput = it },
                                        assignedMissions = assignedMissions,
                                        onAssignedMissionsChange = { assignedMissions = it }
                                    )
                                }

                                EntityType.PHOTOGRAPHER -> {
                                    Spacer(modifier = Modifier)
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            OutlinedTextField(
                                value = notes,
                                onValueChange = { notes = it },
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
                                if (isEditMode) {
                                    OutlinedButton(
                                        onClick = { onDelete(item) },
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
                                            delivered,
                                            deliveredAt,
                                            item,
                                            name,
                                            phone,
                                            phoneAlt,
                                            address,
                                            noOfPeople,
                                            notes,
                                            photoRes,
                                            onSave,
                                            role,
                                            status,
                                            assignedMissions,
                                            photographerStatus,
                                            attachments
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
                                        if (isEditMode) "Update" else "Create",
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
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
    photoRes: Int?,
    onSave: (Entity) -> Unit,
    role: String,
    status: String,
    assignedMissions: List<String>,
    photographerStatus: String,
    attachments: List<String>
) {
    when (entityType) {
        EntityType.BENEFICIARY -> {
            val timestamp =
                if (delivered) (if (deliveredAt == 0L) System.currentTimeMillis() else deliveredAt) else 0L
            val result = Entity.Beneficiary(
                id = (item as? Entity.Beneficiary)?.id
                    ?: "new-${System.currentTimeMillis()}",
                name = name.trim(),
                phone = phone.trim(),
                phoneAlt = phoneAlt.trim().ifEmpty { null },
                address = address.trim(),
                noOfPeople = noOfPeople,
                delivered = delivered,
                deliveredAt = timestamp,
                notes = notes.trim().ifEmpty { null },
                image = photoRes
            )
            onSave(result)
        }

        EntityType.VOLUNTEER -> {
            val result = Entity.Volunteer(
                id = (item as? Entity.Volunteer)?.id
                    ?: "new-${System.currentTimeMillis()}",
                name = name.trim(),
                role = role.trim(),
                phone = phone.trim(),
                phoneAlt = phoneAlt.trim().ifEmpty { null },
                status = status.trim(),
                assignedMissions = assignedMissions,
                notes = notes.trim().ifEmpty { null },
                image = photoRes
            )
            onSave(result)
        }

        EntityType.PHOTOGRAPHER -> {
            val result = Entity.Photographer(
                id = (item as? Entity.Photographer)?.id
                    ?: "new-${System.currentTimeMillis()}",
                name = name.trim(),
                phone = phone.trim(),
                phoneAlt = phoneAlt.trim().ifEmpty { null },
                status = photographerStatus.trim(),
                attachments = attachments,
                notes = notes.trim().ifEmpty { null },
                image = photoRes
            )
            onSave(result)
        }
    }
}

enum class EntityType(val displayName: String) {
    BENEFICIARY("Beneficiary"),
    VOLUNTEER("Volunteer"),
    PHOTOGRAPHER("Photographer")
}

/* ----------------- Previews ----------------- */

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddBeneficiary() {
    AddEditEntityScreen(
        entityType = EntityType.BENEFICIARY,
        /*item = Entity.Beneficiary(
            id = "b1",
            name = "Ahmad Ibrahim",
            phone = "0591234567",
            phoneAlt = null,
            address = "Al Zawya St.",
            delivered = false,
            deliveredAt = 0L,
            notes = "Elderly needs help",
            image = R.drawable.reach_logo
        ),*/
        item = null,
        onPickPhoto = {},
        onDelete = {},
        onBack = {},
        onSave = {}
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddVolunteer() {
    AddEditEntityScreen(
        entityType = EntityType.VOLUNTEER,
        item = Entity.Volunteer(
            id = "v1",
            name = "Aisha",
            role = "Team Lead",
            phone = "059111222",
            phoneAlt = null,
            status = "On duty",
            assignedMissions = listOf("m1", "m2"),
            notes = "Prefers mornings",
            image = R.drawable.reach_logo
        ),
//        item = null,
        onPickPhoto = {},
        onSave = {},
        onDelete = {},
        onBack = {}
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddPhotographer() {
    AddEditEntityScreen(
        entityType = EntityType.PHOTOGRAPHER,
        /*item = Entity.Photographer(
            id = "p1",
            name = "Samar",
            phone = "059999888",
            phoneAlt = null,
            status = "Assigned",
            attachments = listOf(),
            notes = null,
            image = R.drawable.reach_logo
        ),*/
        item = null,
        onPickPhoto = {},
        onSave = {},
        onDelete = {},
        onBack = {}
    )
}