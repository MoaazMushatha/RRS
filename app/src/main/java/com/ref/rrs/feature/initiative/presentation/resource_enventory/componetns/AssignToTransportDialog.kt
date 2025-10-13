package com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.domain.model.Transport
import com.ref.rrs.ui.theme.RrsOrange

@Composable
fun AssignToTransportDialog(
    transport: Transport,
    supplies: List<Supply>,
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
                                    .padding(horizontal = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = supply.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = {
                                        assignments = if (assignments.contains(supply.id))
                                            assignments - supply.id
                                        else
                                            assignments + supply.id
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
        },
        containerColor = Color(0xFFF6F2EC)
    )
}