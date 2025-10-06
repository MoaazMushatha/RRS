package com.ref.rrs.ui.feature.initiative.presentation.initiative_screen

import android.app.Activity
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowInsetsControllerCompat
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.Availability
import com.ref.rrs.ui.feature.initiative.domain.model.Initiative
import com.ref.rrs.ui.feature.initiative.domain.model.TeamMember
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.components.HorizontalStepper
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.components.Step
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.components.StepStatus
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_born_screen.InitiativeBornScreen
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.InitiativeCoordinatingScreen
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen.InitiativeExecutionScreen
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_report_screen.InitiativeReportScreen
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

//region InitiativeScreen Composable
@Composable
fun InitiativeScreen(
    modifier: Modifier = Modifier
) {
    SetStatusBarColor(color = Color(0xFFF6F2EC))
    SetNavigationBarColor(color = Color(0xFFEFEADF))

    var selectedIndex by remember { mutableIntStateOf(0) }

    val steps = listOf(
        Step(
            title = "Born",
            status = StepStatus.Completed,
            onClick = { selectedIndex = 0 }
        ),
        Step(
            title = "Coordinating",
            status = StepStatus.Completed,
            onClick = { selectedIndex = 1 }
        ),
        Step(
            title = "Execution",
            status = StepStatus.Current,
            onClick = { selectedIndex = 2 }
        )/*,
        Step(
            title = "Report",
            status = StepStatus.Coming,
            onClick = { selectedIndex = 3 }
        )*/
    )

    LaunchedEffect(Unit) {
        val currentStepIndex = steps.indexOfFirst { it.status == StepStatus.Current }
        selectedIndex = if(currentStepIndex < 0) 0 else currentStepIndex
    }

    val pagerState = rememberPagerState(initialPage = selectedIndex, pageCount = { steps.size })
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(selectedIndex) {
        pagerState.animateScrollToPage(selectedIndex)
    }

    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }
            .distinctUntilChanged()
            .collect { page -> selectedIndex = page }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF6F2EC)
    ) { innerPadding ->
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
                    onClick = {

                    }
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
                selectedIndex = selectedIndex,
                onSelectedIndexChange = { selectedIndex = it }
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
                    0 -> InitiativeBornScreen(
                        initiative = Initiative(
                            title = "Emergency Food Distribution - North Gaza",
                            description = SAMPLE_DESCRIPTION,
                            origin = "Outer Office (USA)",
                            requestor = "Relief Fund Org",
                            date = "15 Sep 2025",
                            members = listOf(
                                TeamMember(
                                    name = "Aisha Al-Masri",
                                    role = "Field Coordinator",
                                    image = R.drawable.reach_logo,
                                    availability = Availability.Available
                                ),
                                TeamMember(
                                    name = "Yousef N.",
                                    role = "Project Coordinator",
                                    image = R.drawable.reach_logo,
                                    availability = Availability.Busy,
                                ),
                                TeamMember(
                                    name = "Samar H.",
                                    role = "Photographer",
                                    image = R.drawable.reach_logo,
                                    availability = Availability.Offline,
                                )
                            )
                        )
                    )
                    1 -> InitiativeCoordinatingScreen(
                        onOpenResources = {},
                        onOpenAttachments = {},
                        onOpenTransport = {},
                        onOpenPhotographers = {}
                    )
                    2 -> InitiativeExecutionScreen(
                        percentComplete = 37,
                        beneficiariesCount = 2400,
                        volunteersCount = 7,
                        onOpenDistributionChecklist = {},
                        onOpenReceivingList = {},
                        onOpenVolunteersList = {},
                        onOpenMediaGallery = {},
                        onOpenBeneficiariesList = {},
                        onOpenPhotographersList = {}
                    )
                    3 -> InitiativeReportScreen()
                    else -> Box(modifier = Modifier.fillMaxSize())
                }
            }
            BottomStageNavigation(
                currentIndex = selectedIndex,
                total = steps.size,
                title = steps.getOrNull(selectedIndex)?.title ?: "",
                onPrev = {
                    coroutineScope.launch {
                        selectedIndex--
                        val prev = (selectedIndex).coerceAtLeast(0)
                        pagerState.animateScrollToPage(prev)
                    }
                },
                onNext = {
                    coroutineScope.launch {
                        selectedIndex++
                        val next = (selectedIndex).coerceAtMost(steps.size - 1)
                        pagerState.animateScrollToPage(next)
                    }
                }
            )
        }
    }
}

@Composable
private fun SetStatusBarColor(color: Color, darkIcons: Boolean = true) {
    val view = LocalView.current
    if(!view.isInEditMode) {
        val window = (view.context as Activity).window
        SideEffect { 
            window.apply {
                statusBarColor = color.toArgb()
                WindowInsetsControllerCompat(window, view).isAppearanceLightStatusBars = darkIcons
            }
        }
    }
}

@Composable
private fun SetNavigationBarColor(color: Color, darkIcons: Boolean = true) {
    val view = LocalView.current
    if(!view.isInEditMode) {
        val window = (view.context as Activity).window
        SideEffect {
            window.apply {
                navigationBarColor = color.toArgb()
                WindowInsetsControllerCompat(window, view).isAppearanceLightNavigationBars = darkIcons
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

//region Constants
private const val SAMPLE_DESCRIPTION =
    "This request asks to distribute emergency food baskets to displaced families in the northern neighborhoods. " +
            "It includes a list of required supplies (rice, flour, oil), target beneficiary groups, estimated cost, suggested transportation plan and suggested media coverage. " +
            "Please review attached contracts and provide approval so the project coordinator can start procurement and logistics. This description is intentionally long to show the expandable behavior."
//endregion

//region Previews
@Preview(showSystemUi = true)
@Composable
private fun InitiativeScreenPreview() {
    RRSTheme {
        InitiativeScreen()
    }
}
//endregion