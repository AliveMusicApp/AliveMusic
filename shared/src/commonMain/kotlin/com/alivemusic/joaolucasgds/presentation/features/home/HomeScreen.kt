package com.alivemusic.joaolucasgds.presentation.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alivemusic.joaolucasgds.presentation.theme.AliveMusicTheme
import com.alivemusic.joaolucasgds.presentation.theme.AliveTheme
import com.alivemusic.joaolucasgds.presentation.theme.getAliveTypography
import com.alivemusic.joaolucasgds.presentation.features.home.components.*

@Composable
fun HomeScreen(
    viewModel: HomeViewModel
) {
    val state by viewModel.uiState.collectAsState()
    HomeScreenContent(state = state)
}
@Composable
fun HomeScreenContent(
    state: HomeState
) {
    val typography = getAliveTypography()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AliveTheme.colors.background)
    ) {
        if (state.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = AliveTheme.colors.primary
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 24.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {

                // HEADER
                item {
                    Column {
                        Text(text = "Hello ${state.userName},", style = typography.titleLarge)
                        Text(text = state.greeting, style = typography.bodySmall)
                    }
                }

                // ATALHOS RÁPIDOS
                if (state.shortcuts.isNotEmpty()) {
                    item {
                        Column {
                            Text("Atalhos rápido", style = typography.titleMedium)
                            Spacer(modifier = Modifier.height(16.dp))
                            state.shortcuts.chunked(2).forEach { rowItems ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    rowItems.forEach { shortcut ->
                                        QuickShortcutCard(
                                            title = shortcut.title,
                                            subtitle = shortcut.subtitle,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    if (rowItems.size == 1) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }

                // FOR YOU
                if (state.forYouItems.isNotEmpty()) {
                    item {
                        Column {
                            Text("For you", style = typography.titleMedium)
                            Spacer(modifier = Modifier.height(16.dp))

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                items(state.forYouItems) { item ->
                                    ForYouCard(title = item.title)
                                }
                            }
                        }
                    }
                }

                // TOCADOS RECENTEMENTE
                if (state.recentlyPlayed.isNotEmpty()) {
                    item {
                        Column {
                            Text("Tocados recentemente", style = typography.titleMedium)
                            Spacer(modifier = Modifier.height(16.dp))

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                items(state.recentlyPlayed) { item ->
                                    RecentlyPlayedItem(
                                        trackName = item.trackName,
                                        artist = item.artist
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    AliveMusicTheme {
        val mockState = HomeState(
            isLoading = false,
            userName = "Letícia",
            greeting = "have a gud nicht",
            shortcuts = listOf(
                ShortcutItem("1", "Fila de reprodução", ""),
                ShortcutItem("2", "Curtidas", "Músicas Curtidas"),
                ShortcutItem("3", "Birch Tree", "Strawberry Guy")
            ),
            forYouItems = listOf(
                ForYouItem("1", "Lofi Chill Beats"),
                ForYouItem("2", "Batida Black")
            ),
            recentlyPlayed = listOf(
                RecentlyPlayedItemData("1", "From The Start", "Laufey")
            )
        )

        // Chamamos a função pura
        HomeScreenContent(state = mockState)
    }
}