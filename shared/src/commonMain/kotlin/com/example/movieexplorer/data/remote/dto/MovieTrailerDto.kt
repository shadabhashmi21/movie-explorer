import kotlinx.serialization.Serializable

@Serializable
data class MovieTrailerResponseDto(
    val id: Int,
    val results: List<MovieTrailerDto>
)

@Serializable
data class MovieTrailerDto(
    val id: String,
    val key: String,
    val name: String,
    val site: String,
    val type: String,
    val official: Boolean = false,
)