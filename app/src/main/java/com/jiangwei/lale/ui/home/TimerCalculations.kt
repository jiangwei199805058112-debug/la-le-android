package com.jiangwei.lale.ui.home

const val SecondsPerMinute = 60

fun calculateElapsedSeconds(
    startedAtMillis: Long?,
    nowMillis: Long
): Int {
    if (startedAtMillis == null || nowMillis <= startedAtMillis) {
        return 0
    }

    return ((nowMillis - startedAtMillis) / 1000L).toInt()
}

fun calculateRemainingSeconds(
    targetSeconds: Int,
    elapsedSeconds: Int
): Int = (targetSeconds - elapsedSeconds).coerceAtLeast(0)

fun calculateProgress(
    targetSeconds: Int,
    elapsedSeconds: Int
): Float {
    if (targetSeconds <= 0) {
        return 0f
    }

    return (elapsedSeconds.toFloat() / targetSeconds.toFloat()).coerceIn(0f, 1f)
}

fun isOvertime(
    targetSeconds: Int,
    elapsedSeconds: Int
): Boolean = targetSeconds > 0 && elapsedSeconds >= targetSeconds
