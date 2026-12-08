import androidx.room.Room
import androidx.room.RoomDatabase
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSSearchPathForDirectoriesInDomains
import platform.Foundation.NSUserDomainMask

fun getWatchlistDatabaseBuilder(): RoomDatabase.Builder<WatchlistDatabase> {
    val documentsDirectory = NSSearchPathForDirectoriesInDomains(
        NSDocumentDirectory,
        NSUserDomainMask,
        true
    ).first() as String

    val databaseFile = "$documentsDirectory/watchlist.db"

    return Room.databaseBuilder<WatchlistDatabase>(
        name = databaseFile
    )
}