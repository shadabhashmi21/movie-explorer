import com.example.movieexplorer.domain.model.MovieCredits

class GetMovieCreditsUseCase(
    private val movieRepository: MovieRepository
){
    suspend operator fun invoke(movieId: Int): MovieCredits{
        return movieRepository.getMovieCredits(movieId)
    }
}