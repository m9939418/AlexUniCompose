package com.alex.yang.alexunicompose.feature.home.data.repository

import com.alex.yang.alexunicompose.core.network.Resource
import com.alex.yang.alexunicompose.core.network.safeApiCall
import com.alex.yang.alexunicompose.feature.home.data.api.NewsApi
import com.alex.yang.alexunicompose.feature.home.data.mapper.toDomain
import com.alex.yang.alexunicompose.feature.home.domain.model.Data
import com.alex.yang.alexunicompose.feature.home.domain.respository.NewsRepository
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
class NewsRepositoryImpl @Inject constructor(
    val newsApi: NewsApi
) : NewsRepository {
    override suspend fun fetchNews(pageNum: Int): Resource<Data> {
        return safeApiCall(
            request = { newsApi.fetchNews(page = pageNum) },
            response = { resp ->
                Resource.Success(resp.toDomain())
            }
        )
    }
}