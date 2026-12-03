package com.example.movieexplorer.domain.model

import com.example.movieexplorer.data.remote.dto.MovieDto
import kotlinx.serialization.Serializable

@Serializable
data class SimilarMoviesResponseDto(
    val results: List<MovieDto>
)