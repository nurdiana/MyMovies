package com.nurdiana.mymovies.core.domain.usecase

import com.nurdiana.mymovies.core.domain.Resource
import com.nurdiana.mymovies.core.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieUseCase {
    fun getAllMovie(): Flow<Resource<List<Movie>>>
    fun getFavoriteMovie(): Flow<List<Movie>>
    suspend fun setFavoriteMovie(movie: Movie, state: Boolean)
}
