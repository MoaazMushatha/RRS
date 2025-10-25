package com.ref.rrs.feature.initiative.presentation.supplies_inventory

import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.domain.model.Transport

sealed interface SuppliesInventoryScreenAction {
    data class OnQueryChange(val query: String) : SuppliesInventoryScreenAction
    data class OnSelectedTypeFilterChange(val selectedTypeFilter: String) : SuppliesInventoryScreenAction
    data class OnShowAddEditDialogChange(val showAddEditDialog: Boolean) : SuppliesInventoryScreenAction

    //region Supply actions
    data class OnSuppliesRequested(val initiativeId: String) : SuppliesInventoryScreenAction
    data class OnEditingSupplyChange(val supply: Supply?) : SuppliesInventoryScreenAction
    data class OnSaveSupply(
        val initiativeId: String,
        val supply: Supply
    ) : SuppliesInventoryScreenAction

    data class OnSupplyDeleted(
        val initiativeId: String,
        val supplyId: String
    ) : SuppliesInventoryScreenAction
    //endregion

    //region Transports
    data class OnTransportsRequested(val initiativeId: String) : SuppliesInventoryScreenAction
    data class OnEditingTransportChange(val transport: Transport?) : SuppliesInventoryScreenAction
    data class OnSaveTransport(
        val initiativeId: String,
        val transport: Transport
    ) : SuppliesInventoryScreenAction
    data class OnTransportDeleted(
        val initiativeId: String,
        val transportId: String
    ) : SuppliesInventoryScreenAction

    data class OnShowAssignDialogForTransportChange(
        val showAssignDialogForTransport: Transport?
    ) : SuppliesInventoryScreenAction
    //endregion

    //region Receiving Supply
    data class OnSupplyDeliveredChange(
        val initiativeId: String,
        val supplyId: String,
        val delivered: Boolean
    ) : SuppliesInventoryScreenAction
    //endregion
}