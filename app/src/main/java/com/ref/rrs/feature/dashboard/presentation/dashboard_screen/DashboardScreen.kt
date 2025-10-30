package com.ref.rrs.feature.dashboard.presentation.dashboard_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.components.InitiativeCard
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.components.SectionHeader
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    viewModel: DashboardViewModel = hiltViewModel(),
    onOpenInitiative: (Initiative) -> Unit,
    onCreateInitiative: () -> Unit,
    onEditInitiative: (Initiative) -> Unit,
    onAddUserClick: () -> Unit
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    val initiatives by viewModel.initiatives.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()
    val isAdmin by viewModel.isAdmin.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadInitiatives()
    }

    val running = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.Running } }
    val finished = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.Finished } }
    val toBeMade = remember(initiatives) { initiatives.filter { it.status == InitiativeStatus.ToBeMade } }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 16.dp)
            .background(Color(0xFFF6F2EC))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Dashboard",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = RrsGray900
                    )
                    if(isAdmin) {
                        IconButton(
                            onClick = onAddUserClick,
                            colors = IconButtonDefaults.iconButtonColors(contentColor = RrsGray900)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PersonAdd,
                                contentDescription = "Add new user"
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item { Spacer(Modifier.height(16.dp)) }

                    item { SectionHeader("Running", "${running.size} active", RrsOrange) }
                    items(running) {
                        InitiativeCard(
                            item = it,
                            onClick = { onOpenInitiative(it) },
                            onEdit = { initiative -> onEditInitiative(initiative) },
                            onDelete = { initiative -> viewModel.deleteInitiative(initiative) },
                            isCurrentUserAdmin = isAdmin
                        )
                    }

                    item { Spacer(modifier = Modifier.height(6.dp)) }

                    item { SectionHeader("Finished", "${finished.size} completed", RrsOrangeDark) }
                    items(finished) {
                        InitiativeCard(
                            item = it,
                            onClick = { onOpenInitiative(it) },
                            onEdit = { initiative -> onEditInitiative(initiative) },
                            onDelete = { initiative -> viewModel.deleteInitiative(initiative) },
                            isCurrentUserAdmin = isAdmin
                        )
                    }

                    item { Spacer(modifier = Modifier.height(6.dp)) }

                    item { SectionHeader("To Be Made", "${toBeMade.size} requests", RrsOrange.copy(alpha = 0.9f)) }
                    items(toBeMade) {
                        InitiativeCard(
                            item = it,
                            onClick = { onOpenInitiative(it) },
                            onEdit = { initiative -> onEditInitiative(initiative) },
                            onDelete = { initiative -> viewModel.deleteInitiative(initiative) },
                            isCurrentUserAdmin = isAdmin
                        )
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }
                }

                if(isAdmin) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = onCreateInitiative,
                            modifier = Modifier
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(percent = 100),
                            colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                        ) {
                            Text(
                                "Create New Initiative",
                                color = MaterialTheme.colorScheme.onPrimary,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier
                                    .padding(vertical = 12.dp)
                            )
                        }
                    }
                }
            }

            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = RrsOrange
                )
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
