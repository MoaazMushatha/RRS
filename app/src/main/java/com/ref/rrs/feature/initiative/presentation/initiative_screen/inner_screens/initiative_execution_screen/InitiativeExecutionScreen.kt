package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen.components.DataCard
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange

/**
 * Execution screen organized into clickable data cards.
 *
 * Navigation lambdas:
 *  - onOpenReceivingList
 *  - onOpenDistributionChecklist
 *  - onOpenBeneficiariesList
 *  - onOpenVolunteersList
 *  - onOpenPhotographersList
 *  - onOpenMediaGallery
 *
 * Replace drawable IDs with your project assets where needed.
 */
@Composable
fun InitiativeExecutionScreen(
    modifier: Modifier = Modifier,
    onOpenReceivingList: () -> Unit,
    onOpenBeneficiariesList: () -> Unit,
    onOpenVolunteersList: () -> Unit,
    onOpenMediaGallery: () -> Unit,
    sharedViewModel: InitiativeScreenViewModel,
    viewModel: InitiativeExecutionScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.apply {
            onAction(InitiativeExecutionScreenAction.OnSuppliesCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeExecutionScreenAction.OnBeneficiariesCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeExecutionScreenAction.OnVolunteersCountRequested(sharedViewModel.state.value.initiative!!.id))
            onAction(InitiativeExecutionScreenAction.OnMediaEvidencesCountRequested(sharedViewModel.state.value.initiative!!.id))
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color(0xFFF6F2EC)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 16.dp, start = 16.dp, end = 16.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Execution",
                                style = MaterialTheme.typography.headlineSmall,
                                color = RrsGray900,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                "Execution & field operations — track distribution progress",
                                color = RrsGray700,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
                item {
                    DataCard(
                        title = "Receiving supplies",
                        subtitle = "Decided if they're received or not",
                        countText = "${state.suppliesCount}\nitems",
                        iconRes = R.drawable.ic_attachment,
                        accent = RrsOrange,
                        onClick = { onOpenReceivingList() }
                    )
                }

                item {
                    // Beneficiaries card (navigates to full list)
                    DataCard(
                        title = "Beneficiaries",
                        subtitle = "Verified recipients & addresses",
                        countText = "${state.beneficiariesCount}",
                        iconRes = R.drawable.ic_people,
                        accent = RrsOrange.copy(alpha = 0.9f),
                        onClick = { onOpenBeneficiariesList() }
                    )
                }

                item {
                    // Volunteers card
                    DataCard(
                        title = "Volunteers & Missions",
                        subtitle = "Teams assigned to routes",
                        countText = "${state.volunteersCount}",
                        iconRes = R.drawable.ic_people,
                        accent = RrsOrange.copy(alpha = 0.85f),
                        onClick = { onOpenVolunteersList() }
                    )
                }

                item {
                    // Media gallery
                    DataCard(
                        title = "Media & Evidence",
                        subtitle = "Photos & documents",
                        countText = "${state.mediaEvidencesCount}\nitems",
                        iconRes = R.drawable.ic_attachment,
                        accent = RrsOrange.copy(alpha = 0.75f),
                        onClick = { onOpenMediaGallery() }
                    )
                }
            }
        }
    }
}

/* ---------------- Preview ---------------- */
@Preview(showSystemUi = true)
@Composable
private fun InitiativeExecutionPreview() {
    InitiativeExecutionScreen(
        onOpenReceivingList = {},
        onOpenBeneficiariesList = {},
        onOpenVolunteersList = {},
        onOpenMediaGallery = {},
        sharedViewModel = hiltViewModel()
    )
}