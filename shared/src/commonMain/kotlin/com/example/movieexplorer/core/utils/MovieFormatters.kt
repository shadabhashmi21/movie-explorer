
package com.example.movieexplorer.core.utils

import kotlin.math.roundToInt

/**
 * Formats a movie rating to one decimal place.
 * Example: 8.456 -> 8.5
 */
fun formatMovieRating(rating: Double): String {
    return (rating * 10).roundToInt().div(10.0).toString()
}

/**
 * Extracts the year from a release date.
 * Example: 2024-05-15 -> 2024
 */
fun formatReleaseYear(releaseDate: String): String {
    return releaseDate.take(4).ifBlank { "Unknown year" }
}

/**
 * Formats runtime in minutes into a readable duration.
 * Examples: 125 -> 2h 5m, 120 -> 2h, 45 -> 45m
 */
fun formatRuntime(runtimeMinutes: Int?): String? {
    if (runtimeMinutes == null || runtimeMinutes <= 0) return null

    val hours = runtimeMinutes / 60
    val minutes = runtimeMinutes % 60

    return when {
        hours > 0 && minutes > 0 -> "${hours}h ${minutes}m"
        hours > 0 -> "${hours}h"
        else -> "${minutes}m"
    }
}

/**
 * Creates a TMDB image URL.
 */
private fun tmdbImageUrl(path: String?, size: String): String? {
    if (path.isNullOrBlank()) return null

    return "https://image.tmdb.org/t/p/$size/${path.trimStart('/')}"
}

fun getMoviePosterUrl(path: String?): String? {
    return tmdbImageUrl(path, "w500")
}

fun getMovieBackdropUrl(path: String?): String? {
    return tmdbImageUrl(path, "w780")
}
