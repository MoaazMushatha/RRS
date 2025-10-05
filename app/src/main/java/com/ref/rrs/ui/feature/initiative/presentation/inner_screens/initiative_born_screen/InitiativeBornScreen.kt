package com.ref.rrs.ui.feature.initiative.presentation.inner_screens.initiative_born_screen

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.Availability
import com.ref.rrs.ui.feature.initiative.domain.model.Initiative
import com.ref.rrs.ui.feature.initiative.domain.model.TeamMember
import com.ref.rrs.ui.feature.initiative.presentation.inner_screens.initiative_born_screen.SAMPLE_DESCRIPTION
import com.ref.rrs.ui.feature.initiative.presentation.inner_screens.initiative_born_screen.components.TeamMemberList
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark

//region InitiativeBornScreen Composable
/**
 * InitiativeBornScreen - a clean, modern screen to display the initiative title + description
 * plus metadata, attachments and primary actions.
 *
 * Replace the sample data with your real domain model when integrating.
 */
@Composable
fun InitiativeBornScreen(
    modifier: Modifier = Modifier,
    initiative: Initiative
) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color(0xFFF6F2EC))
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .shadow(
                    elevation = 10.dp,
                    shape = RoundedCornerShape(16.dp),
                    spotColor = RrsOrangeDark
                )
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(RrsOrange, RrsOrange.copy(alpha = 0.85f)),
                        start = Offset.Zero,
                        end = Offset.Infinite
                    )
                )
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.align(Alignment.BottomStart)) {
                Text(
                    text = initiative.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = initiative.origin,
                        color = Color.White.copy(alpha = 0.9f),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Spacer(
                        modifier = Modifier
                            .width(1.dp)
                            .height(12.dp)
                            .background(Color.White.copy(alpha = 0.24f))
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = initiative.date,
                        color = Color.White.copy(alpha = 0.9f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(14.dp))
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            shadowElevation = 6.dp
        ) {
            Column(modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)) {
                LazyColumn(
                    modifier = modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MetaChip(
                                modifier = Modifier
                                    .weight(1f),
                                label = "Requested by: ${initiative.requestor}"
                            )
                            MetaChip(
                                modifier = Modifier
                                    .weight(1f),
                                label = "Origin: ${initiative.origin}"
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Description",
                            style = MaterialTheme.typography.titleMedium,
                            color = RrsGray900
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = initiative.description,
                            maxLines = if (expanded) Int.MAX_VALUE else 4,
                            overflow = TextOverflow.Ellipsis,
                            color = RrsGray700,
                            textAlign = TextAlign.Justify,
                            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                            modifier = Modifier
                                .animateContentSize(tween(durationMillis = 300))
                                .pointerInput(Unit) {
                                    detectTapGestures(onTap = { expanded = !expanded })
                                }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = if (expanded) "Tap to collapse" else "Tap to read more",
                            color = RrsOrangeDark,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier
                                .clickable { expanded = !expanded }
                                .padding(vertical = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Spacer(
                            modifier = Modifier
                                .height(1.dp)
                                .background(Color(0xFFF0EFEF))
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Team Members",
                            style = MaterialTheme.typography.titleSmall,
                            color = RrsGray900
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    item {
                        TeamMemberList(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            members = initiative.members,
                            onCall = {},
                            onMessage = {},
                            onMore = {}
                        )
                    }
                }
            }
        }
    }
}
//endregion

//region MetaChip Composable
@Composable
private fun MetaChip(
    modifier: Modifier = Modifier,
    label: String
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(RrsOrange.copy(alpha = 0.08f))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(text = label, color = RrsOrangeDark, style = MaterialTheme.typography.bodySmall)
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
private fun InitiativeBornScreenPreview() {
    val members = remember {
        listOf(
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
    }

    RRSTheme {
        InitiativeBornScreen(
            initiative = Initiative(
                title = "Emergency Food Distribution - North Gaza",
                description = SAMPLE_DESCRIPTION,
                origin = "Outer Office (USA)",
                requestor = "Relief Fund Org",
                date = "15 Sep 2025",
                members = members
            )
        )
    }
}
//endregion