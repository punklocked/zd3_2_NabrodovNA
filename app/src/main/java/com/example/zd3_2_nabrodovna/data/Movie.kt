package com.example.zd3_2_nabrodovna.data

import java.io.Serializable

data class Movie(
    val imdbId: String,
    val title: String,
    val year: String,
    val runtime: String,
    val genre: String,
    val imdbRating: String,
    val plot: String,
    val posterUrl: String,
    val director: String,
    val actors: String
) : Serializable
