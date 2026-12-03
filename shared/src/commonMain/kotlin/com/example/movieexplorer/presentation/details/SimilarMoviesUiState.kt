import com.example.movieexplorer.domain.model.SimilarMovies

sealed interface SimilarMoviesUiState {
    data object Loading: SimilarMoviesUiState

    data class Success(
        val similarMovies: List<SimilarMovies>
    ): SimilarMoviesUiState

    data object Empty: SimilarMoviesUiState

    data object Error: SimilarMoviesUiState
}