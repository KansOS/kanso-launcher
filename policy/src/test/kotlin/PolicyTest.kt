package eu.kanso.launcher.policy

import java.time.LocalDate
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

class PolicyTest {
    private val policy = Json.decodeFromString<Policy>(
        javaClass.getResource("/policy.json")!!.readText()
    )

    @Test
    fun readsPolicyHeader() {
        assertEquals(7, policy.version)
        assertEquals("2026-10-11T14:32:00Z", policy.publishedAt)
        assertEquals(LocalDate.of(2027, 1, 11), policy.expiresAt)
    }

    @Test
    fun readsCommunicationRules() {
        val rule = policy.communication["unknownOutgoingSms"]!!
        assertEquals("askCaregiver", rule.value)
        assertEquals(Reason("level", "communication", 2), rule.reason)
        assertEquals(LocalDate.of(2027, 1, 11), rule.expiresAt)
    }

    @Test
    fun readsGuidance() {
        val expected = Guidance(
            enabled = true,
            flows = listOf("ameli.bookAppointment"),
            mode = "showWithoutActing"
        )
        assertEquals(expected, policy.guidance)
    }
}
