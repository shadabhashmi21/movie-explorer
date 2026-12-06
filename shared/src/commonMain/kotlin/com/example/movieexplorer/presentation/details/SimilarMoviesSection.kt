import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.movieexplorer.core.utils.formatMovieRating

@Composable
fun SimilarMoviesSection(
    similarMoviesUiState: SimilarMoviesUiState, onMovieClick: (Int) -> Unit
) {
    when (similarMoviesUiState) {
        is SimilarMoviesUiState.Loading -> {
            CircularProgressIndicator(
                modifier = Modifier.padding(16.dp).size(28.dp)
            )
        }

        is SimilarMoviesUiState.Success -> {
            Column(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
            ) {
                Text(
                    text = "Similar Movies",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = similarMoviesUiState.similarMovies, key = { it.id }) { movie ->
                        Column(
                            modifier = Modifier.width(120.dp).clickable { onMovieClick(movie.id) },
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val posterUrl = movie.posterPath?.let {
                                "https://image.tmdb.org/t/p/w342$it"
                            }

                            Box(
                                modifier = Modifier.fillMaxWidth().height(180.dp)
                                    .clip(RoundedCornerShape(10.dp)).background(Color.DarkGray),
                                contentAlignment = Alignment.Center
                            ) {
                                if (posterUrl != null) {
                                    AsyncImage(
                                        model = posterUrl,
                                        contentDescription = movie.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Movie,
                                        contentDescription = "Poster unavailable",
                                        tint = Color.LightGray,
                                        modifier = Modifier.size(48.dp)
                                    )
                                }
                            }

                            Text(
                                text = movie.title,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.SemiBold,
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            Text(
                                text = formatMovieRating(movie.voteAverage),
                                color = Color.LightGray,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }

        is SimilarMoviesUiState.Empty -> Unit

        is SimilarMoviesUiState.Error -> {
            Text(
                text = "Unable to load similar movies",
                color = Color.LightGray,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
