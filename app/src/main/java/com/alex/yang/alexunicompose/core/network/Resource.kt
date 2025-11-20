package com.alex.yang.alexunicompose.core.network

/**
 * Created by AlexYang on 2025/11/20.
 *
 *
 */
sealed interface Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>
    data class Error(val message: String) : Resource<Nothing>
}