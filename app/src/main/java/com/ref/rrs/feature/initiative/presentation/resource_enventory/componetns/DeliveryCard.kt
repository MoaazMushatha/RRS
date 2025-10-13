package com.ref.rrs.feature.initiative.presentation.resource_enventory.componetns

import androidx.compose.foundation.background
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ref.rrs.feature.initiative.domain.model.Delivery
import com.ref.rrs.feature.initiative.presentation.resource_enventory.util.Util.colorForString
import com.ref.rrs.feature.initiative.presentation.resource_enventory.util.Util.dateFormatter
import com.ref.rrs.feature.initiative.presentation.resource_enventory.util.Util.readableTextColor
import com.ref.rrs.ui.theme.RrsOrange

@Composable
fun DeliveryCard(
    delivery: Delivery,
    onMarkReceived: (id: String, checked: Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val bg = colorForString(delivery.name)
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(bg),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        delivery.name.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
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