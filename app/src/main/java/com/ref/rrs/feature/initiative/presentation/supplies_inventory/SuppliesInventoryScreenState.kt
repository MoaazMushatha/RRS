package com.ref.rrs.feature.initiative.presentation.supplies_inventory

import com.ref.rrs.feature.initiative.domain.model.Role
import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.domain.model.Transport

data class SuppliesInventoryScreenState(
    val currentUserRole: Role? = null,
    val query: String = "",
    val selectedTypeFilter: String? = null,
    val showAddEditDialog: Boolean = false,
    val editingSupply: Supply? = null,
    val supplies: List<Supply> = emptyList(),
    val editingTransport: Transport? = null,
    val transports: List<Transport> = emptyList(),
    val showAssignDialogForTransport: Transport? = null,
    val loading: Boolean = false
)
