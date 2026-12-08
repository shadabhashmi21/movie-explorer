package com.example.movieexplorer.domain.usecase

import WatchlistMovieEntity
import WatchlistRepository

class AddMovieToWatchlistUseCase(
    private val repository: WatchlistRepository
) {
    suspend operator fun invoke(movie: WatchlistMovieEntity) {
        repository.addMovie(movie)
    }
}