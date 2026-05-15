package com.nurdiana.mymovies.core.di

import com.nurdiana.mymovies.core.data.MovieRepository
import com.nurdiana.mymovies.core.domain.repository.IMovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module(includes = [NetworkModule::class, DatabaseModule::class])
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindRepository(movieRepository: MovieRepository): IMovieRepository
}
