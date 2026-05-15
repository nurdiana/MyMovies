package com.nurdiana.mymovies.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nurdiana.mymovies.core.domain.model.Movie
import com.nurdiana.mymovies.core.domain.usecase.MovieUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(private val movieUseCase: MovieUseCase) : ViewModel() {
    fun setFavoriteMovie(movie: Movie, newStatus: Boolean) {
        viewModelScope.launch {
            movieUseCase.setFavoriteMovie(movie, newStatus)
        }
    }
}
