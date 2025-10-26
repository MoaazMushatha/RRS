package com.ref.rrs.feature.initiative.presentation.supplies_inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import com.ref.rrs.feature.initiative.domain.repository.SharedPrefsRepository
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.SuppliesInventoryScreenViewModel.UiAction.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SuppliesInventoryScreenViewModel @Inject constructor(
    private val initiativeRepository: InitiativeRepository,
    userRepository: UserRepository,
    sharedPrefsRepository: SharedPrefsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SuppliesInventoryScreenState())
    val state = _state.asStateFlow()

    private val _uiAction = MutableSharedFlow<UiAction>()
    val uiAction = _uiAction.asSharedFlow()

    init {
        _state.update { it.copy(
            loading = true
        ) }
        sharedPrefsRepository.getCurrentUserId()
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

    fun onAction(action: SuppliesInventoryScreenAction) {
        when (action) {
            is SuppliesInventoryScreenAction.OnQueryChange -> {
                _state.update {
                    it.copy(
                        query = action.query
                    )
                }
            }

            is SuppliesInventoryScreenAction.OnSelectedTypeFilterChange -> {
                _state.update {
                    it.copy(
                        selectedTypeFilter = action.selectedTypeFilter
                    )
                }
            }

            is SuppliesInventoryScreenAction.OnShowAddEditDialogChange -> {
                _state.update {
                    it.copy(
                        showAddEditDialog = action.showAddEditDialog
                    )
                }
            }

            is SuppliesInventoryScreenAction.OnSuppliesRequested -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            loading = true
                        )
                    }
                    val supplies =
                        initiativeRepository.getAllSuppliesOfInitiative(initiativeId = action.initiativeId)
                    _state.update {
                        it.copy(
                            loading = false,
                            supplies = supplies
                        )
                    }
                }
            }

            is SuppliesInventoryScreenAction.OnEditingSupplyChange -> {
                _state.update {
                    it.copy(
                        editingSupply = action.supply
                    )
                }
            }

            is SuppliesInventoryScreenAction.OnSaveSupply -> {
                viewModelScope.launch {
                    if (action.supply.id.isBlank()) {
                        val id = initiativeRepository.addSupplyToInitiative(
                            initiativeId = action.initiativeId,
                            supply = action.supply
                        )
                        _state.update {
                            it.copy(
                                supplies = listOf(action.supply.copy(id = id)) + it.supplies,
                                showAddEditDialog = false,
                                editingSupply = null
                            )
                        }
                    } else {
                        initiativeRepository.updateSupplyOfInitiative(
                            initiativeId = action.initiativeId,
                            supply = action.supply
                        )
                        _state.update {
                            it.copy(
                                supplies = it.supplies.map { if (it.id == action.supply.id) action.supply else it },
                                showAddEditDialog = false,
                                editingSupply = null
                            )
                        }
                    }
                    _uiAction.emit(ShowSnackbar("Supply saved!"))
                }
            }

            is SuppliesInventoryScreenAction.OnSupplyDeleted -> {
                viewModelScope.launch {
                    initiativeRepository.deleteSupplyFromInitiative(
                        initiativeId = action.initiativeId,
                        supplyId = action.supplyId
                    )
                    _state.update {
                        it.copy(
                            supplies = it.supplies
                                .toMutableList()
                                .apply {
                                    removeIf { it.id == action.supplyId }
                                }.toList()
                        )
                    }
                    _uiAction.emit(ShowSnackbar(message = "Supply deleted"))
                }
            }

            is SuppliesInventoryScreenAction.OnTransportsRequested -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            loading = true
                        )
                    }
                    val transports =
                        initiativeRepository.getAllTransportsOfInitiative(initiativeId = action.initiativeId)
                    _state.update {
                        it.copy(
                            loading = false,
                            transports = transports
                        )
                    }
                }
            }

            is SuppliesInventoryScreenAction.OnEditingTransportChange -> {
                _state.update {
                    it.copy(
                        editingTransport = action.transport
                    )
                }
            }

            is SuppliesInventoryScreenAction.OnSaveTransport -> {
                viewModelScope.launch {
                    if (action.transport.id.isBlank()) {
                        val id = initiativeRepository.addTransportToInitiative(
                            initiativeId = action.initiativeId,
                            transport = action.transport
                        )
                        _state.update {
                            it.copy(
                                transports = listOf(action.transport.copy(id = id)) + it.transports,
                                editingTransport = null,
                                showAddEditDialog = false
                            )
                        }
                    } else {
                        initiativeRepository.updateTransportOfInitiative(
                            initiativeId = action.initiativeId,
                            transport = action.transport
                        )
                        _state.update {
                            it.copy(
                                transports = it.transports.map { if (it.id == action.transport.id) action.transport else it },
                                editingTransport = null,
                                showAddEditDialog = false
                            )
                        }
                    }
                    _uiAction.emit(ShowSnackbar(message = "Transport saved!"))
                }
            }

            is SuppliesInventoryScreenAction.OnTransportDeleted -> {
                viewModelScope.launch {
                    initiativeRepository.deleteTransportFromInitiative(
                        initiativeId = action.initiativeId,
                        transportId = action.transportId
                    )
                    _state.update {
                        it.copy(
                            transports = it.transports
                                .toMutableList()
                                .apply {
                                    removeIf { it.id == action.transportId }
                                }.toList()
                        )
                    }
                    _uiAction.emit(ShowSnackbar(message = "Transport deleted"))
                }
            }

            is SuppliesInventoryScreenAction.OnShowAssignDialogForTransportChange -> {
                _state.update {
                    it.copy(
                        showAssignDialogForTransport = action.showAssignDialogForTransport
                    )
                }
            }

            is SuppliesInventoryScreenAction.OnSupplyDeliveredChange -> {
                viewModelScope.launch {
                    initiativeRepository.changeSupplyDeliveredState(
                        initiativeId = action.initiativeId,
                        supplyId = action.supplyId,
                        delivered = action.delivered
                    )
                    _state.update { it.copy(
                        supplies = it.supplies.map { supply ->
                            if(supply.id == action.supplyId)
                                supply.copy(delivered = action.delivered)
                            else
                                supply
                        }
                    ) }
                    _uiAction.emit(ShowSnackbar(if (action.delivered) "Marked received" else "Marked not received"))
                }
            }
        }
    }

    sealed interface UiAction {
        data class ShowSnackbar(val message: String) : UiAction
    }
}