import com.example.movieexplorer.domain.model.MovieCredits
import com.example.movieexplorer.domain.model.MovieDetails

interface MovieRepository {
    suspend fun getTopRatedMovies(page: Int): MoviePage

    suspend fun getMovieDetails(movieId: Int): MovieDetails

    suspend fun getMovieTrailer(movieId: Int): List<MovieTrailer>

    suspend fun getMovieCredits(movieId: Int): MovieCredits
}