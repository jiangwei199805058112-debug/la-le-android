package com.jiangwei.lale.ui.home

fun formatDuration(totalSeconds: Int): String {
    val safeSeconds = totalSeconds.coerceAtLeast(0)
    val minutes = safeSeconds / SecondsPerMinute
    val seconds = safeSeconds % SecondsPerMinute
    return "%02d:%02d".format(minutes, seconds)
}
