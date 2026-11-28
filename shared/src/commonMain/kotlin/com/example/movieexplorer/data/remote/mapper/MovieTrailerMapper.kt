fun MovieTrailerDto.toMovieTrailer(): MovieTrailer{
    return MovieTrailer(
        id = id,
        key = key,
        name = name,
        site = site,
        type = type,
        official = official,
    )
}