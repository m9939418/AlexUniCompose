package com.alex.yang.alexunicompose.feature.home.domain.usecase

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.alex.yang.alexunicompose.feature.home.data.paging.NewsPagingSource
import com.alex.yang.alexunicompose.feature.home.domain.model.News
import com.alex.yang.alexunicompose.feature.home.domain.respository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
class FetchNewsUseCase @Inject constructor(
    val repository: NewsRepository
) {
    operator fun invoke(): Flow<PagingData<News>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 2,
                enablePlaceholders = false,
                initialLoadSize = 20,
            ),
            pagingSourceFactory = {
                NewsPagingSource(repository)
            }
        ).flow
    }
}