package com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen.components.DataCard
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen.components.DonutProgress
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.launch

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
    percentComplete: Int,
    beneficiariesCount: Int,
    volunteersCount: Int,
    onOpenReceivingList: () -> Unit,
    onOpenDistributionChecklist: () -> Unit,
    onOpenBeneficiariesList: () -> Unit,
    onOpenVolunteersList: () -> Unit,
    onOpenPhotographersList: () -> Unit,
    onOpenMediaGallery: () -> Unit,
) {
    var suppliesReceived by remember { mutableStateOf(false) }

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

                        Column(horizontalAlignment = Alignment.End) {
                            DonutProgress(
                                percent = percentComplete,
                                size = 86.dp,
                                stroke = 12f,
                                color = RrsOrange,
                                trackColor = RrsOrange.copy(0.2f)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }
                item {
                    DataCard(
                        title = "Receiving supply",
                        subtitle = "Expected 3 pallets",
                        countText = if (suppliesReceived) "Received" else "Pending",
                        iconRes = R.drawable.ic_attachment,
                        accent = RrsOrange,
                        onClick = { onOpenReceivingList() }
                    )
                }

                item {
                    // Distribution checklist card
                    DataCard(
                        title = "Distribution checklist",
                        subtitle = "Batches, routes & volunteers",
                        countText = "12\ntasks",
                        iconRes = R.drawable.ic_storage,
                        accent = RrsOrange.copy(alpha = 0.95f),
                        onClick = { onOpenDistributionChecklist() }
                    )
                }

                item {
                    // Beneficiaries card (navigates to full list)
                    DataCard(
                        title = "Beneficiaries",
                        subtitle = "Verified recipients & addresses",
                        countText = "$beneficiariesCount",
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
                        countText = "$volunteersCount",
                        iconRes = R.drawable.ic_people,
                        accent = RrsOrange.copy(alpha = 0.85f),
                        onClick = { onOpenVolunteersList() }
                    )
                }

                item {
                    // Photographers
                    DataCard(
                        title = "Photographers",
                        subtitle = "Follow-ups & media delivery",
                        countText = "3",
                        iconRes = R.drawable.ic_camera,
                        accent = RrsOrange.copy(alpha = 0.8f),
                        onClick = { onOpenPhotographersList() }
                    )
                }

                item {
                    // Media gallery
                    DataCard(
                        title = "Media & Evidence",
                        subtitle = "Photos & documents",
                        countText = "18\nitems",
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
        percentComplete = 46,
        beneficiariesCount = 1200,
        volunteersCount = 24,
        onOpenReceivingList = {},
        onOpenDistributionChecklist = {},
        onOpenBeneficiariesList = {},
        onOpenVolunteersList = {},
        onOpenPhotographersList = {},
        onOpenMediaGallery = {}
    )
}