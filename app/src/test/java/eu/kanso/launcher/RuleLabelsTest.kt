package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Test

class RuleLabelsTest {
    @Test
    fun knownRuleHasItsOwnLabel() {
        assertEquals(R.string.rule_unknown_outgoing_sms, ruleLabel("unknownOutgoingSms"))
    }

    @Test
    fun unknownRuleIsStillExplained() {
        assertEquals(R.string.rule_unknown, ruleLabel("someFutureRule"))
    }

    @Test
    fun knownValueHasItsOwnLabel() {
        assertEquals(R.string.value_ask_caregiver, valueLabel("askCaregiver"))
    }
}
