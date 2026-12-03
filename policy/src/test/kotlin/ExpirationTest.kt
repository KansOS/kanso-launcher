package eu.kanso.launcher.policy

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.OffsetDateTime

class ExpirationTest {
    // 4 December, 23:59:59 in Paris (winter, UTC+1) = 22:59:59 UTC
    private val expiresAt = OffsetDateTime.parse("2026-12-04T23:59:59+01:00")

    @Test
    fun ruleIsActiveTheSecondBefore() {
        assertTrue(isActive(expiresAt, now = Instant.parse("2026-12-04T22:59:58Z")))
    }

    @Test
    fun ruleIsActiveAtTheExactEnd() {
        assertTrue(isActive(expiresAt, now = Instant.parse("2026-12-04T22:59:59Z")))
    }

    @Test
    fun ruleHasExpiredTheSecondAfter() {
        assertFalse(isActive(expiresAt, now = Instant.parse("2026-12-04T23:00:00Z")))
    }

    @Test
    fun offsetIsTakenIntoAccount() {
        // 23:30 UTC on the 4th is already 00:30 on the 5th in Paris
        assertFalse(isActive(expiresAt, now = Instant.parse("2026-12-04T23:30:00Z")))
    }
}
