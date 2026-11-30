
package com.example.movieexplorer.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovieCreditsDto(
    val id: Int,
    val cast: List<CastDto>,
    val crew: List<CrewDto>
)

@Serializable
data class CastDto(
    val id: Int,
    val name: String,
    val character: String,
    val profile_path: String?,
    val order: Int
)

@Serializable
data class CrewDto(
    val id: Int,
    val name: String,
    val job: String,
    val department: String,
    val profile_path: String?
)
