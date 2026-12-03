package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EndingSoonTest {
    @Test
    fun warnsDuringTheLastWeek() {
        assertTrue(isEndingSoon(daysLeft = 0))
        assertTrue(isEndingSoon(daysLeft = 7))
    }

    @Test
    fun staysQuietBeforeTheLastWeek() {
        assertFalse(isEndingSoon(daysLeft = 8))
    }

    @Test
    fun lastDaySaysToday() {
        assertEquals(R.string.ends_today, endingSoonLabel(daysLeft = 0))
    }

    @Test
    fun dayBeforeSaysTomorrow() {
        assertEquals(R.string.ends_tomorrow, endingSoonLabel(daysLeft = 1))
    }

    @Test
    fun otherDaysGiveTheCount() {
        assertEquals(R.string.ends_in_days, endingSoonLabel(daysLeft = 3))
    }
}
