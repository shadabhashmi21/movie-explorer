package com.example.movieexplorer.domain.model

data class MovieCredits(
    val cast: List<CastMember>,
    val crew: List<CrewMember>
)