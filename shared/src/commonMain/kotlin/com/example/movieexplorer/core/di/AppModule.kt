import com.example.movieexplorer.core.network.httpClient
import com.example.movieexplorer.data.remote.MovieApi
import com.example.movieexplorer.domain.usecase.AddMovieToWatchlistUseCase
import com.example.movieexplorer.domain.usecase.GetWatchlistUseCase
import com.example.movieexplorer.domain.usecase.IsMovieInWatchlistUseCase
import com.example.movieexplorer.domain.usecase.RemoveMovieFromWatchlistUseCase
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { httpClient }

    single { MovieApi(get()) }

    single<MovieRepository> {
        MovieRepositoryImpl(get())
    }

    // Room Database
    single<WatchlistDatabase> {
        createWatchlistDatabase(get())
    }

    // Watchlist DAO
    single<WatchlistDao> {
        get<WatchlistDatabase>().watchlistDao()
    }

    single<WatchlistRepository> {
        WatchlistRepositoryImpl(get())
    }

    factory { GetTopRatedMoviesUseCase(get()) }
    factory { GetMovieDetailsUseCase(get()) }
    factory { GetMovieTrailerUseCase(get()) }
    factory { GetMovieCreditsUseCase(get()) }
    factory { GetSimilarMoviesUseCase(get()) }

    // Watchlist Use Cases
    factory { AddMovieToWatchlistUseCase(get()) }
    factory { RemoveMovieFromWatchlistUseCase(get()) }
    factory { GetWatchlistUseCase(get()) }
    factory { IsMovieInWatchlistUseCase(get()) }

    viewModel { HomeViewModel(get()) }

    viewModel {
        MovieDetailsViewModel(
            getMovieDetailsUseCase = get(),
            getMovieTrailerUseCase = get(),
            getMovieCreditsUseCase = get(),
            getSimilarMoviesUseCase = get(),
            isMovieInWatchlistUseCase = get(),
            addMovieToWatchlistUseCase = get(),
            removeMovieFromWatchlistUseCase = get(),
        )
    }

    viewModel {
        WatchlistViewModel(
            addMovieToWatchlistUseCase = get(),
            removeMovieFromWatchlistUseCase = get(),
            getWatchlistUseCase = get(),
            isMovieInWatchlistUseCase = get()
        )
    }
}