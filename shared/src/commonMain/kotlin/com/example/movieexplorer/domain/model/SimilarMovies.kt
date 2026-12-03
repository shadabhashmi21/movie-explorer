package com.example.movieexplorer.domain.model

data class SimilarMovies(
    val id: Int,
    val title: String,
    val posterPath: String?,
    val voteAverage: Double,
    val releaseDate: String,
)