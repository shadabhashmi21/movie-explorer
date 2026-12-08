package com.example.movieexplorer.domain.usecase

import WatchlistMovieEntity
import WatchlistRepository
import kotlinx.coroutines.flow.Flow

class GetWatchlistUseCase(
    private val repository: WatchlistRepository
) {

    operator fun invoke(): Flow<List<WatchlistMovieEntity>> {
        return repository.getWatchlist()
    }
}