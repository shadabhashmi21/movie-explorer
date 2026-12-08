import com.example.movieexplorer.core.network.httpClient
import com.example.movieexplorer.data.remote.MovieApi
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

    factory { GetTopRatedMoviesUseCase(get()) }
    factory { GetMovieDetailsUseCase(get()) }
    factory { GetMovieTrailerUseCase(get()) }
    factory { GetMovieCreditsUseCase(get()) }
    factory { GetSimilarMoviesUseCase(get()) }

    viewModel { HomeViewModel(get()) }

    viewModel {
        MovieDetailsViewModel(
            getMovieDetailsUseCase = get(),
            getMovieTrailerUseCase = get(),
            getMovieCreditsUseCase = get(),
            getSimilarMoviesUseCase = get(),
        )
    }
}