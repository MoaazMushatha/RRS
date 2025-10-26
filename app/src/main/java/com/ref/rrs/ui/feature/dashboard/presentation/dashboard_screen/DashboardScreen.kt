package com.ref.rrs.ui.feature.dashboard.presentation.dashboard_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.ui.feature.dashboard.domain.model.Initiative
import com.ref.rrs.ui.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.ui.feature.dashboard.presentation.dashboard_screen.components.InitiativeCard
import com.ref.rrs.ui.feature.dashboard.presentation.dashboard_screen.components.SectionHeader
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
@Composable
fun DashboardScreen(
    initiatives: List<Initiative>,
    onOpenInitiative: (Initiative) -> Unit,
    onCreateInitiative: () -> Unit,
    modifier: Modifier = Modifier
) {
    val running = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.Running } }
    val finished = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.Finished } }
    val toBeMade = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.ToBeMade } }

    Scaffold(modifier = modifier.fillMaxSize(), containerColor = MaterialTheme.colorScheme.background) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                Text("Dashboard", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = RrsGray900)
            }
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    SectionHeader(title = "Running", subtitle = "${running.size} active", color = RrsOrange)
                }
                items(running) { it ->
                    InitiativeCard(it, onClick = { onOpenInitiative(it) })
                }

                item { Spacer(modifier = Modifier.height(6.dp)) }

                item {
                    SectionHeader(title = "Finished", subtitle = "${finished.size} completed", color = RrsOrangeDark)
                }
                items(finished) { it ->
                    InitiativeCard(it, onClick = { onOpenInitiative(it) })
                }

                item { Spacer(modifier = Modifier.height(6.dp)) }

                item {
                    SectionHeader(title = "To Be Made", subtitle = "${toBeMade.size} requests", color = RrsOrange.copy(alpha = 0.9f))
                }
                items(toBeMade) { it ->
                    InitiativeCard(it, onClick = { onOpenInitiative(it) })
                }

                item { Spacer(modifier = Modifier.height(12.dp)) }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = onCreateInitiative,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                ) {
                    Text("Create New Initiative", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun DashboardScreenPreview() {
    val mock = listOf(
        Initiative("1", "Emergency Food Distribution - North Gaza", "Distribute food baskets to affected families across three neighborhoods.", "Food", "Beit Hanoun", 65, InitiativeStatus.Running),
        Initiative("2", "Water Tank Refill Campaign", "Refill community tanks and distribute water coupons.", "Water", "Khan Younis", 100, InitiativeStatus.Finished),
        Initiative("3", "School Supplies Appeal", "Request for stationery and textbooks for students.", "Education", "Rafah", 10, InitiativeStatus.ToBeMade),
        Initiative("4", "Blanket Distribution", "Winter blankets for displaced households.", "Shelter", "Deir al-Balah", 40, InitiativeStatus.Running),
        Initiative("5", "Health Mobile Clinic", "One-day mobile clinic in eastern area.", "Health", "Gaza City", 100, InitiativeStatus.Finished),
    )

    RRSTheme {
        DashboardScreen(
            initiatives = mock,
            onOpenInitiative = {},
            onCreateInitiative = {}
        )
    }
}