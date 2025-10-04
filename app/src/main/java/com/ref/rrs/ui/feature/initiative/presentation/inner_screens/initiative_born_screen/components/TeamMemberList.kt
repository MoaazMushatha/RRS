package com.ref.rrs.ui.feature.initiative.presentation.inner_screens.initiative_born_screen.components

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.Availability
import com.ref.rrs.ui.feature.initiative.domain.model.TeamMember
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlin.collections.forEach

//region TeamMemberCard Composable
/**
 * TeamMemberCard
 *
 * @param member data of the member wanted to show on the list
 * @param onCall lambda when call icon tapped
 * @param onMessage lambda when message icon tapped
 * @param onMore lambda for overflow menu (⋮)
 */
@Composable
fun TeamMemberCard(
    modifier: Modifier = Modifier,
    member: TeamMember,
    onCall: (TeamMember) -> Unit,
    onMessage: (TeamMember) -> Unit,
    onMore: (TeamMember) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier
                    .weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .shadow(6.dp, CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    member.image?.let {
                        Image(
                            painter = painterResource(id = it),
                            contentDescription = "${member.name} image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = member.name,
                        color = RrsGray900,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = member.role,
                        color = RrsGray700,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(availabilityColor(member.availability))
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when (member.availability) {
                                Availability.Available -> "Available"
                                Availability.Busy -> "Busy"
                                Availability.Offline -> "Offline"
                                Availability.OnLeave -> "On leave"
                            },
                            color = RrsGray700,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(
                    onClick = { onCall(member) },
                    modifier = Modifier
                        .size(30.dp)
                        .semantics { contentDescription = "Call ${member.name}" },
                    shape = CircleShape
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_call),
                        contentDescription = null,
                        tint = RrsOrange
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                IconButton(
                    onClick = { onMessage(member) },
                    modifier = Modifier
                        .size(30.dp)
                        .semantics { contentDescription = "Message ${member.name}" },
                    shape = CircleShape
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_chat),
                        contentDescription = null,
                        tint = RrsOrangeDark
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                IconButton(
                    onClick = { onMore(member) },
                    modifier = Modifier
                        .size(30.dp)
                        .semantics { contentDescription = "More actions" },
                    shape = CircleShape
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_more),
                        contentDescription = "More",
                        tint = RrsGray700
                    )
                }
            }
        }
    }
}
//endregion

//region TeamMemberList Composable
/**
 * TeamMemberList — example list that shows multiple TeamMemberCard
 */
@Composable
fun TeamMemberList(
    modifier: Modifier = Modifier,
    members: List<TeamMember>,
    onCall: (TeamMember) -> Unit,
    onMessage: (TeamMember) -> Unit,
    onMore: (TeamMember) -> Unit
) {
    Column(
        modifier = modifier
            .padding(top = 10.dp, bottom = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        members.forEach { member ->
            TeamMemberCard(
                member = TeamMember(
                    name = member.name,
                    role = member.role,
                    image = member.image,
                    availability = member.availability
                ),
                onCall = onCall,
                onMessage = onMessage,
                onMore = onMore
            )
        }
        Spacer(modifier = Modifier)
    }
}
//endregion

//region Helper methods
private fun availabilityColor(av: Availability): Color = when (av) {
    Availability.Available -> RrsOrange
    Availability.Busy -> Color.Red
    Availability.Offline -> Color.Gray
    Availability.OnLeave -> RrsOrange.copy(alpha = 0.6f)
}
//endregion

//region Previews
@Preview(showSystemUi = true)
@Composable
private fun TeamMemberCardPreview() {
    val mock = TeamMember(
        name = "Aisha Al-Masri",
        role = "Field Coordinator",
        image = R.drawable.reach_logo,
        availability = Availability.Available
    )

    TeamMemberCard(
        member = mock,
        onCall = {},
        onMessage = {},
        onMore = {}
    )
}

@Preview(showSystemUi = true)
@Composable
private fun TeamMemberListPreview() {
    val list = remember {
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
        TeamMemberList(
            modifier = Modifier
                .fillMaxSize(),
            members = list,
            onCall = {},
            onMessage = {},
            onMore = {}
        )
    }
}
//endregion