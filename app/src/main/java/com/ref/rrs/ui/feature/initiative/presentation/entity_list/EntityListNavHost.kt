package com.ref.rrs.ui.feature.initiative.presentation.entity_list

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.Beneficiary
import com.ref.rrs.ui.feature.initiative.domain.model.Photographer
import com.ref.rrs.ui.feature.initiative.domain.model.Volunteer
import com.ref.rrs.ui.feature.initiative.presentation.entity_list.add_edit_entity_screen.AddEditEntityScreen
import com.ref.rrs.ui.feature.initiative.presentation.entity_list.add_edit_entity_screen.EntityType
import com.ref.rrs.ui.feature.initiative.presentation.entity_list.entity_list_screen.EntityListScreen
import com.ref.rrs.ui.theme.RRSTheme
import kotlinx.serialization.Serializable
import java.util.Locale

@Composable
fun <T> EntityListNavHost(
    modifier: Modifier = Modifier,
    title: String,
    entityType: EntityType,
    items: List<T>,
    filterItems: (List<T>, String) -> List<T>,
    getItemId: (T) -> String,
    getItemTitle: (T) -> String,
    getItemSubtitle: (T) -> String,
    getItemImage: (T) -> Int,
    onBack: () -> Unit
) {
    val navController = rememberNavController()
    NavHost(
        modifier = modifier
            .fillMaxSize(),
        navController = navController,
        startDestination = Route.EntityListScreen
    ) {
        composable<Route.EntityListScreen> {
            EntityListScreen(
                title = title,
                items = items,
                filterItems = filterItems,
                getItemId = getItemId,
                getItemTitle = getItemTitle,
                getItemSubtitle = getItemSubtitle,
                getItemImage = getItemImage,
                onItemClick = {
                    navController.navigate(Route.AddEditEntityScreen(it))
                },
                onAdd = {},
                onBack = onBack
            )
        }

        composable<Route.AddEditEntityScreen<T>> {
            val item = it.toRoute<Route.AddEditEntityScreen<T>>().item

            AddEditEntityScreen(
                entityType = entityType,
                item = item,
                onPickPhoto = {},
                onSave = {},
                onDelete = {},
                onBack = { navController.navigateUp() }
            )
        }
    }
}

@Serializable
private sealed interface Route {
    @Serializable
    data object EntityListScreen : Route

    @Serializable
    data class AddEditEntityScreen<T>(
        val item: T
    ) : Route
}

@Preview
@Composable
private fun PreviewEntityListNavHost() {
    RRSTheme {
        EntityListNavHost(
            title = "Beneficiaries",
            entityType = EntityType.BENEFICIARY,
            items = List(12) {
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
            },
            getItemId = { it.id },
            getItemTitle = { it.name },
            getItemSubtitle = { it.address },
            getItemImage = { it.image!! },
            filterItems = { list, query ->
                list.filter {
                    it.name.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
                            || it.address.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
                }
            },
            onBack = { }
        )
    }
}