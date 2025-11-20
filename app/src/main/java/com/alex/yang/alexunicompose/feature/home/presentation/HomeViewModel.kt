package com.alex.yang.alexunicompose.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.alex.yang.alexunicompose.feature.home.domain.model.News
import com.alex.yang.alexunicompose.feature.home.domain.usecase.FetchNewsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    useCase: FetchNewsUseCase
) : ViewModel() {
    val newsPagingFlow: Flow<PagingData<News>> =
        useCase()
            .cachedIn(viewModelScope)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Lazily,
                initialValue = PagingData.empty()
            )
}