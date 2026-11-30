package com.example.movieexplorer.data.remote

import MovieTrailerResponseDto
import com.example.movieexplorer.data.remote.dto.MovieCreditsDto
import com.example.movieexplorer.data.remote.dto.MovieDetailsDto
import com.example.movieexplorer.data.remote.dto.MovieResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse

const val APIKey = "e3fa29ff3ccecf2807d0ae68d4c4265e"
class MovieApi(
    private val httpClient: HttpClient
){
    suspend fun getTopRatedMovies(page: Int): MovieResponseDto {
        return httpClient
            .get("https://api.themoviedb.org/3/movie/top_rated") {
                url {
                    parameters.append(
                        "api_key",
                        APIKey
                    )

                    parameters.append(
                        "page",
                        page.toString()
                    )
                }
            }
            .body()
    }

    suspend fun getMovieDetails(movieId: Int): MovieDetailsDto {
        return httpClient
            .get("https://api.themoviedb.org/3/movie/$movieId") {
                url {
                    parameters.append(
                        "api_key",
                        APIKey
                    )
                }
            }
            .body()
    }

    suspend fun getMovieTrailers(movieId: Int): MovieTrailerResponseDto{
        return httpClient
            .get("https://api.themoviedb.org/3/movie/$movieId/videos"){
                url{
                    parameters.append(
                        "api_key",
                        APIKey
                    )
                }
            }
            .body()
    }

    suspend fun getMovieCredits(movieId: Int): MovieCreditsDto{
        return httpClient
            .get("https://api.themoviedb.org/3/movie/$movieId/credits"){
                url{
                    parameters.append(
                        "api_key",
                        APIKey
                    )
                }
            }
            .body()
    }
}