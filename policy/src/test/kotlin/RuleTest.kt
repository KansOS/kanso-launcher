package eu.kanso.launcher.policy

import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.format.DateTimeParseException

class RuleTest {
    @Test
    fun readsRuleFromJson() {
        val json = """
            { "value": "askCaregiver", "reason": { "source": "level", "domain": "communication", "value": 2 }, "expiresAt": "2027-01-11" }
        """
        val rule = Json.decodeFromString<Rule>(json)

        assertEquals("askCaregiver", rule.value)
        assertEquals("level", rule.reason.source)
        assertEquals("communication", rule.reason.domain)
        assertEquals(2, rule.reason.value)

        val expectedDate = LocalDate.of(2027, 1, 11)
        assertEquals(expectedDate, rule.expiresAt)
    }

    @Test(expected = DateTimeParseException::class)
    fun rejectsInvalidDate() {
        Json.decodeFromString<Rule>(
            """{ "value": "askCaregiver", "reason": { "source": "level", "domain": "communication", "value": 2 }, "expiresAt": "2027-13-45" }"""
        )
    }
}
