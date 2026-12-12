import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity
import kotlinx.coroutines.flow.Flow

interface WatchlistRepository {
    suspend fun addMovie(movie: WatchlistMovieEntity)
    suspend fun removeMovie(movieId: Int)
    fun getWatchlist(): Flow<List<WatchlistMovieEntity>>
    fun isMovieInWatchlist(movieId: Int): Flow<Boolean>
}