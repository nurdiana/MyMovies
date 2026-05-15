package com.nurdiana.mymovies.core.data.source.remote.network

import com.nurdiana.mymovies.core.data.source.remote.response.ListMovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("movie/now_playing")
    suspend fun getMovies(
        @Query("api_key") apiKey: String = "1ef8e71ceb2a06d127051c75f8df6bd7"
    ): ListMovieResponse
}
