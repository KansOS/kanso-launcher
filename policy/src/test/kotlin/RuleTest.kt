package eu.kanso.launcher.policy

import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.OffsetDateTime
import java.time.format.DateTimeParseException

class RuleTest {
    @Test
    fun readsRuleFromJson() {
        val rule = Json.decodeFromString<Rule>(
            """
            { "id": "unknownOutgoingSms", "domain": "communication", "value": "askCaregiver",
              "reason": { "source": "caregiver" }, "expiresAt": "2027-01-11T23:59:59+01:00" }
            """
        )

        assertEquals("unknownOutgoingSms", rule.id)
        assertEquals("communication", rule.domain)
        assertEquals("askCaregiver", rule.textValue)
        assertNull(rule.listValue)
        assertEquals(Reason("caregiver"), rule.reason)
        assertEquals(OffsetDateTime.parse("2027-01-11T23:59:59+01:00"), rule.expiresAt)
    }

    @Test
    fun domainIsOptional() {
        val rule = Json.decodeFromString<Rule>(
            """
            { "id": "telemarketingCalls", "value": "reject",
              "reason": { "source": "agreement" }, "expiresAt": "2027-12-03T23:59:59+01:00" }
            """
        )

        assertNull(rule.domain)
    }

    @Test
    fun readsListValue() {
        val rule = Json.decodeFromString<Rule>(
            """
            { "id": "visibleApps", "value": ["com.whatsapp", "com.google.android.youtube"],
              "reason": { "source": "caregiver" }, "expiresAt": "2027-03-03T23:59:59+01:00" }
            """
        )

        assertEquals(listOf("com.whatsapp", "com.google.android.youtube"), rule.listValue)
        assertNull(rule.textValue)
    }

    @Test(expected = DateTimeParseException::class)
    fun rejectsInvalidDate() {
        Json.decodeFromString<Rule>(
            """
            { "id": "unknownOutgoingSms", "value": "askCaregiver",
              "reason": { "source": "caregiver" }, "expiresAt": "2027-13-45T23:59:59+01:00" }
            """
        )
    }
}
