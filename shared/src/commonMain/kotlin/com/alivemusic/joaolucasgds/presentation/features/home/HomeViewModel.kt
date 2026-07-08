package com.alivemusic.joaolucasgds.presentation.features.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeState())
    val uiState: StateFlow<HomeState> = _uiState.asStateFlow()

    init {
        loadMockData()
    }

    private fun loadMockData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            delay(800)

            _uiState.update {
                it.copy(
                    isLoading = false,
                    userName = "Letícia",
                    greeting = "have a gud nicht",
                    shortcuts = listOf(
                        ShortcutItem("1", "Fila de reprodução", ""),
                        ShortcutItem("2", "Curtidas", "Músicas Curtidas"),
                        ShortcutItem("3", "Birch Tree", "Strawberry Guy"),
                        ShortcutItem("4", "Smells Like Teen...", "Nirvana")
                    ),
                    forYouItems = listOf(
                        ForYouItem("1", "Lofi Chill Beats"),
                        ForYouItem("2", "Batida Black"),
                        ForYouItem("3", "Indie Mix")
                    ),
                    recentlyPlayed = listOf(
                        RecentlyPlayedItemData("1", "From The Start", "Laufey"),
                        RecentlyPlayedItemData("2", "F Song", "Strawberry Guy"),
                        RecentlyPlayedItemData("3", "Apocalypse", "Cigarettes After Sex")
                    )
                )
            }
        }
    }
}