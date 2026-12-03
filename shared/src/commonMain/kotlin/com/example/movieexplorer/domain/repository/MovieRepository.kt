import com.example.movieexplorer.domain.model.MovieCredits
import com.example.movieexplorer.domain.model.MovieDetails
import com.example.movieexplorer.domain.model.SimilarMovies

interface MovieRepository {
    suspend fun getTopRatedMovies(page: Int): MoviePage

    suspend fun getMovieDetails(movieId: Int): MovieDetails

    suspend fun getMovieTrailer(movieId: Int): List<MovieTrailer>

    suspend fun getMovieCredits(movieId: Int): MovieCredits

    suspend fun getSimilarMovies(movieId: Int): List<SimilarMovies>
}