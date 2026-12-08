package com.example.movieexplorer.domain.usecase

import WatchlistRepository
import kotlinx.coroutines.flow.Flow

class IsMovieInWatchlistUseCase(
    private val repository: WatchlistRepository
) {

    operator fun invoke(movieId: Int): Flow<Boolean> {
        return repository.isMovieInWatchlist(movieId)
    }
}