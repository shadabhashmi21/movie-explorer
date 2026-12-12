import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchlistDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movie: WatchlistMovieEntity)

    @Query("DELETE FROM watchlist_movies WHERE id = :movieId")
    suspend fun deleteMovie(movieId: Int)

    @Query("SELECT * FROM watchlist_movies ORDER BY title ASC")
    fun getAllMovies(): Flow<List<WatchlistMovieEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM watchlist_movies WHERE id = :movieId)")
    fun isMovieInWatchlist(movieId: Int): Flow<Boolean>
}