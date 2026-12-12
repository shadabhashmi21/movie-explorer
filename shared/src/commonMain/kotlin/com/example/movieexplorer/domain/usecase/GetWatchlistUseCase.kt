package com.example.movieexplorer.domain.usecase

import WatchlistRepository
import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity
import kotlinx.coroutines.flow.Flow

class GetWatchlistUseCase(
    private val repository: WatchlistRepository
) {
    operator fun invoke(): Flow<List<WatchlistMovieEntity>> {
        return repository.getWatchlist()
    }
}