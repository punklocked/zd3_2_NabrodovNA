package com.example.zd3_2_nabrodovna.network

import com.example.zd3_2_nabrodovna.data.OmdbMovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApiService {
    @GET("/")
    suspend fun getMovieByTitle(
        @Query("apikey") apiKey: String,
        @Query("t") title: String,
        @Query("type") type: String = "movie"
    ): OmdbMovieResponse
}
