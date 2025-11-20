package com.alex.yang.alexunicompose.feature.home.presentation

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.alex.yang.alexunicompose.core.component.AppFAButton
import com.alex.yang.alexunicompose.core.component.CachedAsyncImage
import com.alex.yang.alexunicompose.core.component.CircleLoading
import com.alex.yang.alexunicompose.core.component.EmptyData
import com.alex.yang.alexunicompose.core.component.FooterError
import com.alex.yang.alexunicompose.core.component.FooterLoading
import com.alex.yang.alexunicompose.core.component.FooterNoData
import com.alex.yang.alexunicompose.core.component.NetworkError
import com.alex.yang.alexunicompose.core.utils.fmtDay
import com.alex.yang.alexunicompose.feature.home.domain.model.News
import com.alex.yang.alexunicompose.mock.fakeNewsPagingData
import com.alex.yang.alexunicompose.ui.theme.AlexUniComposeTheme
import kotlinx.coroutines.launch

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    newsPagingFlow: LazyPagingItems<News>,
    onItemClick: (String) -> Unit = { }
) {
    val refresh = newsPagingFlow.loadState.refresh
    val count = newsPagingFlow.itemCount

    when {
        refresh is LoadState.Loading && count == 0 -> {
            CircleLoading()
        }

        refresh is LoadState.Error && count == 0 -> {
            NetworkError(
                modifier = Modifier.fillMaxSize(),
                message = refresh.error.message,
                onRetry = { newsPagingFlow.retry() }
            )
        }

        refresh is LoadState.NotLoading && count == 0 -> {
            EmptyData(onRetry = { newsPagingFlow.retry() })
        }

        else -> {
            NewsItem(lazyPagingItems = newsPagingFlow, onClick = onItemClick)
        }
    }
}

@Composable
private fun NewsItem(lazyPagingItems: LazyPagingItems<News>, onClick: (String) -> Unit) {
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val isListNotTop by remember {
        derivedStateOf { listState.canScrollBackward }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(vertical = 60.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            state = listState
        ) {
            items(
                count = lazyPagingItems.itemCount,
                key = lazyPagingItems.itemKey { it.id }
            ) { index ->
                lazyPagingItems[index]?.let { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .clickable { onClick(item.hyperLink) },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                    ) {
                        CachedAsyncImage(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f),
                            imageUrl = item.imgUrl
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = item.categoryName,
                            style = TextStyle(
                                fontSize = 12.sp
                            ),
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                        )

                        Text(
                            text = item.title,
                            style = TextStyle(
                                fontSize = 16.sp
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)
                        )

                        Text(
                            text = item.publishDatetime.fmtDay(),
                            style = TextStyle(
                                fontSize = 12.sp
                            ),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    if (index < lazyPagingItems.itemCount - 1) {
                        HorizontalDivider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp),
                            thickness = 2.dp,
                            color = MaterialTheme.colorScheme.surface
                        )
                    }
                }
            }

            // 處理載入更多狀態
            when (val appendState = lazyPagingItems.loadState.append) {
                LoadState.Loading -> {
                    item("load:more:loading") {
                        FooterLoading()
                    }
                }

                is LoadState.Error -> {
                    item(key = "load:more:error") { FooterError(onRetry = { lazyPagingItems.retry() }) }
                }

                is LoadState.NotLoading -> {
                    if (appendState.endOfPaginationReached && lazyPagingItems.itemCount > 0) {
                        item(key = "load:more:no_data") { FooterNoData() }
                    }
                }
            }
        }

        AppFAButton(
            modifier = Modifier.align(Alignment.BottomEnd),
            visible = isListNotTop,
            onClick = {
                scope.launch { listState.scrollToItem(0, 0) }
            }
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Light Mode"
)
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Mode"
)
@Composable
fun HomeScreenPreview() {
    AlexUniComposeTheme {
        HomeScreen(
            newsPagingFlow = fakeNewsPagingData().collectAsLazyPagingItems()
        )
    }
}