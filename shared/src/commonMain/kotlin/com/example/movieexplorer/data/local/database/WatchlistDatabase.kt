import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity

@Database(
    entities = [WatchlistMovieEntity::class],
    version = 1
)

abstract class WatchlistDatabase: RoomDatabase(){
    abstract fun watchlistDao(): WatchlistDao
}