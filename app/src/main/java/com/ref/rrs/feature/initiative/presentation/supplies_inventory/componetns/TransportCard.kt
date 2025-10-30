package com.ref.rrs.feature.initiative.presentation.supplies_inventory.componetns

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.domain.model.Transport
import com.ref.rrs.feature.initiative.domain.model.TransportStatus
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.util.Util.dateFormatter
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import java.util.Date

@Composable
fun TransportCard(
    transport: Transport,
    transportedSupply: Supply,
    isInitiativeRunning: Boolean,
    isCoordinator: Boolean,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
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
                        text = transport.driverName,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = transport.phoneNumber,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = transportedSupply.name,
                        color = RrsGray900,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(Modifier.width(8.dp))
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = transport.capacityUnits.toString(),
                            style = MaterialTheme.typography.titleMedium,
                            color = RrsOrange
                        )
                        Text("units", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = dateFormatter.format(Date(transport.eta)),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = when(transport.status) {
                            TransportStatus.IN_TRANSIT -> "In Transit"
                            TransportStatus.DELIVERED -> "Delivered"
                        },
                        color = when(transport.status) {
                            TransportStatus.IN_TRANSIT -> RrsGray700
                            TransportStatus.DELIVERED -> RrsOrange
                        },
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = when(transport.status) {
                                    TransportStatus.IN_TRANSIT -> RrsGray700
                                    TransportStatus.DELIVERED -> RrsOrange
                                },
                                shape = RoundedCornerShape(8.dp)
                            ).padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                if(isInitiativeRunning && isCoordinator) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onEdit) {
                            Icon(
                                painter = painterResource(R.drawable.ic_edit),
                                contentDescription = "Edit",
                                tint = RrsOrange
                            )
                        }
                        IconButton(onClick = onDelete) {
                            Icon(
                                painter = painterResource(R.drawable.ic_delete),
                                contentDescription = "Delete",
                                tint = RrsOrange
                            )
                        }
                    }
                }
            }
        }
    }
}