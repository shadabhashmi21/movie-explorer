import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [WatchlistMovieEntity::class],
    version = 1
)

abstract class WatchlistDatabase: RoomDatabase(){
    abstract fun watchlistDao(): WatchlistDao
}