package com.movie.data

import com.google.gson.Gson
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import kotlin.jvm.java

data class OmdbSearchResponse(
    val Search: List<MovieDto>?,
    val totalResults: String,
    val Response: String,
    val Error: String
)

data class MovieDto (
    val Title: String,
    val Year: String,
    val Type: String,
    val Poster: String,
    val imdbID: String
)

interface OmdbApi {
    @GET("/")
    suspend fun  searchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") title: String
    ): OmdbSearchResponse
}

object OmdbClient {
    private const val BASE_URL = "https://omdbapi.com/"

    val api: OmdbApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory((GsonConverterFactory.create()))
        .build()
        .create(OmdbApi::class.java)
}