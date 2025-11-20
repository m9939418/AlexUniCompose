package com.alex.yang.alexunicompose

import android.app.Application
import com.alex.yang.alexunicompose.core.di.initializer.AppInitializers
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
@HiltAndroidApp
class App : Application() {
    @Inject
    lateinit var initializers: AppInitializers

    override fun onCreate() {
        super.onCreate()
        initializers.initialize(this)
    }
}