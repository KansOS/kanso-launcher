package eu.kanso.launcher.policy

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.time.OffsetDateTime

// ==========================================================================
// DATA CLASSES
// ==========================================================================

@Serializable
data class Contact(
    val id: String,
    val name: String,
    val phone: String,
    val trust: String,
    val reason: Reason
)

@Serializable
data class GuidanceFlow(
    val flow: String,
    val reason: Reason,
    @Serializable(with = OffsetDateTimeSerializer::class)
    val expiresAt: OffsetDateTime
)

@Serializable
data class Policy(
    val version: Int,
    val publishedAt: String,
    val region: String,
    val rules: List<Rule> = emptyList(),
    val contacts: List<Contact> = emptyList(),
    val guidance: List<GuidanceFlow> = emptyList()
)

// ==========================================================================
// FUNCTIONS
// ==========================================================================

private val json = Json {
    ignoreUnknownKeys = true
}

fun parsePolicy(text: String): Policy {
    return json.decodeFromString<Policy>(text)
}
