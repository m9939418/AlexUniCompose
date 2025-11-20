package com.alex.yang.alexunicompose.feature.home.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.alex.yang.alexunicompose.core.network.Resource
import com.alex.yang.alexunicompose.feature.home.domain.model.News
import com.alex.yang.alexunicompose.feature.home.domain.respository.NewsRepository

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
class NewsPagingSource(
    private val repository: NewsRepository
) : PagingSource<Int, News>() {
    companion object {
        const val DEFAULT_PAGE_SIZE = 20
    }

    override fun getRefreshKey(state: PagingState<Int, News>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, News> {
        val currentPage = params.key ?: 1

        return try {
            when (val result = repository.fetchNews(currentPage)) {
                is Resource.Success -> {
                    val data = result.data
                    val list = data.list

                    val pageSize = if (list.isNotEmpty()) list.size else DEFAULT_PAGE_SIZE

                    val totalPages = if (pageSize > 0) (data.articleCount + pageSize - 1) / pageSize else 1

                    LoadResult.Page(
                        data = data.list,
                        prevKey = if (currentPage == 1) null else currentPage - 1,
                        nextKey = if (data.list.isEmpty() || currentPage >= totalPages) null else currentPage + 1
                    )
                }

                is Resource.Error -> {
                    LoadResult.Error(Exception(result.message))
                }
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}