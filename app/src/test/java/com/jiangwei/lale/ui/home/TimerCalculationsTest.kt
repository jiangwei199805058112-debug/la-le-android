package com.jiangwei.lale.ui.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TimerCalculationsTest {
    @Test
    fun formatDuration_formatsMinutesAndSeconds() {
        assertEquals("00:00", formatDuration(0))
        assertEquals("00:09", formatDuration(9))
        assertEquals("01:05", formatDuration(65))
        assertEquals("10:00", formatDuration(600))
    }

    @Test
    fun calculateElapsedSeconds_usesStartedAtAndNow() {
        assertEquals(0, calculateElapsedSeconds(startedAtMillis = null, nowMillis = 10_000L))
        assertEquals(0, calculateElapsedSeconds(startedAtMillis = 10_000L, nowMillis = 9_000L))
        assertEquals(5, calculateElapsedSeconds(startedAtMillis = 10_000L, nowMillis = 15_500L))
    }

    @Test
    fun calculateRemainingSeconds_neverReturnsNegative() {
        assertEquals(600, calculateRemainingSeconds(targetSeconds = 600, elapsedSeconds = 0))
        assertEquals(120, calculateRemainingSeconds(targetSeconds = 600, elapsedSeconds = 480))
        assertEquals(0, calculateRemainingSeconds(targetSeconds = 600, elapsedSeconds = 601))
    }

    @Test
    fun calculateProgress_isClampedBetweenZeroAndOne() {
        assertEquals(0f, calculateProgress(targetSeconds = 600, elapsedSeconds = 0), 0.0001f)
        assertEquals(0.5f, calculateProgress(targetSeconds = 600, elapsedSeconds = 300), 0.0001f)
        assertEquals(1f, calculateProgress(targetSeconds = 600, elapsedSeconds = 900), 0.0001f)
        assertEquals(0f, calculateProgress(targetSeconds = 0, elapsedSeconds = 10), 0.0001f)
    }

    @Test
    fun isOvertime_returnsTrueWhenElapsedReachesTarget() {
        assertFalse(isOvertime(targetSeconds = 600, elapsedSeconds = 599))
        assertTrue(isOvertime(targetSeconds = 600, elapsedSeconds = 600))
        assertTrue(isOvertime(targetSeconds = 600, elapsedSeconds = 601))
    }
}
