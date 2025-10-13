package com.ref.rrs.feature.initiative.presentation.resource_enventory

import android.widget.Toast
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*
import kotlin.math.abs

// ---------------------------
// Models (UI-only, simple)
// ---------------------------
enum class ScreenMode { SUPPLIES, TRANSPORTS, RECEIVING }

data class SupplyItem(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    var totalQuantity: Int,
    val supplierName: String?,
    val supplierAddress: String?,
    val supplierPhone: String?,
    val expectedArrival: LocalDate?,
    val notes: String? = null
)

enum class TransportStatus { IN_TRANSIT, DELIVERED }
data class TransportItem(
    val id: String = UUID.randomUUID().toString(),
    val shippedItemName: String?,
    val capacityUnits: Int = 0,
    val currentLoadUnits: Int = 0,
    val eta: LocalDate? = null,
    val status: TransportStatus = TransportStatus.IN_TRANSIT,
    var assignments: List<String> // supply ids
)

data class DeliveryItem(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val type: String,
    val expectedQty: Int,
    val supplierName: String?,
    val supplierAddress: String?,
    val supplierPhone: String?,
    val expectedArrival: LocalDate?,
    val received: Boolean = false
)

// ---------------------------
// Helpers
// ---------------------------
private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy")

private fun colorForString(key: String): Color {
    // deterministic pastel-ish color for first-letter icon
    val h = abs(key.hashCode()) % 360
    val hue = h.toFloat()
    // convert HSL-ish to RGB approximation using HSV through Color.hsl is not available; use Color.hsv via hsvToColor
    // We'll make a simple color by cycling.
    val r = ((hue * 37) % 255).toInt()
    val g = ((hue * 73) % 255).toInt()
    val b = ((hue * 109) % 255).toInt()
    return Color(r, g, b)
}

private fun readableTextColor(bg: Color): Color =
    if (bg.luminance() > 0.5) Color.Black else Color.White

// ---------------------------
// Main Screen
// ---------------------------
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
                SupplyItem(
                    name = "Water Bottles",
                    totalQuantity = 200,
                    supplierName = "Aqua Supplies",
                    supplierAddress = "Warehouse A",
                    supplierPhone = "059-111-2222",
                    expectedArrival = LocalDate.now().plusDays(2)
                ),
                SupplyItem(
                    name = "Blankets",
                    totalQuantity = 80,
                    supplierName = "WarmCo",
                    supplierAddress = "Warehouse B",
                    supplierPhone = "059-333-4444",
                    expectedArrival = LocalDate.now().plusDays(1)
                ),
                SupplyItem(
                    name = "Bandages (Small)",
                    totalQuantity = 500,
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
                TransportItem(
                    shippedItemName = "Water Bottles",
                    capacityUnits = 2000,
                    currentLoadUnits = 500,
                    eta = LocalDate.now().plusDays(1),
                    assignments = emptyList(),
                    status = TransportStatus.IN_TRANSIT
                ),
                TransportItem(
                    shippedItemName = "Blankets",
                    capacityUnits = 1500,
                    currentLoadUnits = 0,
                    eta = null,
                    assignments = emptyList(),
                    status = TransportStatus.IN_TRANSIT
                )
            )
        )
    }

    var deliveries by remember {
        mutableStateOf(
            listOf(
                DeliveryItem(
                    name = "Water Bottles",
                    type = "Food & Water",
                    expectedQty = 200,
                    supplierName = "Aqua Supplies",
                    supplierAddress = "Warehouse A",
                    supplierPhone = "059-111-2222",
                    expectedArrival = LocalDate.now().plusDays(2)
                ),
                DeliveryItem(
                    name = "Blankets",
                    type = "Shelter",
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
    var editingResource by remember { mutableStateOf<SupplyItem?>(null) }
    var editingTransport by remember { mutableStateOf<TransportItem?>(null) }
    var showAssignDialogForTransport by remember { mutableStateOf<TransportItem?>(null) }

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
            query.isBlank() || (it.shippedItemName?.contains(query, true) == true)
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
                    showAssignDialogForTransport?.assignments = assignments
                    showAssignDialogForTransport = null
                    scope.launch { snackbarHostState.showSnackbar("Assigned to transport") }
                }
            )
        }
    }
}

// ---------------------------
// UI Components
// ---------------------------

@Composable
private fun FilterTypeDropdown(
    types: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val label = selected
    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text(label)
            Spacer(Modifier.width(6.dp))
            Icon(
                painter = painterResource(R.drawable.ic_arrow_drop_down),
                contentDescription = null
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = /*Color(0xFFF6F2EC)*/ Color.White
        ) {
            types.forEach { type ->
                DropdownMenuItem(
                    text = { Text(text = type) },
                    onClick = {
                        onSelected(type)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun EmptyState(message: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp), contentAlignment = Alignment.Center
    ) {
        Text(
            message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SupplyCard(
    supply: SupplyItem,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val bg = colorForString(supply.name)
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(bg),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        supply.name.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                        color = readableTextColor(bg),
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(supply.name, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "${supply.supplierName ?: "Unknown supplier"} | ${supply.supplierPhone ?: "Unknown supplier phone number"}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "${supply.totalQuantity}",
                        style = MaterialTheme.typography.titleMedium,
                        color = RrsOrange
                    )
                    Text("units", style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    supply.expectedArrival?.format(dateFormatter) ?: "No ETA",
                    style = MaterialTheme.typography.bodySmall
                )
                Row {
                    IconButton(onClick = onEdit) {
                        Icon(
                            painterResource(R.drawable.ic_edit),
                            contentDescription = "Edit",
                            tint = RrsOrange
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            painterResource(R.drawable.ic_delete),
                            contentDescription = "Delete",
                            tint = RrsOrange
                        )
                    }
                }
            }

            supply.notes?.takeIf { it.isNotBlank() }?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, style = MaterialTheme.typography.bodySmall, maxLines = 2)
            }
        }
    }
}

@Composable
private fun TransportCard(
    transport: TransportItem,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onAssign: (TransportItem) -> Unit,
    onToggleStatus: (TransportStatus) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painterResource(R.drawable.ic_directions_bus),
                    contentDescription = null,
                    tint = RrsOrange,
                    modifier = Modifier.size(36.dp)
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    transport.shippedItemName ?: "—",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = transport.capacityUnits.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = RrsOrange
                    )
                    Text("units", style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    transport.eta?.format(dateFormatter) ?: "No ETA",
                    style = MaterialTheme.typography.bodySmall
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // status menu
                    var showStatusMenu by remember { mutableStateOf(false) }
                    Box {
                        AssistChip(
                            onClick = { showStatusMenu = true },
                            label = {
                                Text(
                                    text = when (transport.status) {
                                        TransportStatus.IN_TRANSIT -> "In Transit"
                                        TransportStatus.DELIVERED -> "Delivered"
                                    }
                                )
                            }
                        )
                        DropdownMenu(
                            expanded = showStatusMenu,
                            onDismissRequest = { showStatusMenu = false },
                            containerColor = Color(0xFFF6F2EC)
                        ) {
                            TransportStatus.entries.forEach { status ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = when (status) {
                                                TransportStatus.IN_TRANSIT -> "In Transit"
                                                TransportStatus.DELIVERED -> "Delivered"
                                            }
                                        )
                                    },
                                    onClick = { onToggleStatus(status); showStatusMenu = false }
                                )
                            }
                        }
                    }

                    Spacer(Modifier.width(8.dp))
                    TextButton(
                        onClick = { onAssign(transport) },
                        colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                    ) {
                        Text("Assign")
                    }
                    IconButton(onClick = onEdit, modifier = Modifier.size(25.dp)) {
                        Icon(
                            painterResource(R.drawable.ic_edit),
                            contentDescription = "Edit",
                            tint = RrsOrange
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    IconButton(onClick = onDelete, modifier = Modifier.size(25.dp)) {
                        Icon(
                            painterResource(R.drawable.ic_delete),
                            contentDescription = "Delete",
                            tint = RrsOrange
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DeliveryCard(delivery: DeliveryItem, onMarkReceived: (String, Boolean) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val bg = colorForString(delivery.type)
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(bg),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        delivery.type.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                        color = readableTextColor(bg),
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(delivery.name, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "${delivery.expectedQty} units • ${delivery.supplierName ?: "Unknown"}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(delivery.supplierAddress ?: "", style = MaterialTheme.typography.bodySmall)
                }

                Checkbox(
                    checked = delivery.received,
                    onCheckedChange = { checked -> onMarkReceived(delivery.id, checked) },
                    colors = CheckboxDefaults.colors(
                        checkedColor = RrsOrange
                    )
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                delivery.expectedArrival?.format(dateFormatter) ?: "No ETA",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// ---------------------------
// Dialogs & Forms
// ---------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddEditSupplySheet(
    initial: SupplyItem?,
    onDismiss: () -> Unit,
    onSave: (SupplyItem) -> Unit
) {
    val context = LocalContext.current

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showDatePickerDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    var name by remember { mutableStateOf(initial?.name ?: "") }
    var qtyText by remember { mutableStateOf(initial?.totalQuantity?.toString() ?: "") }
    var supplierName by remember { mutableStateOf(initial?.supplierName ?: "") }
    var supplierAddress by remember { mutableStateOf(initial?.supplierAddress ?: "") }
    var supplierPhone by remember { mutableStateOf(initial?.supplierPhone ?: "") }
    var eta by remember { mutableStateOf(initial?.expectedArrival) }
    var etaString by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf(initial?.notes ?: "") }

    val isValid = remember(
        name,
        qtyText,
        etaString
    ) { name.isNotBlank() && qtyText.isNotBlank() && etaString.isNotBlank() }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFFF6F2EC)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name*") },
                    shape = RoundedCornerShape(percent = 100),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        unfocusedLabelColor = RrsOrange,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = qtyText,
                    onValueChange = { qtyText = it.filter { ch -> ch.isDigit() } },
                    label = { Text("Quantity*") },
                    shape = RoundedCornerShape(percent = 100),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        unfocusedLabelColor = RrsOrange,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = eta?.format(dateFormatter) ?: "",
                    onValueChange = {},
                    label = { Text(text = "ETA (Expected Time Arrival)") },
                    readOnly = true,
                    shape = RoundedCornerShape(percent = 100),
                    interactionSource = remember { MutableInteractionSource() }
                        .also { interactionSource ->
                            LaunchedEffect(interactionSource) {
                                interactionSource.interactions.collect {
                                    if (it is PressInteraction.Release) {
                                        showDatePickerDialog = true
                                    }
                                }
                            }
                        },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        unfocusedLabelColor = RrsOrange,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = supplierName,
                    onValueChange = { supplierName = it },
                    label = { Text("Supplier Name") },
                    shape = RoundedCornerShape(percent = 100),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        unfocusedLabelColor = RrsOrange,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = supplierAddress,
                    onValueChange = { supplierAddress = it },
                    label = { Text("Supplier Address") },
                    shape = RoundedCornerShape(percent = 100),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        unfocusedLabelColor = RrsOrange,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = supplierPhone,
                    onValueChange = {
                        supplierPhone =
                            it.filter { ch -> ch.isDigit() || ch == '+' || ch == '-' || ch == ' ' }
                    },
                    label = { Text("Supplier Phone") },
                    shape = RoundedCornerShape(percent = 100),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        unfocusedLabelColor = RrsOrange,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes") },
                    maxLines = 3,
                    shape = RoundedCornerShape(percent = 100),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RrsOrangeDark,
                        unfocusedBorderColor = RrsOrange,
                        focusedLabelColor = RrsOrangeDark,
                        unfocusedLabelColor = RrsOrange,
                        cursorColor = RrsOrange,
                        selectionColors = TextSelectionColors(
                            handleColor = RrsOrange,
                            backgroundColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
            item {
                Spacer(Modifier.height(8.dp))
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = onDismiss,
                        colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                    ) {
                        Text("Cancel")
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val item = SupplyItem(
                                id = initial?.id ?: UUID.randomUUID().toString(),
                                name = name.trim(),
                                totalQuantity = qtyText.toIntOrNull() ?: 0,
                                supplierName = supplierName.ifBlank { null },
                                supplierAddress = supplierAddress.ifBlank { null },
                                supplierPhone = supplierPhone.ifBlank { null },
                                expectedArrival = eta,
                                notes = notes.ifBlank { null }
                            )
                            onSave(item)
                        },
                        enabled = isValid,
                        colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }

    if (showDatePickerDialog) {
        DatePickerDialog(
            onDismissRequest = {
                etaString = ""
                showDatePickerDialog = false
            },
            confirmButton = {
                Button(
                    onClick = {
                        eta = datePickerState.getSelectedDate()
                        if (eta == null)
                            Toast.makeText(
                                context,
                                "You need to select a date for ETA!",
                                Toast.LENGTH_SHORT
                            ).show()
                        else {
                            etaString = eta!!.format(dateFormatter)
                            showDatePickerDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                ) {
                    Text("Ok")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        etaString = ""
                        showDatePickerDialog = false
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                ) {
                    Text("Cancel")
                }
            },
            colors = DatePickerDefaults.colors(
                containerColor = Color(0xFFF6F2EC),
                selectedDayContainerColor = RrsOrange,
                todayDateBorderColor = RrsOrange,
                todayContentColor = RrsOrange
            )
        ) {
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    containerColor = Color(0xFFF6F2EC),
                    selectedDayContainerColor = RrsOrange,
                    todayDateBorderColor = RrsOrange,
                    todayContentColor = RrsOrange
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddEditTransportSheet(
    initial: TransportItem?,
    onDismiss: () -> Unit,
    onSave: (TransportItem) -> Unit
) {
    var shippedName by remember { mutableStateOf(initial?.shippedItemName ?: "") }
    var capacityText by remember { mutableStateOf(initial?.capacityUnits?.toString() ?: "") }
    var eta by remember { mutableStateOf(initial?.eta) }
    var etaString by remember { mutableStateOf("") }
    var selectedStatus by remember { mutableStateOf(initial?.status ?: TransportStatus.IN_TRANSIT) }

    var showDatePickerDialog by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val datePickerState = rememberDatePickerState()

    val context = LocalContext.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFFF6F2EC)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = shippedName,
                onValueChange = { shippedName = it },
                label = {
                    Text("Shipped item (optional)")
                },
                shape = RoundedCornerShape(percent = 100),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange,
                    focusedLabelColor = RrsOrangeDark,
                    unfocusedLabelColor = RrsOrange,
                    cursorColor = RrsOrange,
                    selectionColors = TextSelectionColors(
                        handleColor = RrsOrange,
                        backgroundColor = RrsOrange.copy(alpha = 0.2f)
                    )
                ),
                modifier = Modifier
                    .fillMaxWidth()
            )
            OutlinedTextField(
                value = capacityText,
                onValueChange = { capacityText = it.filter { ch -> ch.isDigit() } },
                label = {
                    Text("Capacity (units)*")
                },
                shape = RoundedCornerShape(percent = 100),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange,
                    focusedLabelColor = RrsOrangeDark,
                    unfocusedLabelColor = RrsOrange,
                    cursorColor = RrsOrange,
                    selectionColors = TextSelectionColors(
                        handleColor = RrsOrange,
                        backgroundColor = RrsOrange.copy(alpha = 0.2f)
                    )
                ),
                modifier = Modifier
                    .fillMaxWidth()
            )
            OutlinedTextField(
                value = eta?.format(dateFormatter) ?: "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth(),
                label = { Text("ETA (Expected Time Arrival)") },
                shape = RoundedCornerShape(percent = 100),
                readOnly = true,
                interactionSource = remember { MutableInteractionSource() }
                    .also { interactionSource ->
                        LaunchedEffect(interactionSource) {
                            interactionSource.interactions.collect {
                                if (it is PressInteraction.Release) {
                                    showDatePickerDialog = true
                                }
                            }
                        }
                    },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RrsOrangeDark,
                    unfocusedBorderColor = RrsOrange,
                    focusedLabelColor = RrsOrangeDark,
                    unfocusedLabelColor = RrsOrange,
                    cursorColor = RrsOrange,
                    selectionColors = TextSelectionColors(
                        handleColor = RrsOrange,
                        backgroundColor = RrsOrange.copy(alpha = 0.2f)
                    )
                )
            )
            // status chips
            Text("Status")
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TransportStatus.entries.forEach { s ->
                    val status = when (s) {
                        TransportStatus.IN_TRANSIT -> "In Transit"
                        TransportStatus.DELIVERED -> "Delivered"
                    }
                    FilterChip(
                        selected = s == selectedStatus,
                        onClick = { selectedStatus = s },
                        label = { Text(status) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RrsOrange.copy(alpha = 0.2f),
                            selectedLabelColor = RrsOrangeDark
                        )
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = onDismiss,
                    colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                ) {
                    Text("Cancel")
                }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = {
                        if (shippedName.isBlank()) {
                            Toast.makeText(context, "Shipped name is required", Toast.LENGTH_SHORT)
                                .show()
                            return@Button
                        }
                        if (capacityText.isBlank()) {
                            Toast.makeText(context, "Capacity is required", Toast.LENGTH_SHORT)
                                .show()
                            return@Button
                        }
                        if (etaString.isBlank()) {
                            Toast.makeText(context, "ETA is required", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        val item = TransportItem(
                            id = initial?.id ?: UUID.randomUUID().toString(),
                            shippedItemName = shippedName.ifBlank { null },
                            capacityUnits = capacityText.toIntOrNull() ?: 0,
                            currentLoadUnits = initial?.currentLoadUnits ?: 0,
                            eta = eta,
                            assignments = emptyList(),
                            status = selectedStatus
                        )
                        onSave(item)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                ) {
                    Text("Save")
                }
            }
        }
    }

    if (showDatePickerDialog) {
        DatePickerDialog(
            onDismissRequest = { showDatePickerDialog = false },
            confirmButton = {
                Button(
                    onClick = {
                        eta = datePickerState.getSelectedDate()
                        if (eta == null)
                            Toast.makeText(
                                context,
                                "You need to select a date for ETA!",
                                Toast.LENGTH_SHORT
                            ).show()
                        else {
                            etaString = eta!!.format(dateFormatter)
                            showDatePickerDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                ) {
                    Text("Ok")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDatePickerDialog = false },
                    colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
                ) {
                    Text("Cancel")
                }
            },
            colors = DatePickerDefaults.colors(
                containerColor = Color(0xFFF6F2EC),
                selectedDayContainerColor = RrsOrange,
                todayDateBorderColor = RrsOrange,
                todayContentColor = RrsOrange
            )
        ) {
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    containerColor = Color(0xFFF6F2EC),
                    selectedDayContainerColor = RrsOrange,
                    todayDateBorderColor = RrsOrange,
                    todayContentColor = RrsOrange
                )
            )
        }
    }
}

// Assign dialog types
@Composable
private fun AssignToTransportDialog(
    transport: TransportItem,
    supplies: List<SupplyItem>,
    onDismiss: () -> Unit,
    onConfirm: (assignments: List<String>) -> Unit
) {
    var assignments by remember { mutableStateOf(transport.assignments) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Assign Supplies") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // show top N resources (sample), but allow scroll
                Column(modifier = Modifier.heightIn(max = 300.dp)) {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            Text(
                                text = "Assigned Supplies",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        item {
                            if (assignments.isEmpty())
                                Text(
                                    text = "No assigned supplies yet.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(8.dp)
                                )
                            else
                            // display the current supplies
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(supplies.filter { assignments.contains(it.id) }) {
                                        Text(
                                            text = it.name,
                                            style = MaterialTheme.typography.bodyMedium,
                                            modifier = Modifier
                                                .weight(1f)
                                                .border(
                                                    width = 1.dp,
                                                    shape = RoundedCornerShape(16.dp),
                                                    color = RrsOrange
                                                )
                                                .padding(8.dp)
                                                .clickable {
                                                    assignments = assignments - it.id
                                                }
                                        )
                                    }
                                }
                        }

                        item {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Assign More",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        items(
                            items = supplies,
                            key = { it.id }
                        ) { supply ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        width = 1.dp,
                                        shape = RoundedCornerShape(16.dp),
                                        color = RrsOrange
                                    )
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = supply.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = {
                                        if (assignments.contains(supply.id))
                                            assignments = assignments - supply.id
                                        else
                                            assignments = assignments + supply.id
                                    }
                                ) {
                                    Icon(
                                        painter = if (assignments.contains(supply.id))
                                            painterResource(R.drawable.ic_remove)
                                        else
                                            painterResource(R.drawable.ic_add),
                                        contentDescription = null,
                                        tint = RrsOrange
                                    )
                                }
                            }
                        }
                    }
                }
                Text(
                    "Total assigned: ${assignments.size}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(transport.assignments) },
                colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
            ) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.textButtonColors(contentColor = RrsOrange)
            ) {
                Text("Cancel")
            }
        }
    )
}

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