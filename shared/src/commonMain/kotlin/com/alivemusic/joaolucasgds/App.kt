package com.alivemusic.joaolucasgds

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alivemusic.joaolucasgds.presentation.components.AliveBottomNav
import com.alivemusic.joaolucasgds.presentation.features.home.HomeScreen
import com.alivemusic.joaolucasgds.presentation.features.home.HomeViewModel
import com.alivemusic.joaolucasgds.presentation.navigation.Screen
import com.alivemusic.joaolucasgds.presentation.theme.AliveMusicTheme
import com.alivemusic.joaolucasgds.presentation.theme.AliveTheme

@Composable
fun App() {
    AliveMusicTheme {
        val navController = rememberNavController()
        Scaffold(
            containerColor = AliveTheme.colors.background,
            bottomBar = { AliveBottomNav(navController = navController) }
        ) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.padding(innerPadding)
            ) {

                composable(Screen.Home.route) {
                    val homeViewModel = remember { HomeViewModel() }
                    HomeScreen(viewModel = homeViewModel)
                }

                composable(Screen.Search.route) {
                    PlaceholderScreen("Search Screen")
                }

                composable(Screen.Library.route) {
                    PlaceholderScreen("Library Screen")
                }
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AliveTheme.colors.background),
        contentAlignment = Alignment.Center
    ) {
        Text(text = title, color = AliveTheme.colors.textPrimary)
    }
}