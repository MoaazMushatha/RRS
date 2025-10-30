package com.ref.rrs.feature.initiative.presentation.supplies_inventory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ref.rrs.R
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.initiative.domain.model.Role
import com.ref.rrs.feature.initiative.domain.model.TransportStatus
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns.AddEditSupplySheet
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns.AddEditTransportSheet
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns.DeliveryCard
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns.EmptyState
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns.FilterTypeDropdown
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns.SupplyCard
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns.TransportCard
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.util.ScreenMode
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuppliesInventoryScreen(
    viewModel: SuppliesInventoryScreenViewModel = hiltViewModel(),
    screenMode: ScreenMode,
    sharedViewModel: InitiativeScreenViewModel
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    val state by viewModel.state.collectAsStateWithLifecycle()
    val sharedState by sharedViewModel.state.collectAsStateWithLifecycle()

    val uiAction = viewModel.uiAction

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        when (screenMode) {
            ScreenMode.SUPPLIES -> {
                viewModel.onAction(
                    SuppliesInventoryScreenAction.OnSuppliesRequested(
                        initiativeId = sharedState.initiative?.id!!
                    )
                )
            }

            ScreenMode.TRANSPORTS -> {
                viewModel.onAction(
                    SuppliesInventoryScreenAction.OnSelectedTypeFilterChange(
                        selectedTypeFilter = "All"
                    )
                )
                viewModel.onAction(
                    SuppliesInventoryScreenAction.OnSuppliesRequested(
                        initiativeId = sharedState.initiative?.id!!
                    )
                )
                viewModel.onAction(
                    SuppliesInventoryScreenAction.OnTransportsRequested(
                        initiativeId = sharedState.initiative?.id!!
                    )
                )
            }

            ScreenMode.RECEIVING -> {
                viewModel.onAction(
                    SuppliesInventoryScreenAction.OnSuppliesRequested(
                        initiativeId = sharedState.initiative?.id!!
                    )
                )
            }
        }
    }

    LaunchedEffect(Unit) {
        uiAction.collect { action ->
            when (action) {
                is SuppliesInventoryScreenViewModel.UiAction.ShowSnackbar -> {
                    scope.launch { snackbarHostState.showSnackbar(action.message) }
                }
            }
        }
    }

    // Derived lists
    val filteredSupplies = remember(state.supplies, state.query) {
        state.supplies.filter {
            state.query.isBlank() || it.name.contains(
                state.query,
                true
            ) || it.supplierName.contains(state.query, true)
        }
    }
    val filteredTransports = remember(state.transports, state.query, state.selectedTypeFilter) {
        state.transports.filter { transport ->
            (state.query.isBlank() || state.supplies.find { it.id == transport.supplyId }?.name?.contains(
                state.query,
                true
            ) == true || transport.driverName.contains(state.query, true))
                    && (state.selectedTypeFilter.equals("all", true)
                    || transport.status == when (state.selectedTypeFilter) {
                "In Transit" -> TransportStatus.IN_TRANSIT
                else -> TransportStatus.DELIVERED
            }
                    )
        }
    }
    val filteredDeliveries = remember(state.supplies, state.query) {
        state.supplies.filter {
            state.query.isBlank()
                    || it.name.contains(state.query, true)
                    || it.supplierName.contains(state.query, true)
        }
    }

    if (state.loading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF6F2EC)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                color = RrsOrange
            )
        }
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (screenMode) {
                                ScreenMode.SUPPLIES -> "Supplies"
                                ScreenMode.TRANSPORTS -> "Transports"
                                ScreenMode.RECEIVING -> "Receiving Supply"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF6F2EC)),
                    modifier = Modifier
                )
            },
            floatingActionButton = {
                if(sharedState.initiative!!.status == InitiativeStatus.Running.name) {
                    when (screenMode) {
                        ScreenMode.SUPPLIES -> {
                            if (state.currentUserId == sharedState.initiative!!.coordinatorId) {
                                FloatingActionButton(
                                    onClick = {
                                        viewModel.apply {
                                            onAction(
                                                SuppliesInventoryScreenAction.OnEditingSupplyChange(
                                                    null
                                                )
                                            )
                                            onAction(
                                                SuppliesInventoryScreenAction.OnShowAddEditDialogChange(
                                                    true
                                                )
                                            )
                                        }
                                    },
                                    containerColor = RrsOrange,
                                    contentColor = Color.White
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_add),
                                        contentDescription = "Add Supply"
                                    )
                                }
                            }
                        }

                        ScreenMode.TRANSPORTS -> {
                            if (state.currentUserId == sharedState.initiative!!.coordinatorId) {
                                FloatingActionButton(
                                    onClick = {
                                        viewModel.apply {
                                            onAction(
                                                SuppliesInventoryScreenAction.OnShowAddEditDialogChange(
                                                    true
                                                )
                                            )
                                            onAction(
                                                SuppliesInventoryScreenAction.OnEditingTransportChange(
                                                    null
                                                )
                                            )
                                        }
                                    },
                                    containerColor = RrsOrange,
                                    contentColor = Color.White
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_directions_bus),
                                        contentDescription = "Add Transport"
                                    )
                                }
                            }
                        }

                        ScreenMode.RECEIVING -> { /* no FAB for receiving */
                        }
                    }
                }
            },
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = Color(0xFFF6F2EC),
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                // Search + filter row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = state.query,
                        onValueChange = {
                            viewModel.onAction(
                                SuppliesInventoryScreenAction.OnQueryChange(
                                    it
                                )
                            )
                        },
                        placeholder = { Text("Search") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(28.dp),
                        leadingIcon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_search),
                                contentDescription = "Search"
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RrsOrangeDark,
                            unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            cursorColor = RrsOrangeDark,
                            selectionColors = TextSelectionColors(
                                handleColor = RrsOrange,
                                backgroundColor = RrsOrange.copy(0.3f)
                            )
                        )
                    )

                    if (screenMode == ScreenMode.TRANSPORTS) {
                        Spacer(modifier = Modifier.width(8.dp))
                        val statuses = listOf("All") + TransportStatus.entries.map {
                            when (it) {
                                TransportStatus.IN_TRANSIT -> "In Transit"
                                TransportStatus.DELIVERED -> "Delivered"
                            }
                        }
                        FilterTypeDropdown(
                            types = statuses,
                            selected = state.selectedTypeFilter ?: statuses[0],
                            onSelected = {
                                viewModel.onAction(
                                    SuppliesInventoryScreenAction.OnSelectedTypeFilterChange(
                                        it
                                    )
                                )
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Content area
                when (screenMode) {
                    ScreenMode.SUPPLIES -> {
                        if (filteredSupplies.isEmpty()) {
                            EmptyState(message = "No supplies found.${if (sharedState.initiative!!.status == InitiativeStatus.Running.name && state.currentUserId == sharedState.initiative!!.coordinatorId) "  Tap + to add." else ""}")
                        } else {
                            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(filteredSupplies, key = { it.id }) { supply ->
                                    SupplyCard(
                                        supply = supply,
                                        isInitiativeRunning = sharedState.initiative!!.status == InitiativeStatus.Running.name,
                                        isCoordinator = state.currentUserId == sharedState.initiative!!.coordinatorId,
                                        onEdit = {
                                            viewModel.apply {
                                                onAction(
                                                    SuppliesInventoryScreenAction.OnEditingSupplyChange(
                                                        supply
                                                    )
                                                )
                                                onAction(
                                                    SuppliesInventoryScreenAction.OnShowAddEditDialogChange(
                                                        true
                                                    )
                                                )
                                            }
                                        },
                                        onDelete = {
                                            viewModel.onAction(
                                                SuppliesInventoryScreenAction.OnSupplyDeleted(
                                                    initiativeId = sharedState.initiative?.id!!,
                                                    supplyId = supply.id
                                                )
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }

                    ScreenMode.TRANSPORTS -> {
                        if (filteredTransports.isEmpty()) {
                            EmptyState(message = "No transports.${if (sharedState.initiative!!.status == InitiativeStatus.Running.name && state.currentUserId == sharedState.initiative!!.coordinatorId) " Tap + to add." else ""}")
                        } else {
                            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(filteredTransports, key = { it.id }) { transport ->
                                    TransportCard(
                                        transport = transport,
                                        transportedSupply = state.supplies.find { it.id == transport.supplyId }!!,
                                        isInitiativeRunning = sharedState.initiative!!.status == InitiativeStatus.Running.name,
                                        isCoordinator = state.currentUserId == sharedState.initiative!!.coordinatorId,
                                        onEdit = {
                                            viewModel.apply {
                                                onAction(
                                                    SuppliesInventoryScreenAction.OnShowAddEditDialogChange(
                                                        true
                                                    )
                                                )
                                                onAction(
                                                    SuppliesInventoryScreenAction.OnEditingTransportChange(
                                                        transport
                                                    )
                                                )
                                            }
                                        },
                                        onDelete = {
                                            viewModel.onAction(
                                                SuppliesInventoryScreenAction.OnTransportDeleted(
                                                    initiativeId = sharedState.initiative?.id!!,
                                                    transportId = transport.id
                                                )
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }

                    ScreenMode.RECEIVING -> {
                        if (filteredDeliveries.isEmpty()) {
                            EmptyState(message = "No supplies yet found.")
                        } else {
                            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(filteredDeliveries, key = { it.id }) { delivery ->
                                    DeliveryCard(
                                        delivery = delivery,
                                        isInitiativeRunning = sharedState.initiative!!.status == InitiativeStatus.Running.name,
                                        isExecutor = state.currentUserId == sharedState.initiative!!.executorId,
                                        onMarkReceived = { id, delivered ->
                                            viewModel.onAction(
                                                SuppliesInventoryScreenAction.OnSupplyDeliveredChange(
                                                    initiativeId = sharedState.initiative?.id!!,
                                                    supplyId = id,
                                                    delivered = delivered
                                                )
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Add/Edit dialog (for both Resource and Transport)
            if (state.showAddEditDialog) {
                when {
                    state.editingSupply != null || (screenMode == ScreenMode.SUPPLIES && state.editingSupply == null) -> {
                        AddEditSupplySheet(
                            initial = state.editingSupply,
                            onDismiss = {
                                viewModel.apply {
                                    onAction(
                                        SuppliesInventoryScreenAction.OnShowAddEditDialogChange(
                                            false
                                        )
                                    )
                                    onAction(
                                        SuppliesInventoryScreenAction.OnEditingSupplyChange(
                                            null
                                        )
                                    )
                                }
                            },
                            onSave = { supply ->
                                viewModel.onAction(
                                    SuppliesInventoryScreenAction.OnSaveSupply(
                                        initiativeId = sharedState.initiative!!.id,
                                        supply = supply
                                    )
                                )
                            }
                        )
                    }

                    state.editingTransport != null || (screenMode == ScreenMode.TRANSPORTS && state.editingTransport == null) -> {
                        AddEditTransportSheet(
                            initial = state.editingTransport,
                            supplies = state.supplies,
                            onDismiss = {
                                viewModel.apply {
                                    onAction(
                                        SuppliesInventoryScreenAction.OnShowAddEditDialogChange(
                                            false
                                        )
                                    )
                                    onAction(
                                        SuppliesInventoryScreenAction.OnEditingTransportChange(
                                            null
                                        )
                                    )
                                }
                            },
                            onSave = { transport ->
                                viewModel.onAction(
                                    SuppliesInventoryScreenAction.OnSaveTransport(
                                        initiativeId = sharedState.initiative?.id!!,
                                        transport = transport
                                    )
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

// Previews
@Preview(showSystemUi = true)
@Composable
private fun PreviewSuppliesScreen() {
    RRSTheme {
        SuppliesInventoryScreen(
            screenMode = ScreenMode.SUPPLIES,
            sharedViewModel = hiltViewModel()
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewTransportsScreen() {
    RRSTheme {
        SuppliesInventoryScreen(
            screenMode = ScreenMode.TRANSPORTS,
            sharedViewModel = hiltViewModel()
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewReceivingSuppliesScreen() {
    RRSTheme {
        SuppliesInventoryScreen(
            screenMode = ScreenMode.RECEIVING,
            sharedViewModel = hiltViewModel()
        )
    }
}