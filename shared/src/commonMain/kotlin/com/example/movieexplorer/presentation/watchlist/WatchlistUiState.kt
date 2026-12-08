package com.example.movieexplorer.presentation.watchlist

import WatchlistMovieEntity

data class WatchlistUiState(
    val isLoading: Boolean = true,
    val movies: List<WatchlistMovieEntity> = emptyList(),
    val error: String? = null
)