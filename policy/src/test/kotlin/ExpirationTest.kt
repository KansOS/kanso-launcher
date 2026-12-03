package eu.kanso.launcher.policy

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ExpirationTest {
    private val expiresAt = LocalDate.of(2026, 12, 4)

    @Test
    fun ruleIsActiveTheDayBefore() {
        assertTrue(isActive(expiresAt, today = LocalDate.of(2026, 12, 3)))
    }

    @Test
    fun ruleIsActiveTheDayOf() {
        assertTrue(isActive(expiresAt, today = LocalDate.of(2026, 12, 4)))
    }

    @Test
    fun ruleHasExpiredTheDayAfter() {
        assertFalse(isActive(expiresAt, today = LocalDate.of(2026, 12, 5)))
    }
}
