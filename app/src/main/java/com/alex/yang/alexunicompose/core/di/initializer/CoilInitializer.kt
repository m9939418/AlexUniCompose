package com.alex.yang.alexunicompose.core.di.initializer

import android.app.Application
import coil.Coil
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
class CoilInitializer @Inject constructor() : AppInitializer {
    override fun initialize(application: Application) {
        Coil.setImageLoader(
            ImageLoader.Builder(application)
                .okHttpClient {
                    OkHttpClient.Builder()
                        .connectTimeout(10, TimeUnit.SECONDS)
                        .readTimeout(15, TimeUnit.SECONDS)
                        .retryOnConnectionFailure(true)
                        .build()
                }
                .memoryCache {
                    MemoryCache.Builder(application)
                        .maxSizePercent(0.25)
                        .weakReferencesEnabled(true)
                        .build()
                }
                .diskCache {
                    DiskCache.Builder()
                        .directory(application.cacheDir.resolve("uni_image_cache"))
                        .maxSizePercent(0.04)
                        .cleanupDispatcher(Dispatchers.IO)
                        .build()
                }
                .build()
        )
    }
}