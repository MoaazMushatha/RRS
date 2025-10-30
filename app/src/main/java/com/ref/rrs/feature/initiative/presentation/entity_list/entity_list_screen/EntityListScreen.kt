package com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ref.rrs.R
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.initiative.presentation.entity_list.EntityListNavHostViewModel
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.AddEditEntityScreenViewModel
import com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen.components.EntityItem
import com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen.components.SearchField
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import kotlinx.coroutines.delay
import java.text.NumberFormat
import java.util.Locale

@Composable
private fun <T> EntityListScreen(
    modifier: Modifier = Modifier,
    title: String,
    items: List<T>,
    searchHint: String = "Search",
    filterItems: (List<T>, String) -> List<T>,
    emptyMessage: String = "No items found",
    getItemId: (T) -> String,
    getItemTitle: (T) -> String,
    getItemSubtitle: (T) -> String,
    getItemImageUrl: (T) -> String,
    onItemClick: (T) -> Unit,
    onAdd: () -> Unit,
    onBack: () -> Unit,
    viewModel: EntityListScreenViewModel,
    initiativeScreenViewModel: InitiativeScreenViewModel
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    val state by viewModel.state.collectAsStateWithLifecycle()
    val sharedState by initiativeScreenViewModel.state.collectAsStateWithLifecycle()

    var query by remember { mutableStateOf("") }
    val filteredItems by remember(items, state.query) {
        derivedStateOf {
            if (query.isBlank())
                items
            else
                filterItems(items, state.query)
        }
    }
    val nf = remember { NumberFormat.getInstance() }

    LaunchedEffect(query) {
        delay(250)
        viewModel.onAction(EntityListScreenAction.OnQueryChange(query.trim()))
    }

    if (state.loading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF6F2EC)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = RrsOrange)
        }
    } else {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            floatingActionButton = {
                if (
                    sharedState.initiative!!.status == InitiativeStatus.Running.name
                    && ((title == "Photographers" && state.currentUserId == sharedState.initiative!!.coordinatorId)
                            || ((title == "Beneficiaries" || title == "Volunteers") && state.currentUserId == sharedState.initiative!!.executorId))
                ) {
                    FloatingActionButton(onClick = onAdd, containerColor = RrsOrange) {
                        Icon(
                            painter = painterResource(R.drawable.ic_add),
                            contentDescription = "Add",
                            tint = Color.White
                        )
                    }
                }
            },
            containerColor = Color(0xFFF6F2EC)
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .padding(horizontal = 16.dp)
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
                        Column {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.headlineMedium,
                                color = RrsGray900,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "${nf.format(items.size)} total",
                                color = RrsGray700,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SearchField(
                        query = query,
                        onQueryChange = { query = it },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        placeholder = searchHint,
                        leadingIconRes = R.drawable.ic_search
                    )
                }

                Spacer(Modifier.height(12.dp))

                if (filteredItems.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = emptyMessage, color = RrsGray700)
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp)
                    ) {
                        items(filteredItems, key = { item -> getItemId(item) }) { item ->
                            EntityItem(
                                onItemClick = {
                                    if (
                                        sharedState.initiative!!.status == InitiativeStatus.Running.name
                                        && ((title == "Photographers" && state.currentUserId == sharedState.initiative!!.coordinatorId)
                                                || ((title == "Beneficiaries" || title == "Volunteers") && state.currentUserId == sharedState.initiative!!.executorId))
                                    ) {
                                        onItemClick(it)
                                    }
                                },
                                item,
                                getItemImageUrl,
                                getItemTitle,
                                getItemSubtitle
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PhotographersListScreen(
    onOpen: (Entity.Photographer) -> Unit,
    onAdd: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    initiativeScreenViewModel: InitiativeScreenViewModel,
    sharedViewModel: EntityListNavHostViewModel
) {
    val viewModel = hiltViewModel<EntityListScreenViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onAction(
            EntityListScreenAction.OnPhotographersRequested(
                initiativeScreenViewModel.state.value.initiative!!.id
            )
        )
    }

    LaunchedEffect(sharedViewModel.navigateUpObject) {
        sharedViewModel.navigateUpObject?.let { navigateUpObject ->
            when (navigateUpObject.purpose) {
                AddEditEntityScreenViewModel.UiAction.NavigateUp.NavigateUpPurpose.AddEntity -> {
                    val newItems = listOf(navigateUpObject.entity) + state.items
                    viewModel.onAction(EntityListScreenAction.OnItemsChange(newItems))
                }

                AddEditEntityScreenViewModel.UiAction.NavigateUp.NavigateUpPurpose.DeleteEntity -> {
                    val newItems = state.items
                        .toMutableList()
                        .apply {
                            removeIf { it.id == navigateUpObject.entity.id }
                        }.toList()
                    viewModel.onAction(EntityListScreenAction.OnItemsChange(newItems))
                }
            }
        }
    }

    EntityListScreen(
        title = "Photographers",
        items = state.items,
        filterItems = { list, query ->
            list.filter { it.name.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT)) }
        },
        searchHint = "Search photographer name",
        getItemId = { it.id },
        getItemTitle = { it.name },
        getItemSubtitle = { "" },
        getItemImageUrl = { it.imageUrl },
        onItemClick = { onOpen((it as Entity.Photographer)) },
        onAdd = onAdd,
        modifier = modifier,
        onBack = onBack,
        viewModel = viewModel,
        initiativeScreenViewModel = initiativeScreenViewModel
    )
}

@Composable
fun BeneficiariesListScreen(
    onOpen: (Entity.Beneficiary) -> Unit,
    onAdd: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    initiativeScreenViewModel: InitiativeScreenViewModel,
    sharedViewModel: EntityListNavHostViewModel
) {
    val viewModel = hiltViewModel<EntityListScreenViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onAction(
            EntityListScreenAction.OnBeneficiariesRequested(
                initiativeScreenViewModel.state.value.initiative!!.id
            )
        )
    }

    LaunchedEffect(sharedViewModel.navigateUpObject) {
        sharedViewModel.navigateUpObject?.let { navigateUpObject ->
            when (navigateUpObject.purpose) {
                AddEditEntityScreenViewModel.UiAction.NavigateUp.NavigateUpPurpose.AddEntity -> {
                    val newItems = listOf(navigateUpObject.entity) + state.items
                    viewModel.onAction(EntityListScreenAction.OnItemsChange(newItems))
                }

                AddEditEntityScreenViewModel.UiAction.NavigateUp.NavigateUpPurpose.DeleteEntity -> {
                    val newItems = state.items
                        .toMutableList()
                        .apply {
                            removeIf { it.id == navigateUpObject.entity.id }
                        }.toList()
                    viewModel.onAction(EntityListScreenAction.OnItemsChange(newItems))
                }
            }
        }
    }

    EntityListScreen(
        title = "Beneficiaries",
        items = state.items,
        filterItems = { list, query ->
            (list as List<Entity.Beneficiary>).filter {
                it.name.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
                        || it.address.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
            }
        },
        searchHint = "Search by name or address",
        getItemId = { (it as Entity.Beneficiary).id },
        getItemTitle = { it.name },
        getItemSubtitle = { (it as Entity.Beneficiary).address },
        getItemImageUrl = { it.imageUrl },
        onItemClick = { onOpen((it as Entity.Beneficiary)) },
        onAdd = onAdd,
        modifier = modifier,
        onBack = onBack,
        viewModel = viewModel,
        initiativeScreenViewModel = initiativeScreenViewModel
    )
}

@Composable
fun VolunteersListScreen(
    onOpen: (Entity.Volunteer) -> Unit,
    onAdd: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    initiativeScreenViewModel: InitiativeScreenViewModel,
    sharedViewModel: EntityListNavHostViewModel
) {
    val viewModel = hiltViewModel<EntityListScreenViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onAction(
            EntityListScreenAction.OnVolunteersRequested(
                initiativeScreenViewModel.state.value.initiative!!.id
            )
        )
    }

    LaunchedEffect(sharedViewModel.navigateUpObject) {
        sharedViewModel.navigateUpObject?.let { navigateUpObject ->
            when (navigateUpObject.purpose) {
                AddEditEntityScreenViewModel.UiAction.NavigateUp.NavigateUpPurpose.AddEntity -> {
                    val newItems = listOf(navigateUpObject.entity) + state.items
                    viewModel.onAction(EntityListScreenAction.OnItemsChange(newItems))
                }

                AddEditEntityScreenViewModel.UiAction.NavigateUp.NavigateUpPurpose.DeleteEntity -> {
                    val newItems = state.items
                        .toMutableList()
                        .apply {
                            removeIf { it.id == navigateUpObject.entity.id }
                        }.toList()
                    viewModel.onAction(EntityListScreenAction.OnItemsChange(newItems))
                }
            }
        }
    }

    EntityListScreen(
        title = "Volunteers",
        items = state.items,
        filterItems = { list, query ->
            (list as List<Entity.Volunteer>).filter {
                it.name.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
                        || it.role.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
            }
        },
        searchHint = "Search by name or role",
        getItemId = { it.id },
        getItemTitle = { it.name },
        getItemSubtitle = { (it as Entity.Volunteer).role },
        getItemImageUrl = { it.imageUrl },
        onItemClick = { onOpen((it as Entity.Volunteer)) },
        onAdd = onAdd,
        modifier = modifier,
        onBack = onBack,
        viewModel = viewModel,
        initiativeScreenViewModel = initiativeScreenViewModel
    )
}

/* ------------------- Previews ------------------- */

@Preview(showSystemUi = true)
@Composable
private fun BeneficiariesListPreview() {
    BeneficiariesListScreen(
        onOpen = {},
        onAdd = {},
        onBack = {},
        initiativeScreenViewModel = hiltViewModel(),
        sharedViewModel = viewModel()
    )
}

@Preview(showSystemUi = true)
@Composable
private fun VolunteersListPreview() {
    VolunteersListScreen(
        onOpen = {},
        onAdd = {},
        onBack = {},
        initiativeScreenViewModel = hiltViewModel(),
        sharedViewModel = viewModel()
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PhotographersListPreview() {
    PhotographersListScreen(
        onOpen = {},
        onAdd = {},
        onBack = {},
        initiativeScreenViewModel = hiltViewModel(),
        sharedViewModel = viewModel()
    )
}