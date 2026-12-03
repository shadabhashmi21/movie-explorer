package com.example.movieexplorer.data.remote.mapper

import com.example.movieexplorer.data.remote.dto.MovieDto
import com.example.movieexplorer.domain.model.SimilarMovies
import com.example.movieexplorer.domain.model.SimilarMoviesResponseDto

fun SimilarMoviesResponseDto.toSimilarMoviesList(): List<SimilarMovies> {
    return results.map { it.toSimilarMovies() }
}

private fun MovieDto.toSimilarMovies(): SimilarMovies {
    return SimilarMovies(
        id = id,
        title = title,
        posterPath = posterPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate
    )
}