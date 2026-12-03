package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.LocalTime

class ClockTextTest {
    @Test
    fun timeUsesTwentyFourHours() {
        assertEquals("14:05", clockTime(LocalTime.of(14, 5)))
    }

    @Test
    fun morningTimeKeepsTheLeadingZero() {
        assertEquals("09:05", clockTime(LocalTime.of(9, 5)))
    }

    @Test
    fun dateGivesTheDayAndTheMonthInFrench() {
        assertEquals("Vendredi 4 décembre", clockDate(LocalDate.of(2026, 12, 4)))
    }
}
