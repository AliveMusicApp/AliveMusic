package com.alivemusic.joaolucasgds.presentation.features.home
data class ShortcutItem(val id: String, val title: String, val subtitle: String, val imageUrl: String = "")
data class ForYouItem(val id: String, val title: String, val imageUrl: String = "")
data class RecentlyPlayedItemData(val id: String, val trackName: String, val artist: String, val imageUrl: String = "")

data class HomeState(
    val isLoading: Boolean = true,
    val userName: String = "",
    val greeting: String = "",
    val shortcuts: List<ShortcutItem> = emptyList(),
    val forYouItems: List<ForYouItem> = emptyList(),
    val recentlyPlayed: List<RecentlyPlayedItemData> = emptyList()
)