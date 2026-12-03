import com.example.movieexplorer.domain.model.SimilarMovies

class GetSimilarMoviesUseCase(
    private val movieRepository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int): List<SimilarMovies> {
        return movieRepository.getSimilarMovies(movieId)
    }
}