package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.OffsetDateTime

class FrenchTextTest {
    @Test
    fun dateIsWrittenInFullFrench() {
        // 23:59:59 in Paris is already 22:59:59 UTC, but the person must read the 11th
        val endOfDayInParis = OffsetDateTime.parse("2027-01-11T23:59:59+01:00")
        assertEquals("11 janvier 2027", frenchDate(endOfDayInParis))
    }

    @Test
    fun everyReasonSourceHasItsOwnLabel() {
        val expected = mapOf(
            "caregiver" to R.string.reason_caregiver,
            "agreement" to R.string.reason_agreement,
            "request" to R.string.reason_request
        )
        assertEquals(expected, expected.mapValues { (source, _) -> reasonLabel(source) })
    }

    @Test
    fun unknownReasonIsStillExplained() {
        assertEquals(R.string.reason_unknown, reasonLabel("someFutureSource"))
    }
}
