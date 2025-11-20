package com.alex.yang.alexunicompose.feature.home.domain.respository

import com.alex.yang.alexunicompose.core.network.Resource
import com.alex.yang.alexunicompose.feature.home.domain.model.Data

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
interface NewsRepository {
    suspend fun fetchNews(pageNum: Int): Resource<Data>
}