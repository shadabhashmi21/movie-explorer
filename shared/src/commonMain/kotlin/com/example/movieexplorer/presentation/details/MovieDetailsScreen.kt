package com.example.movieexplorer.presentation.details

import MovieCreditsUiState
import MovieDetailsUiState
import MovieDetailsViewModel
import MovieTrailerUiState
import SimilarMoviesUiState
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.movieexplorer.core.utils.formatMovieRating
import com.example.movieexplorer.core.utils.formatReleaseYear
import com.example.movieexplorer.core.utils.formatRuntime
import com.example.movieexplorer.core.utils.getMovieBackdropUrl
import com.example.movieexplorer.domain.model.CrewMember
import com.example.movieexplorer.domain.model.MovieDetails
import org.koin.compose.viewmodel.koinViewModel
import com.example.movieexplorer.data.local.entity.WatchlistMovieEntity

@Composable
fun MovieDetailsScreen(
    movieId: Int,
    viewModel: MovieDetailsViewModel = koinViewModel(),
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val trailerUiState by viewModel.trailerUiState.collectAsStateWithLifecycle()
    val creditsUiState by viewModel.creditsUiState.collectAsStateWithLifecycle()
    val similarMoviesUiState by viewModel.similarMoviesUiState.collectAsStateWithLifecycle()
    val isInWatchlist by viewModel.isInWatchlist.collectAsStateWithLifecycle()
    val isWatchlistUpdating by viewModel.isWatchlistUpdating.collectAsStateWithLifecycle()

    LaunchedEffect(movieId) {
        viewModel.loadMovieDetails(movieId)
        viewModel.loadMovieTrailer(movieId)
        viewModel.loadMovieCredits(movieId)
        viewModel.loadSimilarMovies(movieId)
        viewModel.observeWatchlistStatus(movieId)
    }

    val listState = rememberLazyListState()

    when (val state = uiState) {

        is MovieDetailsUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }

        is MovieDetailsUiState.Success -> {
            MovieDetailsContent(
                movieDetails = state.movie,
                trailerUiState = trailerUiState,
                creditsUiState = creditsUiState,
                similarMoviesUiState = similarMoviesUiState,
                onBackClick = onBackClick,
                onMovieClick = onMovieClick,
                listState = listState,
                isInWatchlist = isInWatchlist,
                onWatchlistClick = {
                    if (isInWatchlist) {
                        viewModel.removeFromWatchlist(state.movie.id)
                    } else {
                        viewModel.addToWatchlist(
                            WatchlistMovieEntity(
                                id = state.movie.id,
                                title = state.movie.title,
                                posterPath = state.movie.posterPath,
                                voteAverage = state.movie.voteAverage,
                                releaseDate = state.movie.releaseDate
                            )
                        )
                    }
                },
                isWatchlistUpdating = isWatchlistUpdating,
            )
        }

        is MovieDetailsUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
private fun MovieDetailsContent(
    movieDetails: MovieDetails,
    trailerUiState: MovieTrailerUiState,
    creditsUiState: MovieCreditsUiState,
    similarMoviesUiState: SimilarMoviesUiState,
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    listState: LazyListState,
    isInWatchlist: Boolean,
    onWatchlistClick: () -> Unit,
    isWatchlistUpdating: Boolean,
) {
    val backdropUrl = getMovieBackdropUrl(movieDetails.backdropPath)

    LazyColumn(modifier = Modifier.fillMaxSize(), state = listState) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.DarkGray)
            )
            {
                if (backdropUrl != null) {
                    AsyncImage(
                        model = backdropUrl,
                        contentDescription = movieDetails.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.BrokenImage,
                        contentDescription = "Image unavailable",
                        tint = Color.LightGray,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(16.dp)
                        .background(
                            color = Color.Black.copy(alpha = 0.5f),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(MaterialTheme.colorScheme.background),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = movieDetails.title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Left,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating",
                            tint = Color(0xFFF5C518),
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = formatMovieRating(movieDetails.voteAverage),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Text(
                        text = formatReleaseYear(movieDetails.releaseDate),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.LightGray
                    )

                    formatRuntime(movieDetails.runtime)?.let { runtime ->
                        Text(
                            text = runtime,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.LightGray
                        )
                    }
                }

                WatchlistButton(
                    isInWatchlist = isInWatchlist,
                    onClick = onWatchlistClick,
                    isLoading = isWatchlistUpdating,
                )
            }
        }

        if (!movieDetails.tagline.isNullOrBlank()) {
            item {
                Text(
                    text = movieDetails.tagline,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontStyle = FontStyle.Italic
                    ),
                    color = Color.LightGray,
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 12.dp
                    ),
                    textAlign = TextAlign.Start
                )
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                movieDetails.genres.forEach { genre ->
                    Box(
                        modifier = Modifier
                            .background(
                                color = Color(0xFF30343B),
                                shape = CircleShape
                            )
                            .padding(
                                horizontal = 12.dp,
                                vertical = 6.dp
                            )
                    ) {
                        Text(
                            text = genre,
                            color = Color(0xFFE5E7EB),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Overview",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = movieDetails.overview.ifBlank {
                        "No overview available for this overview."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.LightGray,
                    lineHeight = 22.sp
                )
            }
        }

        item {
            MovieCreditsSection(
                creditsUiState = creditsUiState
            )
        }

        item {
            MovieTrailerSection(
                trailerUiState = trailerUiState
            )
        }

        item {
            SimilarMoviesSection(
                similarMoviesUiState = similarMoviesUiState,
                onMovieClick = onMovieClick
            )
        }
    }
}

@Composable
private fun MovieTrailerSection(
    trailerUiState: MovieTrailerUiState
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Trailer",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        when (trailerUiState) {

            is MovieTrailerUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.size(28.dp)
                )
            }

            is MovieTrailerUiState.Success -> {
                MovieTrailerPlayer(
                    trailer = trailerUiState.trailer
                )
            }

            is MovieTrailerUiState.Empty -> {
                Text(
                    text = "No trailer available",
                    color = Color.LightGray
                )
            }

            is MovieTrailerUiState.Error -> {
                Text(
                    text = "Unable to load trailer",
                    color = Color.LightGray
                )
            }
        }
    }
}

@Composable
private fun MovieCreditsSection(
    creditsUiState: MovieCreditsUiState
) {
    when (creditsUiState) {
        is MovieCreditsUiState.Loading -> {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(16.dp)
                    .size(28.dp)
            )
        }

        is MovieCreditsUiState.Success -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Text(
                    text = "Cast",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = creditsUiState.credits.cast.sortedBy {
                            it.order
                        }.take(15),
                        key = { it.id }
                    ) { castMember ->
                        Column(
                            modifier = Modifier.width(110.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val profileUrl = castMember.profilePath?.let {
                                "https://image.tmdb.org/t/p/w185$it"
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(145.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.DarkGray),
                                contentAlignment = Alignment.Center
                            ) {
                                if (profileUrl != null) {
                                    AsyncImage(
                                        model = profileUrl,
                                        contentDescription = castMember.name,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = "Profile unavailable",
                                        tint = Color.LightGray,
                                        modifier = Modifier.size(48.dp)
                                    )
                                }
                            }

                            Text(
                                text = castMember.name,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.SemiBold,
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )

                            Text(
                                text = castMember.character,
                                color = Color.LightGray,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }

                MovieCrewSection(
                    crew = creditsUiState.credits.crew
                )
            }
        }

        is MovieCreditsUiState.Empty -> {
            Text(
                text = "No cast information available",
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(16.dp)
            )
        }

        is MovieCreditsUiState.Error -> {
            Text(
                text = "Unable to load cast information",
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
private fun MovieCrewSection(
    crew: List<CrewMember>
) {
    val importantJobs = listOf(
        "Director",
        "Writer",
        "Screenplay",
        "Producer",
        "Director of Photography",
        "Original Music Composer"
    )

    val selectedCrew = crew.filter { member ->
        member.job in importantJobs
    }

    if (selectedCrew.isNotEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 20.dp
                ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Crew",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            selectedCrew.forEach { member ->
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = member.name,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = member.job,
                        color = Color.LightGray,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
private fun WatchlistButton(
    isInWatchlist: Boolean,
    onClick: () -> Unit,
    isLoading: Boolean
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        enabled = !isLoading
    ) {
        if(isLoading){
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                strokeWidth = 2.dp
            )
        }else{
            Text(
                text = if (isInWatchlist) {
                    "Remove from Watchlist"
                } else {
                    "Add to Watchlist"
                }
            )
        }
    }
}