package com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.AddEditEntityScreenViewModel.UiAction.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditEntityScreenViewModel @Inject constructor(
    private val repository: InitiativeRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddEditEntityScreenState())
    val state = _state.asStateFlow()

    private val _uiAction = MutableSharedFlow<UiAction>()
    val uiAction = _uiAction.asSharedFlow()

    private var job: Job? = null

    fun onAction(action: AddEditEntityScreenAction) {
        when (action) {
            is AddEditEntityScreenAction.OnEditModeStateChange -> {
                _state.update {
                    it.copy(
                        isEditMode = action.isEditMode
                    )
                }
            }

            is AddEditEntityScreenAction.OnNameChange -> {
                _state.update {
                    it.copy(
                        name = action.name
                    )
                }
            }

            is AddEditEntityScreenAction.OnPhoneChange -> {
                _state.update {
                    it.copy(
                        phone = action.phone
                    )
                }
            }

            is AddEditEntityScreenAction.OnPhoneAltChange -> {
                _state.update {
                    it.copy(
                        phoneAlt = action.phoneAlt
                    )
                }
            }

            is AddEditEntityScreenAction.OnNotesChange -> {
                _state.update {
                    it.copy(
                        notes = action.notes
                    )
                }
            }

            is AddEditEntityScreenAction.OnImageUrlChange -> {
                _state.update {
                    it.copy(
                        imageUrl = action.imageUrl
                    )
                }
            }

            is AddEditEntityScreenAction.OnImageUriChange -> {
                _state.update { it.copy(
                    imageUri = action.uri
                ) }
            }

            is AddEditEntityScreenAction.OnBeneficiarySpecificDataChange -> {
                _state.update {
                    it.copy(
                        address = action.address,
                        noOfPeople = action.noOfPeople,
                        delivered = action.delivered,
                        deliveredAt = action.deliveredAt
                    )
                }
            }

            is AddEditEntityScreenAction.OnVolunteerSpecificDataChange -> {
                _state.update {
                    it.copy(
                        role = action.role,
                        assignedMissions = action.assignedMissions
                    )
                }
            }

            is AddEditEntityScreenAction.OnMissionInputChange -> {
                _state.update {
                    it.copy(
                        missionInput = action.missionInput
                    )
                }
            }

            is AddEditEntityScreenAction.OnPhotographerSaved -> {
                if(job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    if(_state.value.imageUri != null) {
                        val url = repository.uploadPhotographerImage(uri = _state.value.imageUri!!)
                        _state.update { it.copy(
                            imageUrl = url
                        ) }
                    }

                    val photographer = action.photographer.copy(imageUrl = _state.value.imageUrl)

                    if (action.photographer.id.isBlank()) {
                        repository.addPhotographerToInitiative(
                            initiativeId = action.initiativeId,
                            photographer = photographer
                        )
                    } else {
                        repository.updatePhotographerOfInitiative(
                            initiativeId = action.initiativeId,
                            photographer = photographer
                        )
                    }
                    _state.update { it.copy(
                        loading = false
                    ) }
                    _uiAction.apply {
                        emit(ShowToast("Photographer saved!"))
                        emit(NavigateUp(photographer, NavigateUp.NavigateUpPurpose.AddEntity))
                    }

                    job = null
                }
            }

            is AddEditEntityScreenAction.OnPhotographerDeleted -> {
                if(job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    repository.deletePhotographerFromInitiative(
                        initiativeId = action.initiativeId,
                        photographerId = action.photographerId
                    )
                    _state.update { it.copy(
                        loading = true
                    ) }
                    _uiAction.apply {
                        emit(ShowToast("Photographer deleted!"))

                        val photographer = Entity.Photographer(
                            id = action.photographerId,
                            name = _state.value.name,
                            phone = _state.value.phone,
                            phoneAlt = _state.value.phoneAlt,
                            notes = _state.value.notes,
                            imageUrl = _state.value.imageUrl
                        )
                        emit(NavigateUp(photographer, NavigateUp.NavigateUpPurpose.DeleteEntity))
                    }

                    job = null
                }
            }

            is AddEditEntityScreenAction.OnBeneficiarySaved -> {
                if(job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    if(_state.value.imageUri != null) {
                        val url = repository.uploadBeneficiaryImage(uri = _state.value.imageUri!!)
                        _state.update { it.copy(
                            imageUrl = url
                        ) }
                    }

                    val beneficiary = action.beneficiary.copy(imageUrl = _state.value.imageUrl)

                    if (action.beneficiary.id.isBlank()) {
                        repository.addBeneficiaryToInitiative(
                            initiativeId = action.initiativeId,
                            beneficiary = beneficiary
                        )
                    } else {
                        repository.updateBeneficiaryOfInitiative(
                            initiativeId = action.initiativeId,
                            beneficiary = beneficiary
                        )
                    }
                    _state.update { it.copy(
                        loading = false
                    ) }
                    _uiAction.apply {
                        emit(ShowToast("Beneficiary saved!"))
                        emit(NavigateUp(beneficiary, NavigateUp.NavigateUpPurpose.AddEntity))
                    }

                    job = null
                }
            }

            is AddEditEntityScreenAction.OnBeneficiaryDeleted -> {
                if(job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    repository.deleteBeneficiaryFromInitiative(
                        initiativeId = action.initiativeId,
                        beneficiaryId = action.beneficiaryId
                    )
                    _state.update { it.copy(
                        loading = false
                    ) }
                    _uiAction.apply {
                        emit(ShowToast("Beneficiary deleted!"))

                        val beneficiary = Entity.Beneficiary(
                            id = action.beneficiaryId,
                            name = _state.value.name,
                            phone = _state.value.phone,
                            phoneAlt = _state.value.phoneAlt,
                            address = _state.value.address,
                            noOfPeople = _state.value.noOfPeople,
                            delivered = _state.value.delivered,
                            deliveredAt = _state.value.deliveredAt,
                            notes = _state.value.notes,
                            imageUrl = _state.value.imageUrl
                        )
                        emit(NavigateUp(beneficiary, NavigateUp.NavigateUpPurpose.DeleteEntity))
                    }

                    job = null
                }
            }

            is AddEditEntityScreenAction.OnVolunteerSaved -> {
                if(job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    if(_state.value.imageUri != null) {
                        val url = repository.uploadVolunteerImage(uri = _state.value.imageUri!!)
                        _state.update { it.copy(
                            imageUrl = url
                        ) }
                    }

                    val volunteer = action.volunteer.copy(imageUrl = _state.value.imageUrl)

                    if (action.volunteer.id.isBlank()) {
                        repository.addVolunteerToInitiative(
                            initiativeId = action.initiativeId,
                            volunteer = volunteer
                        )
                    } else {
                        repository.updateVolunteerOfInitiative(
                            initiativeId = action.initiativeId,
                            volunteer = volunteer
                        )
                    }
                    _state.update { it.copy(
                        loading = false
                    ) }
                    _uiAction.apply {
                        emit(ShowToast("Volunteer saved!"))
                        emit(NavigateUp(volunteer, NavigateUp.NavigateUpPurpose.AddEntity))
                    }

                    job = null
                }
            }

            is AddEditEntityScreenAction.OnVolunteerDeleted -> {
                if(job?.isActive == true) return

                job = viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    repository.deleteVolunteerFromInitiative(
                        initiativeId = action.initiativeId,
                        volunteerId = action.volunteerId
                    )
                    _state.update { it.copy(
                        loading = false
                    ) }
                    _uiAction.apply {
                        emit(ShowToast("Volunteer deleted!"))

                        val volunteer = Entity.Volunteer(
                            id = action.volunteerId,
                            name = _state.value.name,
                            role = _state.value.role,
                            phone = _state.value.phone,
                            phoneAlt = _state.value.phoneAlt,
                            assignedMissions = _state.value.assignedMissions,
                            notes = _state.value.notes,
                            imageUrl = _state.value.imageUrl
                        )
                        emit(NavigateUp(volunteer, NavigateUp.NavigateUpPurpose.DeleteEntity))
                    }

                    job = null
                }
            }
        }
    }

    sealed interface UiAction {
        data class ShowToast(val message: String) : UiAction

        /**
         * @param entity the entity object that's needed to be added to the list
         * when back to the list screen.
         * up process.
         * @param purpose the purpose wanted to perform with the passed entity
         * object.
         * @see NavigateUpPurpose
         */
        data class NavigateUp(val entity: Entity, val purpose: NavigateUpPurpose) : UiAction {
            sealed interface NavigateUpPurpose {
                data object AddEntity : NavigateUpPurpose
                data object DeleteEntity : NavigateUpPurpose
            }
        }
    }
}