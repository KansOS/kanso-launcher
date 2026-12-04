package eu.kanso.launcher.policy

import kotlinx.serialization.json.JsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant
import java.time.OffsetDateTime

class ActiveRulesTest {
    private fun rule(
        id: String,
        expiresAt: String
    ) = Rule(
        id = id,
        domain = "communication",
        value = JsonPrimitive("askCaregiver"),
        reason = Reason("caregiver"),
        expiresAt = OffsetDateTime.parse(expiresAt)
    )

    private val policy = Policy(
        version = 1,
        publishedAt = "2026-12-01T09:00:00+01:00",
        region = "FR",
        rules = listOf(
            rule("unknownOutgoingSms", "2026-12-15T23:59:59+01:00"),
            rule("unknownIncomingCall", "2027-03-01T23:59:59+01:00")
        ),
        contacts = emptyList(),
        guidance = emptyList()
    )

    private fun activeIds(now: String) = activeRules(policy, Instant.parse(now)).map { it.id }

    private val both = listOf("unknownOutgoingSms", "unknownIncomingCall")

    @Test
    fun keepsEveryRuleWhileAllAreActive() {
        assertEquals(both, activeIds("2026-12-10T12:00:00Z"))
    }

    @Test
    fun keepsRuleUntilTheEndOfItsLastDay() {
        assertEquals(both, activeIds("2026-12-15T22:59:59Z"))
    }

    @Test
    fun dropsExpiredRuleAndKeepsTheOthers() {
        assertEquals(listOf("unknownIncomingCall"), activeIds("2026-12-15T23:00:00Z"))
    }

    @Test
    fun dropsEveryRuleOnceAllHaveExpired() {
        assertEquals(emptyList<String>(), activeIds("2027-03-02T00:00:00Z"))
    }
}
