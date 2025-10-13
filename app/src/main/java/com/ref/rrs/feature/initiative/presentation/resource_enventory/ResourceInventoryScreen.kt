package com.ref.rrs.feature.initiative.presentation.resource_enventory

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Delivery
import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.domain.model.Transport
import com.ref.rrs.feature.initiative.domain.model.TransportStatus
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.AddEditSupplySheet
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.AddEditTransportSheet
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.AssignToTransportDialog
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.DeliveryCard
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.EmptyState
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.FilterTypeDropdown
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.SupplyCard
import com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns.TransportCard
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.launch
import java.time.LocalDate

// ---------------------------
// Models (UI-only, simple)
// ---------------------------
enum class ScreenMode { SUPPLIES, TRANSPORTS, RECEIVING }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuppliesInventoryScreen(screenMode: ScreenMode = ScreenMode.SUPPLIES) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    // Sample data — in real app, replace with ViewModel state flows
    var screenMode by remember { mutableStateOf(screenMode) }
    var supplies by remember {
        mutableStateOf(
            listOf(
                Supply(
                    name = "Water Bottles",
                    quantity = 200,
                    supplierName = "Aqua Supplies",
                    supplierAddress = "Warehouse A",
                    supplierPhone = "059-111-2222",
                    expectedArrival = LocalDate.now().plusDays(2)
                ),
                Supply(
                    name = "Blankets",
                    quantity = 80,
                    supplierName = "WarmCo",
                    supplierAddress = "Warehouse B",
                    supplierPhone = "059-333-4444",
                    expectedArrival = LocalDate.now().plusDays(1)
                ),
                Supply(
                    name = "Bandages (Small)",
                    quantity = 500,
                    supplierName = "MediCorp",
                    supplierAddress = "Warehouse A",
                    supplierPhone = "059-555-6666",
                    expectedArrival = LocalDate.now().plusDays(4)
                ),
            )
        )
    }

    var transports by remember {
        mutableStateOf(
            listOf(
                Transport(
                    shippedItemName = "Water Bottles",
                    capacityUnits = 2000,
                    eta = LocalDate.now().plusDays(1),
                    assignments = emptyList(),
                    status = TransportStatus.IN_TRANSIT,
                    phoneNumber = "059-123-4567"
                ),
                Transport(
                    shippedItemName = "Blankets",
                    capacityUnits = 1500,
                    eta = null,
                    assignments = emptyList(),
                    status = TransportStatus.IN_TRANSIT,
                    phoneNumber = "059-7654-321"
                )
            )
        )
    }

    var deliveries by remember {
        mutableStateOf(
            listOf(
                Delivery(
                    name = "Water Bottles",
                    expectedQty = 200,
                    supplierName = "Aqua Supplies",
                    supplierAddress = "Warehouse A",
                    supplierPhone = "059-111-2222",
                    expectedArrival = LocalDate.now().plusDays(2)
                ),
                Delivery(
                    name = "Blankets",
                    expectedQty = 80,
                    supplierName = "WarmCo",
                    supplierAddress = "Warehouse B",
                    supplierPhone = "059-333-4444",
                    expectedArrival = LocalDate.now().plusDays(1)
                ),
            )
        )
    }

    // UI states
    var query by remember { mutableStateOf("") }
    var selectedTypeFilter by remember { mutableStateOf<String?>(null) }
    var showAddEditDialog by remember { mutableStateOf(false) }
    var editingResource by remember { mutableStateOf<Supply?>(null) }
    var editingTransport by remember { mutableStateOf<Transport?>(null) }
    var showAssignDialogForTransport by remember { mutableStateOf<Transport?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Derived lists
    val filteredSupplies = remember(supplies, query) {
        supplies.filter {
            query.isBlank() || it.name.contains(query, true)
                    || it.supplierName?.contains(query, true) == true
        }
    }
    val filteredTransports = remember(transports, query) {
        transports.filter {
            query.isBlank() || it.shippedItemName.contains(query, true)
        }
    }
    val filteredDeliveries = remember(deliveries, query) {
        deliveries.filter {
            query.isBlank() || it.name.contains(
                query,
                true
            ) || it.supplierName?.contains(query, true) == true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (screenMode) {
                            ScreenMode.SUPPLIES -> "Supplies"
                            ScreenMode.TRANSPORTS -> "Transportation"
                            ScreenMode.RECEIVING -> "Receiving Supply"
                        }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF6F2EC)),
                modifier = Modifier
            )
        },
        floatingActionButton = {
            when (screenMode) {
                ScreenMode.SUPPLIES -> {
                    FloatingActionButton(
                        onClick = {
                            editingResource = null
                            showAddEditDialog = true
                        },
                        containerColor = RrsOrange,
                        contentColor = Color.White
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_add),
                            contentDescription = "Add Resource"
                        )
                    }
                }

                ScreenMode.TRANSPORTS -> {
                    FloatingActionButton(
                        onClick = {
                            editingTransport = null
                            showAddEditDialog = true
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

                ScreenMode.RECEIVING -> { /* no FAB for receiving */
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
                    value = query,
                    onValueChange = { query = it },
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

                if(screenMode == ScreenMode.TRANSPORTS) {
                    Spacer(modifier = Modifier.width(8.dp))
                    val statuses = listOf("All") + TransportStatus.entries.map {
                        when (it) {
                            TransportStatus.IN_TRANSIT -> "In Transit"
                            TransportStatus.DELIVERED -> "Delivered"
                        }
                    }
                    FilterTypeDropdown(
                        types = statuses,
                        selected = selectedTypeFilter ?: statuses[0],
                        onSelected = { selectedTypeFilter = it }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Content area
            when (screenMode) {
                ScreenMode.SUPPLIES -> {
                    if (filteredSupplies.isEmpty()) {
                        EmptyState(message = "No resources found. Tap + to add.")
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(filteredSupplies, key = { it.id }) { r ->
                                SupplyCard(
                                    supply = r,
                                    onEdit = {
                                        editingResource = r
                                        showAddEditDialog = true
                                    },
                                    onDelete = {
                                        supplies = supplies.filterNot { it.id == r.id }
                                        scope.launch { snackbarHostState.showSnackbar("Resource deleted") }
                                    }
                                )
                            }
                        }
                    }
                }

                ScreenMode.TRANSPORTS -> {
                    if (filteredTransports.isEmpty()) {
                        EmptyState(message = "No transports. Tap + to add.")
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(filteredTransports, key = { it.id }) { t ->
                                TransportCard(
                                    transport = t,
                                    onEdit = {
                                        editingTransport = t
                                        showAddEditDialog = true
                                    },
                                    onDelete = {
                                        transports = transports.filterNot { it.id == t.id }
                                        scope.launch { snackbarHostState.showSnackbar("Transport deleted") }
                                    },
                                    onAssign = { transport ->
                                        // open assign dialog prefilled with this transport
                                        showAssignDialogForTransport = transport
                                    },
                                    onToggleStatus = { newStatus ->
                                        transports =
                                            transports.map { if (it.id == t.id) it.copy(status = newStatus) else it }
                                    }
                                )
                            }
                        }
                    }
                }

                ScreenMode.RECEIVING -> {
                    if (filteredDeliveries.isEmpty()) {
                        EmptyState(message = "No deliveries found.")
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(filteredDeliveries, key = { it.id }) { d ->
                                DeliveryCard(
                                    delivery = d,
                                    onMarkReceived = { id, received ->
                                        deliveries =
                                            deliveries.map { if (it.id == id) it.copy(received = received) else it }
                                        scope.launch { snackbarHostState.showSnackbar(if (received) "Marked received" else "Marked not received") }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Add/Edit dialog (for both Resource and Transport)
        if (showAddEditDialog) {
            when {
                editingResource != null || (screenMode == ScreenMode.SUPPLIES && editingResource == null) -> {
                    AddEditSupplySheet(
                        initial = editingResource,
                        onDismiss = { showAddEditDialog = false; editingResource = null },
                        onSave = { newRes ->
                            // if editing replace, else add
                            supplies = if (supplies.any { it.id == newRes.id }) {
                                supplies.map { if (it.id == newRes.id) newRes else it }
                            } else listOf(newRes) + supplies
                            showAddEditDialog = false
                            editingResource = null
                            scope.launch { snackbarHostState.showSnackbar("Resource saved") }
                        }
                    )
                }

                editingTransport != null || (screenMode == ScreenMode.TRANSPORTS && editingTransport == null) -> {
                    AddEditTransportSheet(
                        initial = editingTransport,
                        onDismiss = { showAddEditDialog = false; editingTransport = null },
                        onSave = { newT ->
                            transports = if (transports.any { it.id == newT.id }) {
                                transports.map { if (it.id == newT.id) newT else it }
                            } else listOf(newT) + transports
                            showAddEditDialog = false
                            editingTransport = null
                            scope.launch { snackbarHostState.showSnackbar("Transport saved") }
                        }
                    )
                }
            }
        }

        // Assign dialog
        showAssignDialogForTransport?.let { transport ->
            AssignToTransportDialog(
                transport = transport,
                supplies = supplies,
                onDismiss = { showAssignDialogForTransport = null },
                onConfirm = { assignments ->
                    val index = transports.indexOfFirst { it.id == transport.id }
                    transports = transports
                        .toMutableList()
                        .apply { this[index] = transport.apply { this.assignments = assignments } }
                        .toList()
                    showAssignDialogForTransport?.assignments = assignments
                    showAssignDialogForTransport = null
                    scope.launch { snackbarHostState.showSnackbar("Assigned to transport") }
                }
            )
        }
    }
}

// Previews
@Preview(showSystemUi = true)
@Composable
private fun PreviewSuppliesScreen() {
    RRSTheme {
        SuppliesInventoryScreen(
            screenMode = ScreenMode.SUPPLIES
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewTransportsScreen() {
    RRSTheme {
        SuppliesInventoryScreen(
            screenMode = ScreenMode.TRANSPORTS
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewReceivingSuppliesScreen() {
    RRSTheme {
        SuppliesInventoryScreen(
            screenMode = ScreenMode.RECEIVING
        )
    }
}