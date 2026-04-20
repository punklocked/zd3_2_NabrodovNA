package com.example.zd3_2_nabrodovna.data

import com.example.zd3_2_nabrodovna.network.OmdbApiService

class MovieRepository(
    private val api: OmdbApiService,
    private val apiKey: String
) {
    suspend fun loadChannelMovies(channel: MovieChannel): LoadMoviesResult {
        val movies = mutableListOf<Movie>()

        channel.seedTitles.forEach { title ->
            val response = runCatching {
                api.getMovieByTitle(apiKey = apiKey.trim(), title = title)
            }.getOrElse { error ->
                return LoadMoviesResult.Error(error.message ?: "Ошибка сети")
            }

            if (response.response != "True") {
                return LoadMoviesResult.Error(response.error ?: "OMDb вернул пустой ответ")
            }

            response.toMovie()?.let(movies::add)
        }

        return if (movies.isEmpty()) {
            LoadMoviesResult.Error("Список фильмов пуст")
        } else {
            LoadMoviesResult.Success(movies.distinctBy { it.imdbId })
        }
    }

    private fun OmdbMovieResponse.toMovie(): Movie? {
        val imdbIdValue = imdbId ?: return null
        return Movie(
            imdbId = imdbIdValue,
            title = title.orEmpty(),
            year = year.orEmpty(),
            runtime = runtime.orEmpty(),
            genre = genre.orEmpty(),
            imdbRating = imdbRating.orEmpty(),
            plot = plot.orEmpty(),
            posterUrl = poster.orEmpty(),
            director = director.orEmpty(),
            actors = actors.orEmpty()
        )
    }

    sealed class LoadMoviesResult {
        data class Success(val movies: List<Movie>) : LoadMoviesResult()
        data class Error(val message: String) : LoadMoviesResult()
    }
}
