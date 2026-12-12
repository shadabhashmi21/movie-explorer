package com.example.movieexplorer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "watchlist_movies")
data class WatchlistMovieEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val posterPath: String?,
    val voteAverage: Double,
    val releaseDate: String,
)