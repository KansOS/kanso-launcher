package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class FrenchTextTest {
    @Test
    fun dateIsWrittenInFullFrench() {
        assertEquals("11 janvier 2027", frenchDate(LocalDate.of(2027, 1, 11)))
    }

    @Test
    fun communicationDomainHasItsLabel() {
        assertEquals(R.string.domain_communication, domainLabel("communication"))
    }
}
