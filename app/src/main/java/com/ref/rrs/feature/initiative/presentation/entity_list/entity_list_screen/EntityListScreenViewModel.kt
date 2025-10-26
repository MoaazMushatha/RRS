package com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import com.ref.rrs.feature.initiative.domain.repository.SharedPrefsRepository
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EntityListScreenViewModel @Inject constructor(
    private val initiativeRepository: InitiativeRepository,
    userRepository: UserRepository,
    sharedPrefsRepository: SharedPrefsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(EntityListScreenState<Entity>())
    val state = _state.asStateFlow()

    init {
        _state.update { it.copy(
            loading = true
        ) }
        sharedPrefsRepository
            .getCurrentUserId()
            .also { id ->
                if(id.isNotBlank()) {
                    viewModelScope.launch {
                        val role = userRepository.getUser(id).role
                        _state.update { it.copy(
                            currentUserRole = role,
                            loading = false
                        ) }
                    }
                }
            }
    }

    fun onAction(action: EntityListScreenAction) {
        when (action) {
            is EntityListScreenAction.OnQueryChange -> {
                _state.update {
                    it.copy(
                        query = action.query
                    )
                }
            }

            is EntityListScreenAction.OnPhotographersRequested -> {
                viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    val photographers = initiativeRepository.getAllPhotographersOfInitiative(initiativeId = action.initiativeId)
                    _state.update {
                        it.copy(
                            items = photographers,
                            loading = false
                        )
                    }
                }
            }

            is EntityListScreenAction.OnBeneficiariesRequested -> {
                viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    val beneficiaries = initiativeRepository.getAllBeneficiariesOfInitiative(initiativeId = action.initiativeId)
                    _state.update {
                        it.copy(
                            items = beneficiaries,
                            loading = false
                        )
                    }
                }
            }

            is EntityListScreenAction.OnVolunteersRequested -> {
                viewModelScope.launch {
                    _state.update { it.copy(
                        loading = true
                    ) }
                    val volunteers = initiativeRepository.getAllVolunteersOfInitiative(initiativeId = action.initiativeId)
                    _state.update {
                        it.copy(
                            items = volunteers,
                            loading = false
                        )
                    }
                }
            }

            is EntityListScreenAction.OnItemsChange<*> -> {
                _state.update { it.copy(
                    items = action.items as List<Entity>
                ) }
            }
        }
    }
}