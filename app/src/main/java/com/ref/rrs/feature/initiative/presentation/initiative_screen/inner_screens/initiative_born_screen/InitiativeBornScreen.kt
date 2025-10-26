package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_born_screen

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ref.rrs.feature.initiative.domain.model.Role
import com.ref.rrs.feature.initiative.domain.model.TeamMember
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_born_screen.components.TeamMemberCard
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.core.net.toUri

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
    viewModel: InitiativeBornScreenViewModel = viewModel(),
    sharedViewModel: InitiativeScreenViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val sharedState by sharedViewModel.state.collectAsStateWithLifecycle()

    val dateFormatter = SimpleDateFormat("dd MMM, yyyy", Locale.ROOT)
    val context = LocalContext.current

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
                    text = sharedState.initiative?.title ?: "",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = dateFormatter.format(sharedState.initiative?.startDate),
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodySmall
                )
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
                        Text(
                            text = "Description",
                            style = MaterialTheme.typography.titleMedium,
                            color = RrsGray900
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    item {
                        Text(
                            text = sharedState.initiative?.description ?: "",
                            maxLines = if (state.descriptionExpanded) Int.MAX_VALUE else 4,
                            overflow = TextOverflow.Ellipsis,
                            color = RrsGray700,
                            textAlign = TextAlign.Justify,
                            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                            modifier = Modifier
                                .animateContentSize(tween(durationMillis = 300))
                                .pointerInput(Unit) {
                                    detectTapGestures(
                                        onTap = { viewModel.onAction(InitiativeBornScreenAction.OnDescriptionExpandedChange) }
                                    )
                                }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Spacer(
                            modifier = Modifier
                                .height(1.dp)
                                .background(Color(0xFFF0EFEF))
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    item {
                        Text(
                            text = "Team Members",
                            style = MaterialTheme.typography.titleSmall,
                            color = RrsGray900
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    /*item {
                        TeamMemberCard(
                            modifier = Modifier
                                .fillMaxWidth(),
                            member = TeamMember(
                                id = sharedState.admin?.id ?: "",
                                name = sharedState.admin?.fullName ?: "",
                                role = Role.Coordinator,
                                image = sharedState.admin?.image ?: ""
                            ),
                            onCall = {
                                val uri = "tel:${it.phone}".toUri()
                                val intent = Intent(Intent.ACTION_DIAL, uri)
                                try {
                                    context.startActivity(intent)
                                } catch (_: Exception) {
                                    Toast.makeText(context, "Something went wrong.", Toast.LENGTH_SHORT).show()
                                }
                            },
                        )
                        Spacer(Modifier.height(8.dp))
                    }*/
                    item {
                        TeamMemberCard(
                            modifier = Modifier
                                .fillMaxWidth(),
                            member = TeamMember(
                                id = sharedState.coordinator?.id ?: "",
                                name = sharedState.coordinator?.fullName ?: "",
                                role = Role.Coordinator,
                                phone = sharedState.coordinator?.phone ?: "",
                                imageUrl = sharedState.coordinator?.image ?: ""
                            ),
                            onCall = {
                                val uri = "tel:${it.phone}".toUri()
                                val intent = Intent(Intent.ACTION_DIAL, uri)
                                try {
                                    context.startActivity(intent)
                                } catch (_: Exception) {
                                    Toast.makeText(
                                        context,
                                        "Something went wrong.",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                        )
                        Spacer(Modifier.height(8.dp))
                    }
                    item {
                        TeamMemberCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            member = TeamMember(
                                id = sharedState.executor?.id ?: "",
                                name = sharedState.executor?.fullName ?: "",
                                role = Role.Executor,
                                phone = sharedState.executor?.phone ?: "",
                                imageUrl = sharedState.executor?.image ?: ""
                            ),
                            onCall = {
                                val uri = "tel:${it.phone}".toUri()
                                val intent = Intent(Intent.ACTION_DIAL, uri)
                                try {
                                    context.startActivity(intent)
                                } catch (_: Exception) {
                                    Toast.makeText(
                                        context,
                                        "Something went wrong.",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                        )
                        Spacer(Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

//region Previews
@Preview(showSystemUi = true)
@Composable
private fun InitiativeBornScreenPreview() {
    val sampleDescription =
        "This request asks to distribute emergency food baskets to displaced families in the northern neighborhoods. " +
                "It includes a list of required supplies (rice, flour, oil), target beneficiary groups, estimated cost, suggested transportation plan and suggested media coverage. " +
                "Please review attached contracts and provide approval so the project coordinator can start procurement and logistics. This description is intentionally long to show the expandable behavior."

    RRSTheme {
        InitiativeBornScreen(
            /*initiative = Initiative(
                id = "",
                title = "Emergency Food Distribution - North Gaza",
                description = sampleDescription,
                startDate = 0L,
                endDate = 0L,
                status = "Running",
                coordinatorId = "",
                executorId = "",
            ),*/
            sharedViewModel = hiltViewModel()
        )
    }
}
//endregion