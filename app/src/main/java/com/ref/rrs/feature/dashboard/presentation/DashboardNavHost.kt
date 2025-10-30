package com.ref.rrs.feature.dashboard.presentation

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ref.rrs.feature.dashboard.presentation.add_user_screen.AddUserScreen
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.create.CreateInitiativeScreen
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.DashboardScreen
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor

private const val DASHBOARD_ROUTE = "dashboard"
private const val CREATE_EDIT_ROUTE = "create_edit_initiative"
private const val INITIATIVE_ID_KEY = "initiativeId"
private const val ADD_NEW_USER_ROUTE = "add_new_user"

@Composable
fun DashboardNavHost(
    modifier: Modifier = Modifier,
    onOpenInitiative: (id: String) -> Unit
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFF6F2EC))

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DASHBOARD_ROUTE,
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF6F2EC))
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
                onOpenInitiative = { initiative -> onOpenInitiative(initiative.id) },
                onAddUserClick = {
                    navController.navigate(ADD_NEW_USER_ROUTE)
                }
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
        composable(
            route = ADD_NEW_USER_ROUTE
        ) {
            AddUserScreen(
                onUserAdded = { navController.navigateUp() }
            )
        }
    }
}