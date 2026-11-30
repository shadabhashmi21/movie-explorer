
package com.example.movieexplorer.data.remote.mapper

import com.example.movieexplorer.data.remote.dto.MovieCreditsDto
import com.example.movieexplorer.data.remote.dto.CastDto
import com.example.movieexplorer.data.remote.dto.CrewDto
import com.example.movieexplorer.domain.model.CastMember
import com.example.movieexplorer.domain.model.CrewMember
import com.example.movieexplorer.domain.model.MovieCredits

fun MovieCreditsDto.toMovieCredits(): MovieCredits {
    return MovieCredits(
        cast = cast.map { it.toCastMember() },
        crew = crew.map { it.toCrewMember() }
    )
}

private fun CastDto.toCastMember(): CastMember {
    return CastMember(
        id = id,
        name = name,
        character = character,
        profilePath = profile_path,
        order = order
    )
}

private fun CrewDto.toCrewMember(): CrewMember {
    return CrewMember(
        id = id,
        name = name,
        job = job,
        department = department,
        profilePath = profile_path
    )
}
