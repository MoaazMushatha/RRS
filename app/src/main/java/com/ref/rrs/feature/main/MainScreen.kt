package com.ref.rrs.feature.main

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ref.rrs.feature.dashboard.presentation.DashboardNavHost
import com.ref.rrs.feature.notification.NotificationsScreen
import com.ref.rrs.feature.profile.ProfileScreen
import com.ref.rrs.ui.theme.RrsOrange
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.serialization.Serializable

private data class NavigationItem(
    val title: String,
    val icon: ImageVector,
    val selected: Boolean,
    val onClick: () -> Unit
)

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    onLogout: () -> Unit,
    viewModel: MainScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val navigationItems = listOf(
        NavigationItem(
            title = "Dashboard",
            icon = Icons.Rounded.Dashboard,
            selected = state.pageIndex == 0,
            onClick = { viewModel.onAction(MainScreenAction.OnPageIndexChange(0)) }
        ),
        NavigationItem(
            title = "Notifications",
            icon = Icons.Rounded.Notifications,
            selected = state.pageIndex == 1,
            onClick = { viewModel.onAction(MainScreenAction.OnPageIndexChange(1)) }
        ),
        NavigationItem(
            title = "Profile",
            icon = Icons.Rounded.Person,
            selected = state.pageIndex == 2,
            onClick = { viewModel.onAction(MainScreenAction.OnPageIndexChange(2)) }
        )
    )

    Scaffold(
        modifier = modifier
            .fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            NavigationBar(
                modifier = Modifier
                    .fillMaxWidth(),
                containerColor = Color(0xFFEFEADF)
            ) {
                navigationItems.forEach { item ->
                    NavigationBarItem(
                        selected = item.selected,
                        onClick = item.onClick,
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },
                        label = {
                            Text(
                                text = item.title
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = RrsOrangeDark,
                            selectedTextColor = RrsOrangeDark,
                            unselectedIconColor = RrsOrange.copy(alpha = 0.2f),
                            unselectedTextColor = RrsOrange.copy(alpha = 0.2f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.DashboardScreen,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable<Route.DashboardScreen> {
                viewModel.onAction(MainScreenAction.OnPageIndexChange(0))

                DashboardNavHost(
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
            composable<Route.NotificationsScreen> {
                viewModel.onAction(MainScreenAction.OnPageIndexChange(1))

                NotificationsScreen(
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
            composable<Route.ProfileScreen> {
                viewModel.onAction(MainScreenAction.OnPageIndexChange(2))

                ProfileScreen(
                    modifier = Modifier
                        .fillMaxSize(),
                    onLogout = onLogout
                )
            }
        }
    }
}

@Serializable
private sealed interface Route {
    @Serializable
    data object DashboardScreen : Route

    @Serializable
    data object NotificationsScreen : Route

    @Serializable
    data object ProfileScreen : Route
}