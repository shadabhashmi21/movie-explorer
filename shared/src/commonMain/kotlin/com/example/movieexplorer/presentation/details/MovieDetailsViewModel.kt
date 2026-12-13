import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity
import com.example.movieexplorer.domain.usecase.AddMovieToWatchlistUseCase
import com.example.movieexplorer.domain.usecase.IsMovieInWatchlistUseCase
import com.example.movieexplorer.domain.usecase.RemoveMovieFromWatchlistUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieDetailsViewModel(
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase,
    private val getMovieTrailerUseCase: GetMovieTrailerUseCase,
    private val getMovieCreditsUseCase: GetMovieCreditsUseCase,
    private val getSimilarMoviesUseCase: GetSimilarMoviesUseCase,
    private val isMovieInWatchlistUseCase: IsMovieInWatchlistUseCase,
    private val addMovieToWatchlistUseCase: AddMovieToWatchlistUseCase,
    private val removeMovieFromWatchlistUseCase: RemoveMovieFromWatchlistUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<MovieDetailsUiState>(MovieDetailsUiState.Loading)
    val uiState: StateFlow<MovieDetailsUiState> = _uiState.asStateFlow()

    private val _trailerUiState = MutableStateFlow<MovieTrailerUiState>(MovieTrailerUiState.Loading)
    val trailerUiState: StateFlow<MovieTrailerUiState> = _trailerUiState.asStateFlow()

    private val _creditsUiState = MutableStateFlow<MovieCreditsUiState>(MovieCreditsUiState.Loading)
    val creditsUiState: StateFlow<MovieCreditsUiState> = _creditsUiState.asStateFlow()

    private val _similarMoviesUiState =
        MutableStateFlow<SimilarMoviesUiState>(SimilarMoviesUiState.Loading)
    val similarMoviesUiState: StateFlow<SimilarMoviesUiState> = _similarMoviesUiState.asStateFlow()

    private val _isInWatchlist = MutableStateFlow(false)
    val isInWatchlist: StateFlow<Boolean> = _isInWatchlist.asStateFlow()

    private val _isWatchlistUpdating = MutableStateFlow(false)
    val isWatchlistUpdating: StateFlow<Boolean> = _isWatchlistUpdating.asStateFlow()

    fun loadMovieDetails(movieId: Int) {
        viewModelScope.launch {
            _uiState.value = MovieDetailsUiState.Loading

            try {
                val movie = getMovieDetailsUseCase(movieId)

                _uiState.value = MovieDetailsUiState.Success(
                    movie = movie
                )
            } catch (e: Exception) {
                _uiState.value = MovieDetailsUiState.Error(
                    message = e.message ?: "Something went wrong"
                )
            }
        }
    }

    fun loadMovieTrailer(movieId: Int) {
        viewModelScope.launch {
            _trailerUiState.value = MovieTrailerUiState.Loading

            try {
                val trailers = getMovieTrailerUseCase(movieId)

                val selectedTrailer = trailers.firstOrNull {
                    it.site.equals("YouTube", ignoreCase = true) && it.type.equals(
                        "Trailer", ignoreCase = true
                    ) && it.official
                } ?: trailers.firstOrNull {
                    it.site.equals("YouTube", ignoreCase = true) && it.type.equals(
                        "Trailer", ignoreCase = true
                    )
                }

                _trailerUiState.value = if (selectedTrailer != null) {
                    MovieTrailerUiState.Success(selectedTrailer)
                } else {
                    MovieTrailerUiState.Empty
                }

            } catch (e: Exception) {
                _trailerUiState.value = MovieTrailerUiState.Error
            }
        }
    }

    fun loadMovieCredits(movieId: Int) {
        viewModelScope.launch {
            _creditsUiState.value = MovieCreditsUiState.Loading

            try {
                val credits = getMovieCreditsUseCase(movieId)

                _creditsUiState.value = if (credits.cast.isEmpty() && credits.crew.isEmpty()) {
                    MovieCreditsUiState.Empty
                } else {
                    MovieCreditsUiState.Success(credits)
                }
            } catch (_: Exception) {
                _creditsUiState.value = MovieCreditsUiState.Error
            }
        }
    }

    fun loadSimilarMovies(movieId: Int) {
        viewModelScope.launch {
            _similarMoviesUiState.value = SimilarMoviesUiState.Loading

            try {
                val similarMovies = getSimilarMoviesUseCase(movieId)

                _similarMoviesUiState.value = if (similarMovies.isEmpty()) {
                    SimilarMoviesUiState.Empty
                } else {
                    SimilarMoviesUiState.Success(similarMovies)
                }
            } catch (_: Exception) {
                _similarMoviesUiState.value = SimilarMoviesUiState.Error
            }
        }
    }

    fun observeWatchlistStatus(movieId: Int) {
        viewModelScope.launch {
            isMovieInWatchlistUseCase(movieId).collect { isSaved ->
                _isInWatchlist.value = isSaved
            }
        }
    }

    fun addToWatchlist(movie: WatchlistMovieEntity) {
        viewModelScope.launch {
            _isWatchlistUpdating.value = true
            try {
                addMovieToWatchlistUseCase(movie)
            } finally {
                _isWatchlistUpdating.value = false
            }
        }
    }

    fun removeFromWatchlist(movieId: Int) {
        viewModelScope.launch {
            _isWatchlistUpdating.value = true
            try {
                removeMovieFromWatchlistUseCase(movieId)
            } finally {
                _isWatchlistUpdating.value = false
            }
        }
    }
}