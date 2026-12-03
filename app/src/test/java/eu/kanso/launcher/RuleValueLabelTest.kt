package eu.kanso.launcher

import org.junit.Assert.assertEquals
import org.junit.Test

import eu.kanso.launcher.policy.parsePolicy

class RuleValueLabelTest {
    private val rules = parsePolicy(
        """
        { "version": 1, "publishedAt": "2026-12-04T10:00:00+01:00", "region": "FR", "rules": [
          { "id": "unknownOutgoingSms", "value": "askCaregiver",
            "reason": { "source": "caregiver" }, "expiresAt": "2027-01-11T23:59:59+01:00" },
          { "id": "visibleApps", "value": ["com.whatsapp"],
            "reason": { "source": "caregiver" }, "expiresAt": "2027-03-03T23:59:59+01:00" },
          { "id": "someFutureRule", "value": { "unexpected": true },
            "reason": { "source": "caregiver" }, "expiresAt": "2027-03-03T23:59:59+01:00" }
        ] }
        """
    ).rules

    @Test
    fun textValueUsesItsOwnLabel() {
        assertEquals(R.string.value_ask_caregiver, ruleValueLabel(rules[0]))
    }

    @Test
    fun listOfAppsSaysOnlyChosenAppsAreShown() {
        assertEquals(R.string.value_visible_apps, ruleValueLabel(rules[1]))
    }

    @Test
    fun valueOfAnUnexpectedShapeIsStillExplained() {
        assertEquals(R.string.value_unknown, ruleValueLabel(rules[2]))
    }
}
