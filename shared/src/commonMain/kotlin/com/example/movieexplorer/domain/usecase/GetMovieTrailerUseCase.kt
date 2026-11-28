class GetMovieTrailerUseCase(
    val repository: MovieRepository
){
    suspend operator fun invoke(movieId: Int): List<MovieTrailer>{
        return repository.getMovieTrailer(movieId)
    }
}