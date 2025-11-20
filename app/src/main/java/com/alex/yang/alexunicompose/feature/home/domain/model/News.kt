package com.alex.yang.alexunicompose.feature.home.domain.model

import kotlinx.serialization.Serializable

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
@Serializable
data class News(
    val id: Long,
    val imgUrl: String,
    val title: String,
    val categoryName: String,
    val publishDatetime: Long,
    val hyperLink: String
)