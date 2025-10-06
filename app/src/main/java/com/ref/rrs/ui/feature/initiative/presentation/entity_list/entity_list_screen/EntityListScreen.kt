package com.ref.rrs.ui.feature.initiative.presentation.entity_list.entity_list_screen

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
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.Beneficiary
import com.ref.rrs.ui.feature.initiative.domain.model.Photographer
import com.ref.rrs.ui.feature.initiative.domain.model.Volunteer
import com.ref.rrs.ui.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.ui.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.ui.feature.initiative.presentation.entity_list.entity_list_screen.components.EntityItem
import com.ref.rrs.ui.feature.initiative.presentation.entity_list.entity_list_screen.components.SearchField
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange
import kotlinx.coroutines.delay
import java.text.NumberFormat
import java.util.Locale

@Composable
fun <T> EntityListScreen(
    modifier: Modifier = Modifier,
    title: String,
    items: List<T>,
    searchHint: String = "Search",
    filterItems: (List<T>, String) -> List<T>,
    emptyMessage: String = "No items found",
    getItemId: (T) -> String,
    getItemTitle: (T) -> String,
    getItemSubtitle: (T) -> String,
    getItemAvatarRes: (T) -> Int?,
    onItemClick: (T) -> Unit,
    onAdd: () -> Unit,
    onBack: () -> Unit
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    var query by remember { mutableStateOf("") }
    var debouncedQuery by remember { mutableStateOf("") }
    val filteredItems by remember(items, debouncedQuery) {
        derivedStateOf {
            if (debouncedQuery.isBlank())
                items
            else
                filterItems(items, debouncedQuery)
        }
    }
    val nf = remember { NumberFormat.getInstance() }

    LaunchedEffect(query) {
        delay(250)
        debouncedQuery = query.trim()
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd, containerColor = RrsOrange) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "Add",
                    tint = Color.White
                )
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
                        Text("${nf.format(items.size)} total", color = RrsGray700, fontSize = 13.sp)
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
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = painterResource(R.drawable.ic_launcher_background),
                            contentDescription = null,
                            tint = RrsGray700,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(text = emptyMessage, color = RrsGray700)
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp)
                ) {
                    itemsIndexed(filteredItems, key = { _, item -> getItemId(item) }) { _, item ->
                        EntityItem(
                            onItemClick,
                            item,
                            getItemAvatarRes,
                            getItemTitle,
                            getItemSubtitle
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BeneficiariesListScreen(
    items: List<Beneficiary>,
    onOpen: (Beneficiary) -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    EntityListScreen(
        title = "Beneficiaries",
        items = items,
        filterItems = { list, query ->
            list.filter {
                it.name.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
                        || it.address.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
            }
        },
        searchHint = "Search by name or address",
        getItemId = { it.id },
        getItemTitle = { it.name },
        getItemSubtitle = { it.address },
        getItemAvatarRes = { it.image },
        onItemClick = { onOpen(it) },
        onAdd = onAdd,
        modifier = modifier,
        onBack = {}
    )
}

@Composable
fun VolunteersListScreen(
    items: List<Volunteer>,
    onOpen: (Volunteer) -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    EntityListScreen(
        title = "Volunteers",
        items = items,
        filterItems = { list, query ->
            list.filter {
                it.name.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
                        || it.role.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
            }
        },
        searchHint = "Search by name or role",
        getItemId = { it.id },
        getItemTitle = { it.name },
        getItemSubtitle = { it.role },
        getItemAvatarRes = { it.image },
        onItemClick = { onOpen(it) },
        onAdd = onAdd,
        modifier = modifier,
        onBack = {}
    )
}

@Composable
fun PhotographersListScreen(
    items: List<Photographer>,
    onOpen: (Photographer) -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    EntityListScreen(
        title = "Photographers",
        items = items,
        filterItems = { list, query ->
            list.filter { it.name.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT)) }
        },
        searchHint = "Search photographer name",
        getItemId = { it.id },
        getItemTitle = { it.name },
        getItemSubtitle = { it.status },
        getItemAvatarRes = { it.image },
        onItemClick = { onOpen(it) },
        onAdd = onAdd,
        modifier = modifier,
        onBack = {}
    )
}

/* ------------------- Sample preview data ------------------- */

private val sampleBeneficiaries = List(12) {
    Beneficiary(
        id = "b$it",
        name = listOf(
            "Ahmad Ibrahim",
            "Fatima Al-Khalil",
            "Saleh K.",
            "Mariam S.",
            "Yousef H."
        ).random(),
        address = listOf(
            "Al Zawya St.",
            "Khan Younis - St.5",
            "Rafah - Block B",
            "Gaza City - Market Rd"
        ).random(),
        delivered = (it % 3 == 0),
        image = R.drawable.reach_logo,
        phone = "",
        altPhone = "",
        notes = "",
        deliveredAt = 0L
    )
}

private val sampleVolunteers = List(8) {
    Volunteer(
        id = "v$it",
        name = listOf("Aisha", "Yousef", "Samar", "Mona").random(),
        role = listOf("Driver", "Team Lead", "Volunteer").random(),
        status = listOf("On duty", "Driving", "Ready").random(),
        image = R.drawable.reach_logo,
        phone = "",
        phoneAlt = "",
        notes = "",
        assignedMissions = emptyList()
    )
}

private val samplePhotographers = List(4) {
    Photographer(
        id = "p$it",
        name = listOf("Samar", "Rami", "Nada").random(),
        status = listOf("Assigned", "Pending").random(),
        image = R.drawable.reach_logo,
        phone = "",
        phoneAlt = "",
        notes = "",
        attachments = emptyList()
    )
}

/* ------------------- Previews ------------------- */

@Preview(showSystemUi = true)
@Composable
private fun BeneficiariesListPreview() {
    BeneficiariesListScreen(items = sampleBeneficiaries, onOpen = {}, onAdd = {})
}

@Preview(showSystemUi = true)
@Composable
private fun VolunteersListPreview() {
    VolunteersListScreen(items = sampleVolunteers, onOpen = {}, onAdd = {})
}

@Preview(showSystemUi = true)
@Composable
private fun PhotographersListPreview() {
    PhotographersListScreen(items = samplePhotographers, onOpen = {}, onAdd = {})
}