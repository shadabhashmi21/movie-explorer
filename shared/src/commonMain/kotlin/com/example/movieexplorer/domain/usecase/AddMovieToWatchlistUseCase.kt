package com.example.movieexplorer.domain.usecase

import WatchlistRepository
import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity

class AddMovieToWatchlistUseCase(
    private val repository: WatchlistRepository
) {
    suspend operator fun invoke(movie: WatchlistMovieEntity) {
        repository.addMovie(movie)
    }
}