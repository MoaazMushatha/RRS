package com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen

import android.net.Uri

data class AddEditEntityScreenState(
    val isEditMode: Boolean = false,
    val loading: Boolean = false,
    // entity general fields
    val name: String = "",
    val phone: String = "",
    val phoneAlt: String = "",
    val notes: String = "",
    val imageUrl: String = "",
    val imageUri: Uri? = null,
    // beneficiary-specific fields
    val address: String = "",
    val noOfPeople: Int = 0,
    val delivered: Boolean = false,
    val deliveredAt: Long = 0L,
    // volunteer-specific fields
    val role: String = "",
    val assignedMissions: List<String> = emptyList(),
    val missionInput: String = ""
)