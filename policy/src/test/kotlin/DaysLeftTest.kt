package eu.kanso.launcher.policy

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant
import java.time.OffsetDateTime

class DaysLeftTest {
    // Ends on 4 December at 23:59:59 in Paris (UTC+1)
    private val expiresAt = OffsetDateTime.parse("2026-12-04T23:59:59+01:00")

    private fun daysLeftAt(now: String) = daysLeft(expiresAt, Instant.parse(now))

    @Test
    fun lastDayCountsAsZero() {
        assertEquals(0, daysLeftAt("2026-12-04T10:00:00Z"))
    }

    @Test
    fun dayBeforeCountsAsOne() {
        assertEquals(1, daysLeftAt("2026-12-03T10:00:00Z"))
    }

    @Test
    fun countsWholeDaysNotHours() {
        assertEquals(7, daysLeftAt("2026-11-27T08:00:00Z"))
    }

    @Test
    fun daysAreCountedInThePolicyTimeZone() {
        // 23:30 UTC on the 3rd is already 00:30 on the 4th in Paris: last day
        assertEquals(0, daysLeftAt("2026-12-03T23:30:00Z"))
    }
}
