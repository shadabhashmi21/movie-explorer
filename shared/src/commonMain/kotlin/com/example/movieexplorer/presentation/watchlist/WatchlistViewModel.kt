import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity
import com.example.movieexplorer.domain.usecase.AddMovieToWatchlistUseCase
import com.example.movieexplorer.domain.usecase.GetWatchlistUseCase
import com.example.movieexplorer.domain.usecase.IsMovieInWatchlistUseCase
import com.example.movieexplorer.domain.usecase.RemoveMovieFromWatchlistUseCase
import com.example.movieexplorer.presentation.watchlist.WatchlistUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class WatchlistViewModel(
    private val addMovieToWatchlistUseCase: AddMovieToWatchlistUseCase,
    private val removeMovieFromWatchlistUseCase: RemoveMovieFromWatchlistUseCase,
    private val getWatchlistUseCase: GetWatchlistUseCase,
    private val isMovieInWatchlistUseCase: IsMovieInWatchlistUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(WatchlistUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeWatchlist()
    }

    private fun observeWatchlist() {
        viewModelScope.launch {
            getWatchlistUseCase().catch { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false, error = exception.message
                )
            }.collect { movies ->
                _uiState.value = WatchlistUiState(
                    isLoading = false, movies = movies
                )
            }
        }
    }

    fun addMovie(movie: WatchlistMovieEntity) {
        viewModelScope.launch {
            addMovieToWatchlistUseCase(movie)
        }
    }

    fun removeMovie(movieId: Int) {
        viewModelScope.launch {
            removeMovieFromWatchlistUseCase(movieId)
        }
    }

    fun isMovieInWatchlist(movieId: Int) = isMovieInWatchlistUseCase(movieId)
}