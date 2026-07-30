package com.alivemusic.joaolucasgds.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.alivemusic.joaolucasgds.presentation.navigation.Screen
import com.alivemusic.joaolucasgds.presentation.theme.AliveTheme

@Composable
fun AliveBottomNav(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = AliveTheme.colors.background,
        contentColor = AliveTheme.colors.icons,
        tonalElevation = 0.dp
    ) {
        // Home
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home", modifier = Modifier.size(28.dp)) },
            selected = currentRoute == Screen.Home.route,
            onClick = {
                if (currentRoute != Screen.Home.route) {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(navController.graph.startDestinationRoute ?: Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AliveTheme.colors.primary,
                unselectedIconColor = AliveTheme.colors.textSecondary,
                indicatorColor = Color.Transparent
            )
        )

        // Search
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = "Buscar", modifier = Modifier.size(28.dp)) },
            selected = currentRoute == Screen.Search.route,
            onClick = {
                if (currentRoute != Screen.Search.route) {
                    navController.navigate(Screen.Search.route) {
                        popUpTo(navController.graph.startDestinationRoute ?: Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AliveTheme.colors.primary,
                unselectedIconColor = AliveTheme.colors.textSecondary,
                indicatorColor = Color.Transparent
            )
        )

        // Library
        NavigationBarItem(
            icon = { Icon(Icons.Default.LibraryMusic, contentDescription = "Biblioteca", modifier = Modifier.size(28.dp)) },
            selected = currentRoute == Screen.Library.route,
            onClick = {
                if (currentRoute != Screen.Library.route) {
                    navController.navigate(Screen.Library.route) {
                        popUpTo(navController.graph.startDestinationRoute ?: Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AliveTheme.colors.primary,
                unselectedIconColor = AliveTheme.colors.textSecondary,
                indicatorColor = Color.Transparent
            )
        )
    }
}