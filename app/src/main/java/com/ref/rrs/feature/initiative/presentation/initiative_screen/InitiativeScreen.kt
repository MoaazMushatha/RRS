package com.ref.rrs.feature.initiative.presentation.initiative_screen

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.presentation.NavigationDestination
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.initiative_screen.components.HorizontalStepper
import com.ref.rrs.feature.initiative.presentation.initiative_screen.components.Step
import com.ref.rrs.feature.initiative.presentation.initiative_screen.components.StepStatus
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_born_screen.InitiativeBornScreen
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.InitiativeCoordinatingScreen
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen.InitiativeExecutionScreen
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

//region InitiativeScreen Composable
@Composable
fun InitiativeScreen(
    modifier: Modifier = Modifier,
    viewModel: InitiativeScreenViewModel,
    onBack: () -> Unit,
    onOpenDestination: (NavigationDestination) -> Unit
) {
    setStatusBarColor(color = Color(0xFFF6F2EC))
    setNavigationBarColor(color = Color(0xFFEFEADF))

    val state by viewModel.state.collectAsStateWithLifecycle()

    val steps = listOf(
        Step(
            title = "Born",
            status = StepStatus.Current,
            onClick = { viewModel.onAction(InitiativeScreenAction.OnSelectedIndexChange(0)) }
        ),
        Step(
            title = "Coordinating",
            status = StepStatus.Coming,
            onClick = { viewModel.onAction(InitiativeScreenAction.OnSelectedIndexChange(1)) }
        ),
        Step(
            title = "Execution",
            status = StepStatus.Coming,
            onClick = { viewModel.onAction(InitiativeScreenAction.OnSelectedIndexChange(2)) }
        )
    )

    LaunchedEffect(Unit) {
        val currentStepIndex = steps.indexOfFirst { it.status == StepStatus.Current }
        val selectedIndex = if (currentStepIndex < 0) 0 else currentStepIndex
        viewModel.onAction(InitiativeScreenAction.OnSelectedIndexChange(selectedIndex))
    }

    val pagerState =
        rememberPagerState(initialPage = state.selectedIndex, pageCount = { steps.size })
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(state.selectedIndex) {
        pagerState.animateScrollToPage(state.selectedIndex)
    }

    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }
            .distinctUntilChanged()
            .collect { page ->
                viewModel.onAction(InitiativeScreenAction.OnSelectedIndexChange(page))
            }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF6F2EC)
    ) { innerPadding ->
        if (state.loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = RrsOrange
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(top = 24.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_backward),
                            contentDescription = "Go bock"
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Dashboard",
                        color = RrsGray900,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalStepper(
                    modifier = Modifier
                        .fillMaxWidth(),
                    steps = steps,
                    completeColor = RrsOrange,
                    incompleteColor = RrsOrange.copy(0.3f),
                    titleColor = RrsGray900,
                    selectedIndex = state.selectedIndex,
                    onSelectedIndexChange = {
                        viewModel.onAction(
                            InitiativeScreenAction.OnSelectedIndexChange(
                                it
                            )
                        )
                    }
                )
                Spacer(
                    modifier = Modifier
                        .height(1.dp)
                        .background(MaterialTheme.colorScheme.outline)
                )
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) { page ->
                    when (page) {
                        0 -> InitiativeBornScreen(sharedViewModel = viewModel)

                        1 -> InitiativeCoordinatingScreen(
                            onOpenSupplies = { onOpenDestination(NavigationDestination.Coordinating.Supplies) },
                            onOpenAttachments = { onOpenDestination(NavigationDestination.Coordinating.Attachments) },
                            onOpenTransports = { onOpenDestination(NavigationDestination.Coordinating.Transports) },
                            onOpenPhotographers = { onOpenDestination(NavigationDestination.Coordinating.Photographers) },
                            sharedViewModel = viewModel
                        )

                        2 -> InitiativeExecutionScreen(
                            onOpenReceivingList = { onOpenDestination(NavigationDestination.Execution.ReceivingSupply) },
                            onOpenVolunteersList = { onOpenDestination(NavigationDestination.Execution.VolunteersMissions) },
                            onOpenMediaGallery = { onOpenDestination(NavigationDestination.Execution.MediaEvidences) },
                            onOpenBeneficiariesList = { onOpenDestination(NavigationDestination.Execution.Beneficiaries) },
                            sharedViewModel = viewModel
                        )

                        else -> Box(modifier = Modifier.fillMaxSize())
                    }
                }
                BottomStageNavigation(
                    currentIndex = state.selectedIndex,
                    total = steps.size,
                    title = steps.getOrNull(state.selectedIndex)?.title ?: "",
                    onPrev = {
                        coroutineScope.launch {
                            viewModel.onAction(InitiativeScreenAction.OnSelectedIndexChange(state.selectedIndex - 1))
                            val prev = (state.selectedIndex).coerceAtLeast(0)
                            pagerState.animateScrollToPage(prev)
                        }
                    },
                    onNext = {
                        coroutineScope.launch {
                            viewModel.onAction(InitiativeScreenAction.OnSelectedIndexChange(state.selectedIndex + 1))
                            val next = (state.selectedIndex).coerceAtMost(steps.size - 1)
                            pagerState.animateScrollToPage(next)
                        }
                    }
                )
            }
        }
    }
}
//endregion

//region BottomStageNavigation Composable
@Composable
private fun BottomStageNavigation(
    currentIndex: Int,
    total: Int,
    title: String,
    onPrev: () -> Unit,
    onNext: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
        color = Color(0xFFEFEADF)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onPrev,
                enabled = currentIndex > 0
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_backward),
                    contentDescription = "Previous",
                    tint = if (currentIndex > 0) RrsOrange else RrsGray700
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = title, color = RrsOrange, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "Stage ${currentIndex + 1} of $total",
                    color = RrsGray700,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            IconButton(
                onClick = onNext,
                enabled = currentIndex < total - 1
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_forward),
                    contentDescription = "Next",
                    tint = if (currentIndex < total - 1) RrsOrange else RrsGray700
                )
            }
        }
    }
}
//endregion

//region Previews
@Preview(showSystemUi = true)
@Composable
private fun InitiativeScreenPreview() {
    RRSTheme {
        InitiativeScreen(
            onBack = {},
            onOpenDestination = {},
            viewModel = hiltViewModel()
        )
    }
}
//endregion