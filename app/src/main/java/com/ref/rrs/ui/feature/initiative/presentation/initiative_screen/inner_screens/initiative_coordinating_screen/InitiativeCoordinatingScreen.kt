package com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.CoordinatingNote
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components.ActionCard
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components.CoordinatingNoteCard
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components.DonutProgress
import com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components.StatPill
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange

/**
 * Coordinating screen with action cards: Resources, Attachments, Transportation, Photographers.
 * Replace sample data and callbacks with your real ViewModel wiring.
 */
@Composable
fun InitiativeCoordinatingScreen(
    modifier: Modifier = Modifier,
    onOpenResources: () -> Unit,
    onOpenAttachments: () -> Unit,
    onOpenTransport: () -> Unit,
    onOpenPhotographers: () -> Unit,
) {
    val beneficiaries = 1200
    val volunteers = 24
    val suppliesReadyPercent = 72
    val attachmentsCount = 18
    val transports = 5
    val photographers = 3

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
                            value = "$beneficiaries"
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        StatPill(
                            label = "Volunteers",
                            value = "$volunteers"
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .shadow(6.dp, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp)
                            .padding(horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                            ) {
                                Text(
                                    text = "Supplies readiness",
                                    color = RrsGray900,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "$suppliesReadyPercent% ready • 360 / 500 items",
                                    color = RrsGray700,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            DonutProgress(
                                percent = suppliesReadyPercent,
                                size = 88.dp,
                                stroke = 12f,
                                color = RrsOrange,
                                trackColor = Color(0xFFF3F3F5)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {

                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (suppliesReadyPercent == 100) RrsOrange else Color.LightGray
                            ),
                        ) {
                            Text(
                                text = "Ready for Execution"
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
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
                            title = "Resources",
                            subtitle = "Supplies, contracts, budgets",
                            iconRes = R.drawable.reach_logo,
                            count = 27,
                            accent = RrsOrange,
                            onClick = onOpenResources
                        )
                        ActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Attachments",
                            subtitle = "Contracts & media",
                            iconRes = R.drawable.ic_attachment,
                            count = attachmentsCount,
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
                            count = transports,
                            accent = RrsOrange.copy(alpha = 0.85f),
                            onClick = onOpenTransport
                        )
                        ActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Photographers",
                            subtitle = "Media team & licenses",
                            iconRes = R.drawable.ic_camera,
                            count = photographers,
                            accent = RrsOrange.copy(alpha = 0.8f),
                            onClick = onOpenPhotographers
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Recent actions & notes",
                    color = RrsGray900,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(sampleCoordinatingNotes) { note ->
                        CoordinatingNoteCard(
                            note = note
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Recent attachments",
                    color = RrsGray900,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(sampleAttachmentsSmall) { res ->
                        Box(
                            modifier = Modifier
                                .size(110.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFF3F3F5))
                                .clickable { /* open */ }
                        ) {
                            Image(
                                painter = painterResource(res),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}

//region Constants
private val sampleCoordinatingNotes = listOf(
    CoordinatingNote(
        title = "Confirmed supplier A delivery",
        summary = "Supplier A confirmed 200 boxes today. Truck ETA 10:00.",
        timeAgo = "2h"
    ),
    CoordinatingNote(
        title = "Volunteer briefing completed",
        summary = "Field volunteers briefed on distribution plan.",
        timeAgo = "6h"
    ),
    CoordinatingNote(
        title = "Media confirmed",
        summary = "Photographers ready for day of distribution.",
        timeAgo = "1d"
    )
)
private val sampleAttachmentsSmall = listOf(
    R.drawable.ic_launcher_background,
    R.drawable.ic_launcher_background,
    R.drawable.ic_launcher_background
)
//endregion

//region Previews
@Preview(showBackground = true, widthDp = 360, heightDp = 900)
@Composable
private fun InitiativeCoordinatingPreview() {
    RRSTheme {
        InitiativeCoordinatingScreen(
            onOpenResources = {},
            onOpenTransport = {},
            onOpenAttachments = {},
            onOpenPhotographers = {}
        )
    }
}
//endregion