package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RuleIconsTest {
    @Test
    fun everyRuleOfTheCatalogHasItsIcon() {
        val expected = mapOf(
            "unknownIncomingCall" to R.drawable.ic_phone_incoming,
            "unknownIncomingSms" to R.drawable.ic_message_square,
            "unknownOutgoingCall" to R.drawable.ic_phone_outgoing,
            "unknownOutgoingSms" to R.drawable.ic_send,
            "telemarketingCalls" to R.drawable.ic_phone_off,
            "visibleApps" to R.drawable.ic_layout_grid
        )
        assertEquals(expected, expected.mapValues { (id, _) -> ruleIcon(id) })
    }

    @Test
    fun unknownRuleHasNoIcon() {
        assertNull(ruleIcon("someFutureRule"))
    }

    @Test
    fun everyReasonSourceHasItsIcon() {
        val expected = mapOf(
            "caregiver" to R.drawable.ic_user_round,
            "agreement" to R.drawable.ic_handshake,
            "request" to R.drawable.ic_hand
        )
        assertEquals(expected, expected.mapValues { (source, _) -> reasonIcon(source) })
    }

    @Test
    fun unknownReasonHasNoIcon() {
        assertNull(reasonIcon("someFutureSource"))
    }
}
