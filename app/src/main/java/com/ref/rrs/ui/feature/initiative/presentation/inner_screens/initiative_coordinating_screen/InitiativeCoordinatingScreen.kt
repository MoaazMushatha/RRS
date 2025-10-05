package com.ref.rrs.ui.feature.initiative.presentation.inner_screens.initiative_coordinating_screen

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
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
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.R
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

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

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF6F2EC),
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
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
                        /*Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = onCreateResource,
                                colors = ButtonDefaults.buttonColors(containerColor = RrsOrange)
                            ) {
                                Text("Add Resource", color = Color.White)
                            }
                            Button(
                                onClick = onOpenResources,
                                colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray)
                            ) {
                                Text("View Resources")
                            }
                        }*/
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
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Recent actions & notes",
                    color = RrsGray900,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(sampleQuickNotes) { note ->
                        QuickNoteCard(
                            note = note
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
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
                /*Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    FloatingActionButton(
                        onClick = { /* open assign sheet */ },
                        containerColor = RrsOrange
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_send),
                            contentDescription = "Assign",
                            tint = Color.White
                        )
                    }
                }*/
            }
        }
    }
}

/* ---------------- Subcomponents ---------------- */

@Composable
private fun ActionCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    iconRes: Int,
    count: Int = 0,
    accent: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(140.dp)
            .shadow(6.dp, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        color = Color.White,
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    accent,
                                    accent.copy(alpha = 0.85f)
                                )
                            )
                        )
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(iconRes),
                        contentDescription = title,
                        tint = Color.White
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(accent.copy(alpha = 0.12f))
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                ) {
                    Text("$count", color = accent, fontWeight = FontWeight.SemiBold)
                }
            }
            Column {
                Text(title, color = RrsGray900, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    subtitle,
                    color = RrsGray700,
                    fontSize = 13.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun StatPill(
    label: String,
    value: String
) {
    Box(
        modifier = Modifier
            .shadow(4.dp, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = value,
                fontWeight = FontWeight.SemiBold,
                color = RrsOrange
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                color = RrsGray700,
                fontSize = 13.sp
            )
        }
    }
}

@Composable
private fun QuickNoteCard(
    modifier: Modifier = Modifier,
    note: QuickNote
) {
    Column(
        modifier = modifier
            .width(220.dp)
            .height(200.dp)
            .shadow(6.dp, RoundedCornerShape(10.dp))
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            note.title,
            fontWeight = FontWeight.SemiBold,
            color = RrsGray900,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = note.summary,
            color = RrsGray700,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(text = note.timeAgo, color = RrsGray700, fontSize = 12.sp)
            IconButton(
                onClick = { /* open note actions */ },
                colors = IconButtonDefaults.iconButtonColors(contentColor = RrsOrange)
            ) {
                Icon(painter = painterResource(R.drawable.ic_more), contentDescription = "more")
            }
        }
    }
}

@Composable
private fun DonutProgress(
    percent: Int,
    size: Dp = 64.dp,
    stroke: Float = 10f,
    color: Color = RrsOrange,
    trackColor: Color = Color.LightGray
) {
    val clamped = percent.coerceIn(0, 100)
    val animated by animateFloatAsState(
        targetValue = clamped / 100f,
        animationSpec = tween(900, easing = FastOutSlowInEasing)
    )
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(size)) {
            val radius = size.toPx() / 2f
            val strokeWidth = stroke
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * animated,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
        Text("$percent%", fontWeight = FontWeight.Bold, color = RrsGray900, fontSize = 12.sp)
    }
}

/* ----- sample models / data ----- */

private data class QuickNote(val title: String, val summary: String, val timeAgo: String)

private val sampleQuickNotes = listOf(
    QuickNote(
        "Confirmed supplier A delivery",
        "Supplier A confirmed 200 boxes today. Truck ETA 10:00.",
        "2h"
    ),
    QuickNote(
        "Volunteer briefing completed",
        "Field volunteers briefed on distribution plan.",
        "6h"
    ),
    QuickNote("Media confirmed", "Photographers ready for day of distribution.", "1d")
)

private val sampleAttachmentsSmall = listOf(
    R.drawable.reach_logo,
    R.drawable.reach_logo,
    R.drawable.reach_logo
)

/* ------------------- Preview ------------------- */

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
