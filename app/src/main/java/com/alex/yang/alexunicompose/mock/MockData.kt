package com.alex.yang.alexunicompose.mock

import androidx.paging.PagingData
import com.alex.yang.alexunicompose.feature.home.domain.model.News
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
fun fakeNewsPagingData(): Flow<PagingData<News>> {
    return flowOf(PagingData.from(mockNews))
}

val mockNews = listOf(
    News(
        id = 20251120003719,
        imgUrl = "https://images.chinatimes.com/newsphoto/2025-11-20/330/20251120003878.jpg",
        title = "太平公主佔盡優勢 卻敵不過侄子李隆基 原因揭密",
        categoryName = "歷史",
        1763658453000,
        hyperLink = ""
    ),

    News(
        id = 20251120003374,
        imgUrl = "https://images.chinatimes.com/newsphoto/2025-11-20/330/20251120003403.jpg",
        title = "朱元璋宴請百官 劉伯溫見杯底4字後告老還鄉",
        categoryName = "歷史",
        1763654933000,
        hyperLink = ""
    ),


    News(
        id = 20251120002942,
        imgUrl = "https://images.chinatimes.com/newsphoto/2025-11-20/330/20251120002958.jpg",
        title = "明十三陵是皇陵聖地 竟藏太監墓 清順治帝還兩度為他立碑",
        categoryName = "歷史",
        1763658453000,
        hyperLink = ""
    ),

    News(
        id = 20251120003719,
        imgUrl = "https://images.chinatimes.com/newsphoto/2025-11-20/330/20251120003878.jpg",
        title = "太平公主佔盡優勢 卻敵不過侄子李隆基 原因揭密",
        categoryName = "歷史",
        1763658453000,
        hyperLink = ""
    ),

    News(
        id = 20251120003719,
        imgUrl = "https://images.chinatimes.com/newsphoto/2025-11-20/330/20251120003878.jpg",
        title = "太平公主佔盡優勢 卻敵不過侄子李隆基 原因揭密",
        categoryName = "歷史",
        1763658453000,
        hyperLink = ""
    )
)