package com.ref.rrs.feature

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ref.rrs.feature.authentication.presentation.login_screen.LoginScreen
import com.ref.rrs.feature.initiative.presentation.InitiativeNavHost
import com.ref.rrs.feature.main.MainScreen
import com.ref.rrs.feature.splash.SplashScreen
import kotlinx.serialization.Serializable

@Composable
fun RRSNavHost(
    modifier: Modifier = Modifier,
    viewModel: RRSNavHostViewModel = hiltViewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.SplashScreen,
        modifier = modifier
            .fillMaxSize()
    ) {
        composable<Route.SplashScreen> {
            SplashScreen(
                modifier = Modifier
                    .fillMaxSize(),
                onSplashFinished = {
                    if(viewModel.getCurrentUserId().isBlank()) {
                        navController.navigate(Route.AuthenticationScreen)
                    } else {
                        navController.navigate(Route.MainScreen)
                    }
                }
            )
        }
        composable<Route.AuthenticationScreen> {
            LoginScreen(
                modifier = modifier
                    .fillMaxSize(),
                onLoginSuccess = {
                    navController.navigate(Route.MainScreen)
                }
            )
        }
        composable<Route.MainScreen> {
            MainScreen(
                modifier = modifier
                    .fillMaxSize(),
                onLogout = {
                    navController.apply {
                        popBackStack()
                        navigate(Route.AuthenticationScreen)
                    }
                }
            )
        }
        composable<Route.InitiativeScreen> {
            InitiativeNavHost(
                modifier = modifier
                    .fillMaxSize(),
                onBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}

@Serializable
private sealed interface Route {
    @Serializable
    data object SplashScreen : Route

    @Serializable
    data object AuthenticationScreen : Route

    @Serializable
    data object MainScreen : Route

    @Serializable
    data object InitiativeScreen : Route
}