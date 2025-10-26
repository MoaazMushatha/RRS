package com.ref.rrs.feature.dashboard.presentation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.create.CreateInitiativeScreen
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.DashboardScreen

private const val DASHBOARD_ROUTE = "dashboard"
private const val CREATE_EDIT_ROUTE = "create_edit_initiative"
private const val INITIATIVE_ID_KEY = "initiativeId"

@Composable
fun DashboardNavHost(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DASHBOARD_ROUTE,
        modifier = modifier
    ) {
        composable(DASHBOARD_ROUTE) {
            DashboardScreen(
                onCreateInitiative = {
                    navController.navigate(CREATE_EDIT_ROUTE)
                },
                onEditInitiative = { initiativeToEdit ->
                    Log.d("NAV", "Navigating to Edit: ${initiativeToEdit.id}")

                    navController.navigate("$CREATE_EDIT_ROUTE?$INITIATIVE_ID_KEY=${initiativeToEdit.id}")
                },

                onOpenInitiative = { initiative ->

                },
            )
        }
        composable(
            route = "$CREATE_EDIT_ROUTE?$INITIATIVE_ID_KEY={${INITIATIVE_ID_KEY}}",
            arguments = listOf(
                navArgument(INITIATIVE_ID_KEY) {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            CreateInitiativeScreen(
                onInitiativeCreated = {

                    navController.popBackStack(DASHBOARD_ROUTE, inclusive = false)
                }
            )
        }
    }
}