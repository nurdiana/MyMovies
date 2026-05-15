package com.nurdiana.mymovies.core.domain.repository

import com.nurdiana.mymovies.core.domain.model.Movie
import com.nurdiana.mymovies.core.domain.Resource
import kotlinx.coroutines.flow.Flow

interface IMovieRepository {
    fun getAllMovie(): Flow<Resource<List<Movie>>>
    fun getFavoriteMovie(): Flow<List<Movie>>
    suspend fun setFavoriteMovie(movie: Movie, state: Boolean)
}
