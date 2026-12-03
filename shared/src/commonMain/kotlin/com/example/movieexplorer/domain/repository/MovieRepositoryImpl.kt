import com.example.movieexplorer.data.remote.MovieApi
import com.example.movieexplorer.data.remote.mapper.toMovieCredits
import com.example.movieexplorer.data.remote.mapper.toMovieDetails
import com.example.movieexplorer.data.remote.mapper.toSimilarMoviesList
import com.example.movieexplorer.domain.model.MovieCredits
import com.example.movieexplorer.domain.model.MovieDetails
import com.example.movieexplorer.domain.model.SimilarMovies

class MovieRepositoryImpl(
    private val movieApi: MovieApi
) : MovieRepository {
    override suspend fun getTopRatedMovies(page: Int): MoviePage {
        val response = movieApi.getTopRatedMovies(page)

        return MoviePage(
            movies = response.results.map { it.toMovie() },
            page = response.page,
            totalPages = response.totalPages
        )
    }

    override suspend fun getMovieDetails(movieId: Int): MovieDetails {
        return movieApi
            .getMovieDetails(movieId)
            .toMovieDetails()
    }

    override suspend fun getMovieTrailer(movieId: Int): List<MovieTrailer>{
        return movieApi
            .getMovieTrailers(movieId)
            .results
            .map { it.toMovieTrailer() }
    }

    override suspend fun getMovieCredits(movieId: Int): MovieCredits {
        return movieApi
            .getMovieCredits(movieId)
            .toMovieCredits()
    }

    override suspend fun getSimilarMovies(movieId: Int): List<SimilarMovies> {
        return movieApi
            .getSimilarMovies(movieId)
            .toSimilarMoviesList()
    }
}