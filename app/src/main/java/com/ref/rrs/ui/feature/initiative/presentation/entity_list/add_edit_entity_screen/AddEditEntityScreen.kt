package com.ref.rrs.ui.feature.initiative.presentation.entity_list.add_edit_entity_screen

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.Context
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.Beneficiary
import com.ref.rrs.ui.feature.initiative.domain.model.Photographer
import com.ref.rrs.ui.feature.initiative.domain.model.Volunteer
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

private val AVATAR_SIZE = 96.dp

@SuppressLint("UnrememberedMutableState")
@Composable
fun AddEditEntityScreen(
    entityType: EntityType,
    initialBeneficiary: Beneficiary?,
    initialVolunteer: Volunteer?,
    initialPhotographer: Photographer?,
    onPickPhoto: () -> Unit,
    onSaveBeneficiary: (Beneficiary) -> Unit,
    onSaveVolunteer: (Volunteer) -> Unit,
    onSavePhotographer: (Photographer) -> Unit,
    onDelete: (() -> Unit)?,
    onBack: () -> Unit
) {
    // -- fields used by all entity types
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var phoneAlt by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var photoRes by remember { mutableStateOf<Int?>(null) }

    // -- beneficiary-specific
    var address by remember { mutableStateOf("") }
    var delivered by remember { mutableStateOf(false) }
    var deliveredAt by remember { mutableLongStateOf(0L) } // 0 = none

    // -- volunteer-specific
    var role by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var assignedMissions by remember { mutableStateOf(listOf<String>()) }
    var missionInput by remember { mutableStateOf("") }

    // -- photographer-specific
    var attachments by remember { mutableStateOf(listOf<String>()) }
    var attachmentInput by remember { mutableStateOf("") }
    var photographerStatus by remember { mutableStateOf("") }

    val context = LocalContext.current
    val sdf = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }

    // populate initial values
    val isEditMode = when (entityType) {
        EntityType.BENEFICIARY -> initialBeneficiary != null
        EntityType.VOLUNTEER -> initialVolunteer != null
        EntityType.PHOTOGRAPHER -> initialPhotographer != null
    }

    LaunchedEffect(Unit) {
        when (entityType) {
            EntityType.BENEFICIARY -> initialBeneficiary?.let {
                name = it.name
                phone = it.phone
                phoneAlt = it.altPhone ?: ""
                address = it.address
                delivered = it.delivered
                deliveredAt = if (it.delivered) it.deliveredAt else 0L
                notes = it.notes ?: ""
                photoRes = it.image
            }

            EntityType.VOLUNTEER -> initialVolunteer?.let {
                name = it.name
                role = it.role
                phone = it.phone
                phoneAlt = it.phoneAlt ?: ""
                status = it.status
                assignedMissions = it.assignedMissions
                notes = it.notes ?: ""
                photoRes = it.image
            }

            EntityType.PHOTOGRAPHER -> initialPhotographer?.let {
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

    fun showDatePicker(
        context: Context,
        initialMillis: Long = System.currentTimeMillis(),
        onDateSelected: (Long) -> Unit
    ) {
        val cal = Calendar.getInstance().apply {
            timeInMillis = if (initialMillis > 0L) initialMillis else System.currentTimeMillis()
        }
        val dpd = DatePickerDialog(context, { _, y, m, d ->
            val c = Calendar.getInstance()
            c.set(y, m, d, 0, 0, 0)
            onDateSelected(c.timeInMillis)
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH))
        dpd.show()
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

    val scrollState = rememberScrollState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color(0xFFF6F2EC),
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                .verticalScroll(scrollState)
        ) {
            // header
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(RrsOrange, RrsOrange.copy(alpha = 0.9f)),
                            start = Offset.Zero,
                            end = Offset.Infinite
                        )
                    )
                    .padding(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                painter = painterResource(R.drawable.ic_arrow_backward),
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isEditMode) "Edit ${entityType.displayName}" else "New ${entityType.displayName}",
                            color = Color.White,
                            style = MaterialTheme.typography.headlineSmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    // photo preview / pick
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        modifier = Modifier.size(AVATAR_SIZE)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            if (photoRes != null) {
                                Image(
                                    painter = painterResource(photoRes!!),
                                    contentDescription = "avatar",
                                    modifier = Modifier
                                        .size(AVATAR_SIZE - 12.dp)
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.clickable(role = Role.Button) { onPickPhoto() }) {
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
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // body
            Card(
                modifier = Modifier.fillMaxSize(),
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
                            ),
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // entity-specific fields
                        when (entityType) {
                            EntityType.BENEFICIARY -> {
                                OutlinedTextField(
                                    value = address,
                                    onValueChange = { address = it },
                                    label = { Text("Address") },
                                    singleLine = false,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(96.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                    ),
                                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Text)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(
                                        checked = delivered,
                                        onCheckedChange = { delivered = it },
                                        colors = CheckboxDefaults.colors(checkedColor = RrsOrange)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Delivered", color = RrsGray700)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    if (delivered) {
                                        val dateText =
                                            if (deliveredAt == 0L) "Pick date" else sdf.format(
                                                deliveredAt
                                            )
                                        OutlinedButton(
                                            onClick = {
                                                showDatePicker(
                                                    context,
                                                    deliveredAt
                                                ) { deliveredAt = it }
                                            },
                                            shape = RoundedCornerShape(20.dp)
                                        ) {
                                            Text(dateText)
                                        }
                                    }
                                }
                            }

                            EntityType.VOLUNTEER -> {
                                OutlinedTextField(
                                    value = role,
                                    onValueChange = { role = it },
                                    label = { Text("Role (Driver / Team Lead)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(28.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                    )
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = status,
                                    onValueChange = { status = it },
                                    label = { Text("Status (On duty / Ready)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(28.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                    )
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                // assigned missions row: input + add + list
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedTextField(
                                        value = missionInput,
                                        onValueChange = { missionInput = it },
                                        label = { Text("Assign a new mission") },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(20.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = RrsOrangeDark,
                                            unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f)
                                        )
                                    )
                                    Button(
                                        onClick = {
                                            val trimmed = missionInput.trim()
                                            if (trimmed.isNotEmpty()) {
                                                assignedMissions = assignedMissions + trimmed
                                                missionInput = ""
                                            }
                                        },
                                        shape = RoundedCornerShape(20.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                                    ) {
                                        Text("Add")
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                if (assignedMissions.isNotEmpty()) {
                                    LazyRow(
                                        contentPadding = PaddingValues(
                                            vertical = 8.dp,
                                            horizontal = 4.dp
                                        )
                                    ) {
                                        itemsIndexed(assignedMissions) { idx, m ->
                                            OutlinedButton(
                                                onClick = {
                                                    assignedMissions = assignedMissions - m
                                                },
                                                modifier = Modifier.padding(end = 8.dp),
                                                shape = RoundedCornerShape(20.dp),
                                                border = BorderStroke(1.dp, RrsOrange)
                                            ) {
                                                Text(m, color = RrsOrange)
                                            }
                                        }
                                    }
                                }
                            }

                            EntityType.PHOTOGRAPHER -> {
                                OutlinedTextField(
                                    value = photographerStatus,
                                    onValueChange = { photographerStatus = it },
                                    label = { Text("Status (Assigned / Pending)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(28.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = RrsOrangeDark,
                                        unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White,
                                    )
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedTextField(
                                        value = attachmentInput,
                                        onValueChange = { attachmentInput = it },
                                        label = { Text("Enter attachment link") },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(20.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = RrsOrangeDark,
                                            unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f)
                                        )
                                    )
                                    Button(
                                        onClick = {
                                            val t = attachmentInput.trim()
                                            if (t.isNotEmpty()) {
                                                attachments = attachments + t
                                                attachmentInput = ""
                                            }
                                        },
                                        shape = RoundedCornerShape(20.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                                    ) {
                                        Text("Add")
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                if (attachments.isNotEmpty()) {
                                    LazyRow(
                                        contentPadding = PaddingValues(
                                            vertical = 8.dp,
                                            horizontal = 4.dp
                                        )
                                    ) {
                                        itemsIndexed(attachments) { idx, a ->
                                            OutlinedButton(
                                                onClick = {
                                                    attachments = attachments - a
                                                },
                                                modifier = Modifier.padding(end = 8.dp),
                                                shape = RoundedCornerShape(12.dp),
                                                border = BorderStroke(1.dp, Color.LightGray)
                                            ) {
                                                Text(a, color = RrsGray900)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // common notes
                        OutlinedTextField(
                            value = notes,
                            onValueChange = { notes = it },
                            label = { Text("Notes (optional)") },
                            singleLine = false,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(96.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = RrsOrangeDark,
                                unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                            ),
                            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Text)
                        )
                    }

                    // bottom actions: delete + save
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
                            if (isEditMode && onDelete != null) {
                                OutlinedButton(
                                    onClick = { onDelete.invoke() },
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
                                    when (entityType) {
                                        EntityType.BENEFICIARY -> {
                                            val timestamp =
                                                if (delivered) (if (deliveredAt == 0L) System.currentTimeMillis() else deliveredAt) else 0L
                                            val result = Beneficiary(
                                                id = initialBeneficiary?.id
                                                    ?: "new-${System.currentTimeMillis()}",
                                                name = name.trim(),
                                                phone = phone.trim(),
                                                altPhone = phoneAlt.trim().ifEmpty { null },
                                                address = address.trim(),
                                                delivered = delivered,
                                                deliveredAt = timestamp,
                                                notes = notes.trim().ifEmpty { null },
                                                image = photoRes
                                            )
                                            onSaveBeneficiary(result)
                                        }

                                        EntityType.VOLUNTEER -> {
                                            val result = Volunteer(
                                                id = initialVolunteer?.id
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
                                            onSaveVolunteer(result)
                                        }

                                        EntityType.PHOTOGRAPHER -> {
                                            val result = Photographer(
                                                id = initialPhotographer?.id
                                                    ?: "new-${System.currentTimeMillis()}",
                                                name = name.trim(),
                                                phone = phone.trim(),
                                                phoneAlt = phoneAlt.trim().ifEmpty { null },
                                                status = photographerStatus.trim(),
                                                attachments = attachments,
                                                notes = notes.trim().ifEmpty { null },
                                                image = photoRes
                                            )
                                            onSavePhotographer(result)
                                        }
                                    }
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
                                Text(if (isEditMode) "Update" else "Create", color = Color.White)
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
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
        initialBeneficiary = Beneficiary(
            id = "b1",
            name = "Ahmad Ibrahim",
            phone = "0591234567",
            altPhone = null,
            address = "Al Zawya St.",
            delivered = false,
            deliveredAt = 0L,
            notes = "Elderly needs help",
            image = R.drawable.reach_logo
        ),
        onPickPhoto = {},
        onSaveBeneficiary = {},
        onDelete = {},
        onBack = {},
        initialVolunteer = null,
        initialPhotographer = null,
        onSaveVolunteer = {},
        onSavePhotographer = {}
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddVolunteer() {
    AddEditEntityScreen(
        entityType = EntityType.VOLUNTEER,
        initialVolunteer = Volunteer(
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
        onPickPhoto = {},
        onSaveVolunteer = {},
        onDelete = {},
        onBack = {},
        initialPhotographer = null,
        initialBeneficiary = null,
        onSavePhotographer = {},
        onSaveBeneficiary = {}
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAddPhotographer() {
    AddEditEntityScreen(
        entityType = EntityType.PHOTOGRAPHER,
        initialPhotographer = Photographer(
            id = "p1",
            name = "Samar",
            phone = "059999888",
            phoneAlt = null,
            status = "Assigned",
            attachments = listOf(),
            notes = null,
            image = R.drawable.reach_logo
        ),
        onPickPhoto = {},
        onSavePhotographer = {},
        onDelete = {},
        onBack = {},
        initialVolunteer = null,
        onSaveVolunteer = {},
        initialBeneficiary = null,
        onSaveBeneficiary = {}
    )
}