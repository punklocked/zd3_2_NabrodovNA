package com.example.zd3_2_nabrodovna.data

import com.google.gson.annotations.SerializedName

data class OmdbMovieResponse(
    @SerializedName("imdbID") val imdbId: String?,
    @SerializedName("Title") val title: String?,
    @SerializedName("Year") val year: String?,
    @SerializedName("Runtime") val runtime: String?,
    @SerializedName("Genre") val genre: String?,
    @SerializedName("imdbRating") val imdbRating: String?,
    @SerializedName("Plot") val plot: String?,
    @SerializedName("Poster") val poster: String?,
    @SerializedName("Director") val director: String?,
    @SerializedName("Actors") val actors: String?,
    @SerializedName("Response") val response: String?,
    @SerializedName("Error") val error: String?
)
