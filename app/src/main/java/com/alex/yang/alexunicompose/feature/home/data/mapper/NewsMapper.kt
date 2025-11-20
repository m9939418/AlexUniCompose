package com.alex.yang.alexunicompose.feature.home.data.mapper

import com.alex.yang.alexunicompose.core.network.BaseDto
import com.alex.yang.alexunicompose.feature.home.data.model.NewsDto
import com.alex.yang.alexunicompose.feature.home.domain.model.Data
import com.alex.yang.alexunicompose.feature.home.domain.model.News

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
fun NewsDto.toDomain() =
    News(
        id = id,
        imgUrl = imgUrl.orEmpty(),
        title = title.orEmpty(),
        categoryName = categoryName.orEmpty(),
        publishDatetime = publishDatetime,
        hyperLink = hyperLink.orEmpty()
    )

fun BaseDto<List<NewsDto>>.toDomain() =
    Data(
        categoryID = data.categoryID ?: 0,
        categoryName = data.categoryName.orEmpty(),
        list = data.list.map { it.toDomain() },
        articleCount = data.articleCount,
    )