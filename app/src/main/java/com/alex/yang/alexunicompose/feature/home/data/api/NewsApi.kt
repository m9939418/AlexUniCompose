package com.alex.yang.alexunicompose.feature.home.data.api

import com.alex.yang.alexunicompose.core.network.BaseDto
import com.alex.yang.alexunicompose.feature.home.data.model.NewsDto
import com.alex.yang.alexunicompose.feature.home.data.paging.NewsPagingSource.Companion.DEFAULT_PAGE_SIZE
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
interface NewsApi {
    @GET("/api/List/2608")
    suspend fun fetchNews(
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = DEFAULT_PAGE_SIZE,
    ): Response<BaseDto<List<NewsDto>>>
}