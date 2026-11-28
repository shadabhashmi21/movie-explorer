sealed class MovieTrailerUiState {
    data object Loading: MovieTrailerUiState()

    data class Success(
        val trailer: MovieTrailer
    ): MovieTrailerUiState()

    data object Empty: MovieTrailerUiState()

    data object Error: MovieTrailerUiState()
}