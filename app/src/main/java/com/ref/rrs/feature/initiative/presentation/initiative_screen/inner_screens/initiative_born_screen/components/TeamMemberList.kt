package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_born_screen.components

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.ref.rrs.R
import com.ref.rrs.feature.initiative.domain.model.Role
import com.ref.rrs.feature.initiative.domain.model.TeamMember
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange

//region TeamMemberCard Composable
@Composable
fun TeamMemberCard(
    modifier: Modifier = Modifier,
    member: TeamMember,
    onCall: (TeamMember) -> Unit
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
                        .background(RrsOrange.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    if(member.imageUrl.isNotBlank()) {
                        AsyncImage(
                            model = member.imageUrl,
                            contentDescription = "${member.name} image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = "Placeholder image",
                            tint = RrsOrange,
                            modifier = Modifier
                                .size(30.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(
                    modifier = Modifier
                        .weight(1f)
                ) {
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
                        text = member.role.name,
                        color = RrsGray700,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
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
    onCall: (TeamMember) -> Unit
) {
    Column(
        modifier = modifier
            .padding(top = 10.dp, bottom = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        members.forEach { member ->
            TeamMemberCard(
                member = TeamMember(
                    id = member.id,
                    name = member.name,
                    role = member.role,
                    phone = member.phone,
                    imageUrl = member.imageUrl,
                ),
                onCall = onCall,
            )
        }
        Spacer(modifier = Modifier)
    }
}
//endregion

//region Previews
@Preview(showSystemUi = true)
@Composable
private fun TeamMemberCardPreview() {
    val mock = TeamMember(
        id = "",
        name = "Aisha Al-Masri",
        role = Role.Coordinator,
        phone = "0591234567",
        imageUrl = ""
    )

    TeamMemberCard(
        member = mock,
        onCall = {},
    )
}

@Preview(showSystemUi = true)
@Composable
private fun TeamMemberListPreview() {
    val list = remember {
        listOf(
            TeamMember(
                id = "",
                name = "Aisha Al-Masri",
                role = Role.Admin,
                phone = "0591234567",
                imageUrl = ""
            ),
            TeamMember(
                id = "",
                name = "Yousef N.",
                role = Role.Coordinator,
                phone = "1591234567",
                imageUrl = ""
            ),
            TeamMember(
                id = "",
                name = "Samar H.",
                role = Role.Executor,
                phone = "3591234567",
                imageUrl = ""
            )
        )
    }
    RRSTheme {
        TeamMemberList(
            modifier = Modifier
                .fillMaxSize(),
            members = list,
            onCall = {},
        )
    }
}
//endregion