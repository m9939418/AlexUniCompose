package com.alex.yang.alexunicompose.feature.home.presentation.di

import com.alex.yang.alexunicompose.feature.home.data.repository.NewsRepositoryImpl
import com.alex.yang.alexunicompose.feature.home.domain.respository.NewsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class NewsBinds {
    @Binds
    @Singleton
    abstract fun bindNewsRepository(impl: NewsRepositoryImpl): NewsRepository
}