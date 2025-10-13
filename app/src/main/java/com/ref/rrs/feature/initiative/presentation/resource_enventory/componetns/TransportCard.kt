package com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Transport
import com.ref.rrs.feature.initiative.domain.model.TransportStatus
import com.ref.rrs.feature.initiative.presentation.resource_enventory.util.Util.dateFormatter
import com.ref.rrs.ui.theme.RrsOrange

@Composable
fun TransportCard(
    transport: Transport,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onAssign: (Transport) -> Unit,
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
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = transport.shippedItemName,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = transport.phoneNumber,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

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
                            containerColor = Color.White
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