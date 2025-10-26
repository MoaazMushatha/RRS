package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InitiativeCoordinatingScreenViewModel @Inject constructor(
    private val repository: InitiativeRepository
) : ViewModel() {

    private val _state = MutableStateFlow(InitiativeCoordinatingScreenState())
    val state = _state.asStateFlow()

    fun onAction(action: InitiativeCoordinatingScreenAction) {
        when(action) {
            is InitiativeCoordinatingScreenAction.OnBeneficiariesCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllBeneficiariesOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        beneficiariesCount = count
                    ) }
                }
            }
            is InitiativeCoordinatingScreenAction.OnVolunteersCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllVolunteersOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        volunteersCount = count
                    ) }
                }
            }
            is InitiativeCoordinatingScreenAction.OnSuppliesCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllSuppliesOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        suppliesCount = count
                    ) }
                }
            }
            is InitiativeCoordinatingScreenAction.OnAttachmentsCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllAttachmentsOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        attachmentsCount = count
                    ) }
                }
            }
            is InitiativeCoordinatingScreenAction.OnTransportsCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllTransportsOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        transportsCount = count
                    ) }
                }
            }
            is InitiativeCoordinatingScreenAction.OnPhotographersCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllPhotographersOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        photographersCount = count
                    ) }
                }
            }
        }
    }
}