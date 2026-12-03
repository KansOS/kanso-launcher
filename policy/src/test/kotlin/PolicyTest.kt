package eu.kanso.launcher.policy

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.OffsetDateTime

class PolicyTest {
    private val policy = parsePolicy(javaClass.getResource("/policy.json")!!.readText())

    @Test
    fun readsPolicyHeader() {
        assertEquals(3, policy.version)
        assertEquals("2026-12-03T20:00:00+01:00", policy.publishedAt)
        assertEquals("FR", policy.region)
    }

    @Test
    fun readsEveryRule() {
        val ids = policy.rules.map { it.id }
        val expected = listOf(
            "unknownIncomingCall",
            "unknownIncomingSms",
            "unknownOutgoingCall",
            "unknownOutgoingSms",
            "telemarketingCalls",
            "visibleApps"
        )
        assertEquals(expected, ids)
    }

    @Test
    fun readsContactsWithoutEndDate() {
        val lea = Contact(
            id = "c1",
            name = "Léa",
            phone = "+33612345678",
            trust = "close",
            reason = Reason("request")
        )
        assertEquals(lea, policy.contacts.first())
        assertEquals(2, policy.contacts.size)
    }

    @Test
    fun readsGuidanceFlows() {
        val caf = GuidanceFlow(
            flow = "caf.declareResources",
            reason = Reason("request"),
            expiresAt = OffsetDateTime.parse("2027-05-31T23:59:59+02:00")
        )
        assertEquals(caf, policy.guidance[1])
    }

    @Test
    fun readsVisibleApps() {
        val packages = policy.rules.first { it.id == "visibleApps" }.listValue
        assertEquals(listOf("com.whatsapp", "com.google.android.youtube"), packages)
    }

    @Test
    fun ignoresFieldsItDoesNotKnow() {
        val json = """
            { "version": 4, "publishedAt": "2026-12-04T10:00:00+01:00", "region": "FR",
              "rules": [], "contacts": [], "guidance": [],
              "fieldAddedLaterByTheServer": true }
        """
        assertEquals(4, parsePolicy(json).version)
    }

    @Test
    fun missingListsCountAsEmpty() {
        val policy = parsePolicy(
            """{ "version": 5, "publishedAt": "2026-12-04T10:00:00+01:00", "region": "FR" }"""
        )
        assertEquals(emptyList<Rule>(), policy.rules)
        assertEquals(emptyList<Contact>(), policy.contacts)
        assertEquals(emptyList<GuidanceFlow>(), policy.guidance)
    }
}
