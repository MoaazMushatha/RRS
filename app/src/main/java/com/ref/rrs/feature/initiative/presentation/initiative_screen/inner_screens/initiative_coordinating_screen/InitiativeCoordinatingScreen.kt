package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components.ActionCard
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components.DonutProgress
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components.StatPill
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen.InitiativeExecutionScreenAction
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange

/**
 * Coordinating screen with action cards: Supplies, Attachments, Transportation, Photographers.
 */
@Composable
fun InitiativeCoordinatingScreen(
    modifier: Modifier = Modifier,
    onOpenSupplies: () -> Unit,
    onOpenAttachments: () -> Unit,
    onOpenTransports: () -> Unit,
    onOpenPhotographers: () -> Unit,
    sharedViewModel: InitiativeScreenViewModel,
    viewModel: InitiativeCoordinatingScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.apply {
            onAction(InitiativeCoordinatingScreenAction.OnBeneficiariesCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeCoordinatingScreenAction.OnVolunteersCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeCoordinatingScreenAction.OnSuppliesCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeCoordinatingScreenAction.OnAttachmentsCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeCoordinatingScreenAction.OnTransportsCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeCoordinatingScreenAction.OnPhotographersCountRequested(sharedViewModel.state.value.initiative!!.id))
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF6F2EC))
            .padding(top = 8.dp)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                    ) {
                        Text(
                            "Coordinating",
                            style = MaterialTheme.typography.headlineSmall,
                            color = RrsGray900,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Plan, prepare and assign — quick overview",
                            color = RrsGray700,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f),
                        horizontalAlignment = Alignment.End
                    ) {
                        StatPill(
                            label = "Beneficiaries",
                            value = "${state.beneficiariesCount}"
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        StatPill(
                            label = "Volunteers",
                            value = "${state.volunteersCount}"
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Supplies",
                            subtitle = "The supplies in the initiative",
                            iconRes = R.drawable.reach_logo,
                            count = state.suppliesCount,
                            accent = RrsOrange,
                            onClick = onOpenSupplies
                        )
                        ActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Attachments",
                            subtitle = "Media needed for the initiative",
                            iconRes = R.drawable.ic_attachment,
                            count = state.attachmentsCount,
                            accent = RrsOrange.copy(alpha = 0.9f),
                            onClick = onOpenAttachments
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Transportation",
                            subtitle = "Vehicles & routes",
                            iconRes = R.drawable.ic_truck,
                            count = state.transportsCount,
                            accent = RrsOrange.copy(alpha = 0.85f),
                            onClick = onOpenTransports
                        )
                        ActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Photographers",
                            subtitle = "Media team & licenses",
                            iconRes = R.drawable.ic_camera,
                            count = state.photographersCount,
                            accent = RrsOrange.copy(alpha = 0.8f),
                            onClick = onOpenPhotographers
                        )
                    }
                }
            }
        }
    }
}

//region Previews
@Preview(showBackground = true, widthDp = 360, heightDp = 900)
@Composable
private fun InitiativeCoordinatingPreview() {
    RRSTheme {
        InitiativeCoordinatingScreen(
            onOpenSupplies = {},
            onOpenTransports = {},
            onOpenAttachments = {},
            onOpenPhotographers = {},
            sharedViewModel = hiltViewModel()
        )
    }
}
//endregion