package com.alex.yang.alexunicompose.core.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Created by AlexYang on 2025/11/21.
 *
 *
 */
private const val MINUTE_MILLIS = 60_000L
private const val HOUR_MILLIS = 60 * MINUTE_MILLIS
private const val DAY_MILLIS = 24 * HOUR_MILLIS

private const val RELATIVE_DAY_THRESHOLD = 7

// 共用一個 formatter，避免重複建立物件
private val dateFormatter by lazy {
    SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.TAIWAN)
}

/**
 * 將時間戳 (millis) 轉成「幾分鐘前 / 幾小時前 / 幾天前 / 日期字串」。
 *
 * - 過去 1 分鐘內：顯示「剛剛」
 * - 1 小時內：顯示「x 分鐘前」
 * - 24 小時內：顯示「x 小時前」
 * - 7 天內：顯示「x 天前」
 * - 超過 7 天：顯示具體日期
 */
fun Long.fmtDay(
    nowMillis: Long = System.currentTimeMillis()
): String {
    val eventTime = this

    // 如果是未來時間或非常久以前，防呆一下
    if (eventTime <= 0L) return "-"
    val diff = nowMillis - eventTime
    if (diff < 0L) return "剛剛" // 未來時間：當成剛發生

    val minutes = diff / MINUTE_MILLIS
    val hours = diff / HOUR_MILLIS
    val days = diff / DAY_MILLIS

    return when {
        minutes < 1 -> "剛剛"
        minutes < 60 -> "${minutes} 分鐘前"
        hours < 24 -> "${hours} 小時前"
        days < RELATIVE_DAY_THRESHOLD -> "${days} 天前"
        else -> dateFormatter.format(Date(eventTime))
    }
}