package com.ref.rrs.feature.dashboard.presentation.dashboard_screen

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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.components.InitiativeCard
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.components.SectionHeader
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark





@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = hiltViewModel(),
    onOpenInitiative: (Initiative) -> Unit,
    onCreateInitiative: () -> Unit,
    onEditInitiative: (Initiative) -> Unit,
    modifier: Modifier = Modifier
) {
    val initiatives by viewModel.initiatives.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.loadInitiatives()
    }

    val running = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.Running } }
    val finished = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.Finished } }
    val toBeMade = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.ToBeMade } }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Column(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                    Text(
                        "Dashboard",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = RrsGray900
                    )
                }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item { SectionHeader("Running", "${running.size} active", RrsOrange) }
                    items(running) {
                        InitiativeCard(it,
                            onClick = { onOpenInitiative(it) },
                            onEdit = { initiative -> onEditInitiative(initiative) },
                            onDelete = { initiative -> viewModel.deleteInitiative(initiative) }
                        )
                    }

                    item { Spacer(modifier = Modifier.height(6.dp)) }

                    item { SectionHeader("Finished", "${finished.size} completed", RrsOrangeDark) }
                    items(finished) {
                        InitiativeCard(it,
                            onClick = { onOpenInitiative(it) },
                            onEdit = { initiative -> onEditInitiative(initiative) },
                            onDelete = { initiative -> viewModel.deleteInitiative(initiative) }
                        )
                    }

                    item { Spacer(modifier = Modifier.height(6.dp)) }

                    item { SectionHeader("To Be Made", "${toBeMade.size} requests", RrsOrange.copy(alpha = 0.9f)) }
                    items(toBeMade) {
                        InitiativeCard(it,
                            onClick = { onOpenInitiative(it) },
                            onEdit = { initiative -> onEditInitiative(initiative) },
                            onDelete = { initiative -> viewModel.deleteInitiative(initiative) }
                        )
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
                        Text(
                            "Create New Initiative",
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            errorMessage?.let { msg ->
                Text(
                    text = msg,
                    color = Color.Red,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(16.dp)
                )
            }
        }
    }
}
