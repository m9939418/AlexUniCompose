package com.alex.yang.alexunicompose.core.di.initializer

import android.app.Application
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
class AppInitializers @Inject constructor(
    private val initializers: Set<@JvmSuppressWildcards AppInitializer>
) {
    fun initialize(application: Application) {
        initializers.forEach {
            it.initialize(application)
        }
    }
}