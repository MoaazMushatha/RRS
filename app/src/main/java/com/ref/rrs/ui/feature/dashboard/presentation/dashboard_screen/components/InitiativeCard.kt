package com.ref.rrs.ui.feature.dashboard.presentation.dashboard_screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.ui.feature.dashboard.presentation.dashboard_screen.InitiativeUi
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

@Composable
fun InitiativeCard(item: InitiativeUi, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            .padding(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(RrsOrange.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(item.sector.take(1).uppercase(), fontWeight = FontWeight.Bold, color = RrsOrange)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(item.title, fontWeight = FontWeight.SemiBold, color = RrsGray900)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(item.location, color = RrsGray700, fontSize = 12.sp)
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text("${item.progressPercent}%", fontWeight = FontWeight.Bold, color = RrsGray900)
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { item.progressPercent.coerceIn(0, 100) / 100f },
                        modifier = Modifier
                            .width(100.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = when {
                            item.progressPercent >= 90 -> RrsOrangeDark
                            item.progressPercent >= 50 -> RrsOrange
                            else -> RrsOrange.copy(alpha = 0.8f)
                        },
                        trackColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                    )
                }
            }

            if (item.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(item.description, color = RrsGray700, fontSize = 13.sp, maxLines = 2)
            }
        }
    }
}