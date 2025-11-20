package com.alex.yang.alexunicompose.feature.home.data.model

import kotlinx.serialization.Serializable

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
@Serializable
data class NewsDto(
    val id: Long,
    val imgUrl: String?,
    val title: String?,
    val categoryName: String?,
    val publishDatetime: Long,
    val hyperLink: String?
)