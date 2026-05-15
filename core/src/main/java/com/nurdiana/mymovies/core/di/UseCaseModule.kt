package com.nurdiana.mymovies.core.di

import com.nurdiana.mymovies.core.domain.usecase.MovieInteractor
import com.nurdiana.mymovies.core.domain.usecase.MovieUseCase
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class UseCaseModule {

    @Binds
    abstract fun bindMovieUseCase(movieInteractor: MovieInteractor): MovieUseCase
}
