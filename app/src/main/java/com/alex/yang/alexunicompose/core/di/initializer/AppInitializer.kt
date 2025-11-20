package com.alex.yang.alexunicompose.core.di.initializer

import android.app.Application

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
interface AppInitializer {
    fun initialize(application: Application)
}