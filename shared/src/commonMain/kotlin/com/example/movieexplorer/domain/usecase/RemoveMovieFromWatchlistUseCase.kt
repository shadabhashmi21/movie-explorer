package com.example.movieexplorer.domain.usecase

import WatchlistRepository

class RemoveMovieFromWatchlistUseCase(
    private val repository: WatchlistRepository
) {

    suspend operator fun invoke(movieId: Int) {
        repository.removeMovie(movieId)
    }
}