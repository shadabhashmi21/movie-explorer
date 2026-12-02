import com.example.movieexplorer.domain.model.MovieCredits

sealed class MovieCreditsUiState {
    data object Loading: MovieCreditsUiState()

    data class Success(val credits: MovieCredits): MovieCreditsUiState()

    data object Empty: MovieCreditsUiState()

    data object Error: MovieCreditsUiState()
}