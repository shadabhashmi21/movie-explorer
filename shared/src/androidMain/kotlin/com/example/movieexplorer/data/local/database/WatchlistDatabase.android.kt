import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

fun getWatchlistDatabaseBuilder(
    context: Context
): RoomDatabase.Builder<WatchlistDatabase>{
    val databaseFile = context.getDatabasePath("watchlist.db")

    return Room.databaseBuilder<WatchlistDatabase>(
        context = context.applicationContext,
        name = databaseFile.absolutePath
    )
}