package eu.kanso.launcher.policy

import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Test

class ActiveRulesTest {
    private fun rule(expiresAt: LocalDate) = Rule(
        value = "askCaregiver",
        reason = Reason("level", "communication", 2),
        expiresAt = expiresAt
    )

    private val shortRule = rule(LocalDate.of(2026, 12, 15))
    private val longRule = rule(LocalDate.of(2027, 3, 1))

    private val policy = Policy(
        version = 1,
        publishedAt = "2026-12-01T09:00:00Z",
        expiresAt = LocalDate.of(2027, 1, 11),
        communication = mapOf("unknownOutgoingSms" to shortRule, "unknownIncomingCall" to longRule),
        guidance = Guidance(enabled = false, flows = emptyList(), mode = "showWithoutActing")
    )

    @Test
    fun keepsEveryRuleWhileAllAreActive() {
        val rules = activeRules(policy, today = LocalDate.of(2026, 12, 10))
        assertEquals(setOf("unknownOutgoingSms", "unknownIncomingCall"), rules.keys)
    }

    @Test
    fun dropsExpiredRuleAndKeepsTheOthers() {
        val rules = activeRules(policy, today = LocalDate.of(2026, 12, 16))
        assertEquals(setOf("unknownIncomingCall"), rules.keys)
    }

    @Test
    fun keepsRulesOnThePolicyLastDay() {
        val rules = activeRules(policy, today = LocalDate.of(2027, 1, 11))
        assertEquals(setOf("unknownIncomingCall"), rules.keys)
    }

    @Test
    fun dropsEveryRuleOnceThePolicyHasExpired() {
        val rules = activeRules(policy, today = LocalDate.of(2027, 1, 12))
        assertEquals(emptyMap<String, Rule>(), rules)
    }
}
