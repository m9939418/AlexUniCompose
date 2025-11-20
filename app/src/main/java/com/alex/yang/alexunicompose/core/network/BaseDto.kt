package com.alex.yang.alexunicompose.core.network

import kotlinx.serialization.Serializable

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
@Serializable
data class BaseDto<out T>(
    val code: Int,
    val data: BaseDataDto<T>
) {
    val isSuccessful: Boolean
        get() = code == 200

    @Serializable
    data class BaseDataDto<out T>(
        val categoryID: Int?,
        val categoryName: String?,
        val list: T,
        val articleCount: Int,
    )
}