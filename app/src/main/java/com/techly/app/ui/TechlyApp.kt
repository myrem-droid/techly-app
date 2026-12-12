package com.techly.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.techly.app.ui.navigation.TechlyDestination
import com.techly.app.ui.screens.CommunitiesScreen
import com.techly.app.ui.screens.CreateScreen
import com.techly.app.ui.screens.HomeScreen
import com.techly.app.ui.screens.ProfileScreen
import com.techly.app.ui.screens.VideosScreen

@Composable
fun TechlyApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                TechlyDestination.items.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TechlyDestination.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(TechlyDestination.Home.route) { HomeScreen() }
            composable(TechlyDestination.Videos.route) { VideosScreen() }
            composable(TechlyDestination.Communities.route) { CommunitiesScreen() }
            composable(TechlyDestination.Create.route) { CreateScreen() }
            composable(TechlyDestination.Profile.route) { ProfileScreen() }
        }
    }
}
