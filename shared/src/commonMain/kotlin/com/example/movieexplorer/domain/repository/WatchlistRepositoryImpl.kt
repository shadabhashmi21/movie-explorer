import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity
import kotlinx.coroutines.flow.Flow

class WatchlistRepositoryImpl(
    private val watchlistDao: WatchlistDao
) : WatchlistRepository {

    override suspend fun addMovie(movie: WatchlistMovieEntity) {
        watchlistDao.insertMovie(movie)
    }

    override suspend fun removeMovie(movieId: Int) {
        watchlistDao.deleteMovie(movieId)
    }

    override fun getWatchlist(): Flow<List<WatchlistMovieEntity>> {
        return watchlistDao.getAllMovies()
    }

    override fun isMovieInWatchlist(movieId: Int): Flow<Boolean> {
        return watchlistDao.isMovieInWatchlist(movieId)
    }
}