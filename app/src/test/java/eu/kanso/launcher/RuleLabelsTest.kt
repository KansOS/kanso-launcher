package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Test

class RuleLabelsTest {
    @Test
    fun everyRuleOfTheCatalogHasItsOwnLabel() {
        val expected = mapOf(
            "unknownIncomingCall" to R.string.rule_unknown_incoming_call,
            "unknownIncomingSms" to R.string.rule_unknown_incoming_sms,
            "unknownOutgoingCall" to R.string.rule_unknown_outgoing_call,
            "unknownOutgoingSms" to R.string.rule_unknown_outgoing_sms,
            "telemarketingCalls" to R.string.rule_telemarketing_calls,
            "visibleApps" to R.string.rule_visible_apps
        )
        assertEquals(expected, expected.mapValues { (id, _) -> ruleLabel(id) })
    }

    @Test
    fun unknownRuleIsStillExplained() {
        assertEquals(R.string.rule_unknown, ruleLabel("someFutureRule"))
    }

    @Test
    fun everyValueOfTheCatalogHasItsOwnLabel() {
        val expected = mapOf(
            "allow" to R.string.value_allow,
            "warn" to R.string.value_warn,
            "notifyCaregiver" to R.string.value_notify_caregiver,
            "askCaregiver" to R.string.value_ask_caregiver,
            "silence" to R.string.value_silence,
            "reject" to R.string.value_reject
        )
        assertEquals(expected, expected.mapValues { (value, _) -> valueLabel(value) })
    }

    @Test
    fun unknownValueIsStillExplained() {
        assertEquals(R.string.value_unknown, valueLabel("someFutureValue"))
    }
}
