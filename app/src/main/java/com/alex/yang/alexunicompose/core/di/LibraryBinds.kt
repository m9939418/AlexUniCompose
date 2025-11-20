package com.alex.yang.alexunicompose.core.di

import com.alex.yang.alexunicompose.core.di.initializer.AppInitializer
import com.alex.yang.alexunicompose.core.di.initializer.CoilInitializer
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class LibraryBinds {
    @Binds
    @IntoSet
    abstract fun provideCoilInitializer(impl: CoilInitializer): AppInitializer
}