package com.ref.rrs.feature.initiative.presentation.initiative_screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InitiativeScreenViewModel @Inject constructor (
    private val initiativeRepository: InitiativeRepository,
    private val userRepository: UserRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(InitiativeScreenState())
    val state = _state.asStateFlow()

    init {
        _state.update { it.copy(loading = true) }
        (savedStateHandle.get<String>("initiativeId") ?: "SPW2ytP4NEqYy6lXdetv").also { id ->
            viewModelScope.launch(Dispatchers.IO) {
                val initiative = initiativeRepository.getInitiative(id)
//                val admin = userRepository.getUser(initiative.createdBy)
                val coordinator = userRepository.getUser(initiative.coordinatorId)
                val executor = userRepository.getUser(initiative.executorId)
                _state.update { it.copy(
                    loading = false,
                    initiative = initiative,
//                    admin = admin,
                    coordinator = coordinator,
                    executor = executor
                ) }
            }
        }
    }

    fun onAction(action: InitiativeScreenAction) {
        when(action) {
            is InitiativeScreenAction.OnSelectedIndexChange -> {
                _state.update { it.copy(
                    selectedIndex = action.index
                ) }
            }
        }
    }
}