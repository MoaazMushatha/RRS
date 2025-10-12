package com.ref.rrs

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.create.CreateInitiativeScreen
import com.ref.rrs.feature.dashboard.presentation.dashboard_screen.DashboardScreen
import com.ref.rrs.ui.theme.RRSTheme
import dagger.hilt.android.AndroidEntryPoint

const val DASHBOARD_ROUTE = "dashboard"
const val CREATE_EDIT_ROUTE = "create_edit_initiative"
const val INITIATIVE_ID_KEY = "initiativeId"


@AndroidEntryPoint
class MainActivity : ComponentActivity() {




    @SuppressLint("CoroutineCreationDuringComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RRSTheme {

                RrsApp()
            }
        }
    }
}



@Composable
fun RrsApp(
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

