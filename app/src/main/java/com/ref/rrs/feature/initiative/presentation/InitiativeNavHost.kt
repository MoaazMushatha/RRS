package com.ref.rrs.feature.initiative.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.ref.rrs.feature.initiative.presentation.entity_list.EntityListNavHost
import com.ref.rrs.feature.initiative.presentation.entity_list.util.EntityType
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreen
import com.ref.rrs.feature.initiative.presentation.initiative_screen.InitiativeScreenViewModel
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.SuppliesInventoryScreen
import com.ref.rrs.feature.initiative.presentation.supplies_inventory.util.ScreenMode
import kotlinx.serialization.Serializable

@Composable
fun InitiativeNavHost(
    modifier: Modifier = Modifier,
    onBack: () -> Unit
) {
    val navController = rememberNavController()
    val sharedViewModel = hiltViewModel<InitiativeScreenViewModel>()

    NavHost(
        modifier = modifier
            .fillMaxSize(),
        navController = navController,
        startDestination = Route.InitiativeScreen
    ) {
        composable<Route.InitiativeScreen> {
            InitiativeScreen(
                viewModel = sharedViewModel,
                onBack = onBack,
                onOpenDestination = { destination ->
                    when (destination) {
                        NavigationDestination.Coordinating.Supplies -> {
                            navController.navigate(
                                Route.SuppliesInventoryScreen(
                                    screenMode = ScreenMode.SUPPLIES.name
                                )
                            )
                        }

                        NavigationDestination.Coordinating.Attachments -> TODO()
                        NavigationDestination.Coordinating.Transports -> {
                            navController.navigate(
                                Route.SuppliesInventoryScreen(
                                    screenMode = ScreenMode.TRANSPORTS.name
                                )
                            )
                        }

                        NavigationDestination.Coordinating.Photographers -> {
                            navController.navigate(
                                Route.EntityListScreen(
                                    entityType = EntityType.PHOTOGRAPHER.name
                                )
                            )
                        }
                        NavigationDestination.Execution.ReceivingSupply -> {
                            navController.navigate(
                                Route.SuppliesInventoryScreen(
                                    screenMode = ScreenMode.RECEIVING.name
                                )
                            )
                        }
                        NavigationDestination.Execution.Beneficiaries -> {
                            navController.navigate(
                                Route.EntityListScreen(
                                    entityType = EntityType.BENEFICIARY.name
                                )
                            )
                        }
                        NavigationDestination.Execution.VolunteersMissions -> {
                            navController.navigate(
                                Route.EntityListScreen(
                                    entityType = EntityType.VOLUNTEER.name
                                )
                            )
                        }
                        NavigationDestination.Execution.MediaEvidences -> TODO()
                    }
                }
            )
        }
        composable<Route.EntityListScreen> {
            val route = it.toRoute<Route.EntityListScreen>()

            EntityListNavHost(
                entityType = EntityType.valueOf(route.entityType),
                onBack = {
                    navController.navigateUp()
                },
                initiativeScreenViewModel = sharedViewModel
            )
        }
        composable<Route.SuppliesInventoryScreen> {
            val route = it.toRoute<Route.SuppliesInventoryScreen>()
            val screenMode = ScreenMode.valueOf(route.screenMode)

            SuppliesInventoryScreen(
                sharedViewModel = sharedViewModel,
                screenMode = screenMode
            )
        }
    }
}

// For outer usages when needed to navigate to some destination
sealed interface NavigationDestination {
    sealed interface Coordinating : NavigationDestination {
        data object Supplies : Coordinating
        data object Attachments : Coordinating
        data object Transports : Coordinating
        data object Photographers : Coordinating
    }

    sealed interface Execution : NavigationDestination {
        data object ReceivingSupply : Execution
        data object Beneficiaries : Execution
        data object VolunteersMissions : Execution
        data object MediaEvidences : Execution
    }
}

@Serializable
private sealed interface Route {
    @Serializable
    data object InitiativeScreen : Route

    @Serializable
    data class EntityListScreen(
        val entityType: String
    ) : Route

    @Serializable
    data class SuppliesInventoryScreen(
        val screenMode: String
    ) : Route

    @Serializable
    data object MediaAttachmentsScreen : Route
}