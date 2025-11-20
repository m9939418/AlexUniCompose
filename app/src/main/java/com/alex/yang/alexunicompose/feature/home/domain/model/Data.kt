package com.alex.yang.alexunicompose.feature.home.domain.model

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
data class Data(
    val categoryID: Int,
    val categoryName: String,
    val list: List<News>,
    val articleCount: Int,
)
