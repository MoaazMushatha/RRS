package com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen

import android.net.Uri
import com.ref.rrs.feature.initiative.domain.model.Entity

sealed interface AddEditEntityScreenAction {

    data class OnEditModeStateChange(val isEditMode: Boolean) : AddEditEntityScreenAction

    data class OnNameChange(val name: String) : AddEditEntityScreenAction

    data class OnPhoneChange(val phone: String) : AddEditEntityScreenAction

    data class OnPhoneAltChange(val phoneAlt: String) : AddEditEntityScreenAction

    data class OnNotesChange(val notes: String) : AddEditEntityScreenAction

    data class OnImageUrlChange(val imageUrl: String) : AddEditEntityScreenAction

    data class OnImageUriChange(val uri: Uri) : AddEditEntityScreenAction

    data class OnBeneficiarySpecificDataChange(
        val address: String,
        val noOfPeople: Int,
        val delivered: Boolean,
        val deliveredAt: Long
    ) : AddEditEntityScreenAction

    data class OnVolunteerSpecificDataChange(
        val role: String,
        val assignedMissions: List<String>
    ) : AddEditEntityScreenAction

    data class OnMissionInputChange(val missionInput: String) : AddEditEntityScreenAction

    data class OnPhotographerSaved(
        val initiativeId: String,
        val photographer: Entity.Photographer
    ) : AddEditEntityScreenAction

    data class OnPhotographerDeleted(
        val initiativeId: String,
        val photographerId: String
    ) : AddEditEntityScreenAction

    data class OnBeneficiarySaved(
        val initiativeId: String,
        val beneficiary: Entity.Beneficiary
    ) : AddEditEntityScreenAction

    data class OnBeneficiaryDeleted(
        val initiativeId: String,
        val beneficiaryId: String
    ) : AddEditEntityScreenAction

    data class OnVolunteerSaved(
        val initiativeId: String,
        val volunteer: Entity.Volunteer
    ) : AddEditEntityScreenAction

    data class OnVolunteerDeleted(
        val initiativeId: String,
        val volunteerId: String
    ) : AddEditEntityScreenAction
}