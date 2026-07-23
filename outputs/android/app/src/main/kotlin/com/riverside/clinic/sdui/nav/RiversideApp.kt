package com.riverside.clinic.sdui.nav

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.riverside.clinic.sdui.designsystem.RiversideTokens
import com.riverside.clinic.sdui.schema.Action

/**
 * The app shell (`discover-shell` equivalent): the 4-tab `NavigationBar` in the real order, the
 * `NavHost` that loads each tab's fixture generically, and the ONE dispatcher every screen's
 * Actions flow through — the only place that knows about `NavController` / `SnackbarHostState`.
 */
@Composable
fun RiversideApp() {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    val dispatch: (Action) -> Unit = remember(navController, snackbarHostState) {
        { action ->
            when (action) {
                is Action.Navigate -> {
                    navController.navigate(action.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // Handled locally by SduiTabScreen (it owns the route + ViewModel); reaching here
                // means no tab intercepted it, so it's a safe no-op rather than a crash.
                Action.Refresh -> Unit
                Action.Noop -> Unit
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            val backStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = backStackEntry?.destination?.route
            NavigationBar {
                TABS.forEach { tab ->
                    val selected = currentRoute == tab.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                painter = painterResource(id = tab.icon),
                                contentDescription = tab.label,
                                tint = if (selected) {
                                    RiversideTokens.color("color.primary")
                                } else {
                                    RiversideTokens.color("color.textSecondary")
                                },
                            )
                        },
                        label = {
                            Text(
                                text = tab.label,
                                style = RiversideTokens.textStyle("type.labelSm"),
                                color = if (selected) {
                                    RiversideTokens.color("color.primary")
                                } else {
                                    RiversideTokens.color("color.textSecondary")
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TABS.first().route,
            modifier = Modifier.padding(innerPadding),
        ) {
            TABS.forEach { tab ->
                composable(tab.route) {
                    SduiTabScreen(route = tab.route, dispatch = dispatch)
                }
            }
        }
    }
}
