package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen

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
class InitiativeExecutionScreenViewModel @Inject constructor(
    private val repository: InitiativeRepository
) : ViewModel() {

    private val _state = MutableStateFlow(InitiativeExecutionScreenState())
    val state = _state.asStateFlow()

    fun onAction(action: InitiativeExecutionScreenAction) {
        when(action) {
            is InitiativeExecutionScreenAction.OnSuppliesCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllSuppliesOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        suppliesCount = count
                    ) }
                }
            }
            is InitiativeExecutionScreenAction.OnBeneficiariesCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllBeneficiariesOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        beneficiariesCount = count
                    ) }
                }
            }
            is InitiativeExecutionScreenAction.OnVolunteersCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllVolunteersOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        volunteersCount = count
                    ) }
                }
            }
            is InitiativeExecutionScreenAction.OnMediaEvidencesCountRequested -> {
                viewModelScope.launch {
                    val count = repository.getAllMediaEvidencesOfInitiative(action.initiativeId).size
                    _state.update { it.copy(
                        mediaEvidencesCount = count
                    ) }
                }
            }
        }
    }
}