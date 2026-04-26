package com.irvingr.instadev.data.di

import com.irvingr.instadev.data.repository.AuthRepositoryImpl
import com.irvingr.instadev.domain.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    @Provides
    fun provideAuthRepository(api:ApiServices): AuthRepository{
        return AuthRepositoryImpl(api)
    }
}