package com.jiangwei.lale.ui.home

import androidx.compose.runtime.saveable.listSaver

data class ToiletTimerState(
    val selectedDurationMinutes: Int = DefaultDurationMinutes,
    val startedAtMillis: Long? = null
) {
    val isSessionActive: Boolean
        get() = startedAtMillis != null

    val targetSeconds: Int
        get() = selectedDurationMinutes * SecondsPerMinute

    fun selectDuration(durationMinutes: Int): ToiletTimerState {
        if (isSessionActive) {
            return this
        }

        return copy(selectedDurationMinutes = normalizeDuration(durationMinutes))
    }

    fun start(nowMillis: Long): ToiletTimerState = copy(startedAtMillis = nowMillis)

    fun finish(): ToiletTimerState = copy(startedAtMillis = null)

    companion object {
        const val DefaultDurationMinutes = 10
        const val NoStartMillis = -1L

        val DurationOptions = listOf(5, 10, 15)

        val Saver = listSaver<ToiletTimerState, Long>(
            save = {
                listOf(
                    it.selectedDurationMinutes.toLong(),
                    it.startedAtMillis ?: NoStartMillis
                )
            },
            restore = { savedValues ->
                val selectedDuration = savedValues
                    .getOrNull(0)
                    ?.toInt()
                    ?.let(::normalizeDuration)
                    ?: DefaultDurationMinutes
                val startedAt = savedValues
                    .getOrNull(1)
                    ?.takeIf { it != NoStartMillis }

                ToiletTimerState(
                    selectedDurationMinutes = selectedDuration,
                    startedAtMillis = startedAt
                )
            }
        )
    }
}

data class TimerUiState(
    val selectedDurationMinutes: Int,
    val isSessionActive: Boolean,
    val elapsedSeconds: Int,
    val remainingSeconds: Int,
    val progress: Float,
    val isOvertime: Boolean
)

fun ToiletTimerState.toTimerUiState(nowMillis: Long): TimerUiState {
    val elapsedSeconds = calculateElapsedSeconds(
        startedAtMillis = startedAtMillis,
        nowMillis = nowMillis
    )
    val remainingSeconds = calculateRemainingSeconds(
        targetSeconds = targetSeconds,
        elapsedSeconds = elapsedSeconds
    )
    val hasExceededTarget = isSessionActive && isOvertime(
        targetSeconds = targetSeconds,
        elapsedSeconds = elapsedSeconds
    )

    return TimerUiState(
        selectedDurationMinutes = selectedDurationMinutes,
        isSessionActive = isSessionActive,
        elapsedSeconds = elapsedSeconds,
        remainingSeconds = remainingSeconds,
        progress = calculateProgress(
            targetSeconds = targetSeconds,
            elapsedSeconds = elapsedSeconds
        ),
        isOvertime = hasExceededTarget
    )
}

private fun normalizeDuration(durationMinutes: Int): Int {
    return if (durationMinutes in ToiletTimerState.DurationOptions) {
        durationMinutes
    } else {
        ToiletTimerState.DefaultDurationMinutes
    }
}
