package com.ref.rrs.feature.main

import androidx.compose.foundation.background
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ref.rrs.feature.dashboard.presentation.DashboardNavHost
import com.ref.rrs.feature.initiative.presentation.components.setNavigationBarColor
import com.ref.rrs.feature.initiative.presentation.components.setStatusBarColor
import com.ref.rrs.feature.notifications.notification.NotificationsScreen
import com.ref.rrs.feature.profile.ProfileScreen
import com.ref.rrs.ui.theme.RrsOrangeDark
import kotlinx.coroutines.flow.distinctUntilChanged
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
    onOpenInitiative: (id: String) -> Unit,
    onLogout: () -> Unit,
    viewModel: MainScreenViewModel = hiltViewModel()
) {
    setStatusBarColor(Color(0xFFF6F2EC))
    setNavigationBarColor(Color(0xFFEFEADF))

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

    LaunchedEffect(Unit) {
        snapshotFlow { state.pageIndex }
            .distinctUntilChanged()
            .collect { index ->
                when(index) {
                    0 -> {
                        navController.apply {
                            popBackStack()
                            navigate(Route.DashboardScreen)
                        }
                    }
                    1 -> {
                        navController.apply {
                            popBackStack()
                            navigate(Route.NotificationsScreen)
                        }
                    }
                    2 -> {
                        navController.apply {
                            popBackStack()
                            navigate(Route.ProfileScreen)
                        }
                    }
                }
            }
    }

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
                            unselectedIconColor = RrsOrangeDark,
                            unselectedTextColor = RrsOrangeDark,
                            indicatorColor = RrsOrangeDark.copy(0.2f)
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
                .background(Color(0xFFF6F2EC))
                .padding(innerPadding)
        ) {
            composable<Route.DashboardScreen> {
                DashboardNavHost(
                    modifier = Modifier
                        .fillMaxSize(),
                    onOpenInitiative = onOpenInitiative
                )
            }
            composable<Route.NotificationsScreen> {
                NotificationsScreen(
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
            composable<Route.ProfileScreen> {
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