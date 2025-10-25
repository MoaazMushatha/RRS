package com.ref.rrs.feature.initiative.presentation.entity_list

import android.net.Uri
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.savedstate.SavedState
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.AddEditEntityScreen
import com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen.BeneficiariesListScreen
import com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen.PhotographersListScreen
import com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen.VolunteersListScreen
import com.ref.rrs.feature.initiative.presentation.entity_list.util.EntityType
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.ui.theme.RRSTheme
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.reflect.typeOf

@Composable
fun EntityListNavHost(
    modifier: Modifier = Modifier,
    entityType: EntityType,
    onBack: () -> Unit,
    initiativeScreenViewModel: InitiativeScreenViewModel,
    viewModel: EntityListNavHostViewModel = viewModel()
) {
    val navController = rememberNavController()
    NavHost(
        modifier = modifier
            .fillMaxSize(),
        navController = navController,
        startDestination = Route.EntityListScreen
    ) {
        composable<Route.EntityListScreen> {
            when (entityType) {
                EntityType.BENEFICIARY -> {
                    BeneficiariesListScreen(
                        onOpen = {
                            viewModel.entity = it
                            navController.navigate(Route.AddEditEntityScreen)
                        },
                        onAdd = {
                            viewModel.entity = null
                            navController.navigate(Route.AddEditEntityScreen)
                        },
                        onBack = onBack,
                        initiativeScreenViewModel = initiativeScreenViewModel,
                        sharedViewModel = viewModel
                    )
                }

                EntityType.VOLUNTEER -> {
                    VolunteersListScreen(
                        onOpen = {
                            viewModel.entity = it
                            navController.navigate(Route.AddEditEntityScreen)
                        },
                        onAdd = {
                            viewModel.entity = null
                            navController.navigate(Route.AddEditEntityScreen)
                        },
                        onBack = onBack,
                        initiativeScreenViewModel = initiativeScreenViewModel,
                        sharedViewModel = viewModel
                    )
                }

                EntityType.PHOTOGRAPHER -> {
                    PhotographersListScreen(
                        onOpen = {
                            viewModel.entity = it
                            navController.navigate(Route.AddEditEntityScreen)
                        },
                        onAdd = {
                            viewModel.entity = null
                            navController.navigate(Route.AddEditEntityScreen)
                        },
                        onBack = onBack,
                        initiativeScreenViewModel = initiativeScreenViewModel,
                        sharedViewModel = viewModel
                    )
                }
            }
        }

        composable<Route.AddEditEntityScreen> {
            AddEditEntityScreen(
                entityType = entityType,
                onBack = {
                    viewModel.navigateUpObject = it
                    navController.navigateUp()
                },
                initiativeScreenViewModel = initiativeScreenViewModel,
                sharedViewModel = viewModel
            )
        }
    }
}

@Serializable
private sealed interface Route {
    @Serializable
    data object EntityListScreen : Route

    @Serializable
    data object AddEditEntityScreen : Route
}

@Preview
@Composable
private fun PreviewEntityListNavHost() {
    RRSTheme {
        EntityListNavHost(
            entityType = EntityType.BENEFICIARY,
            onBack = {},
            initiativeScreenViewModel = hiltViewModel()
        )
    }
}