package eu.kanso.launcher.policy

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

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
data class App(
    @SerialName("package")
    val packageName: String,
    val reason: Reason,
    @Serializable(with = OffsetDateTimeSerializer::class)
    val expiresAt: OffsetDateTime
)

@Serializable
data class Policy(
    val version: Int,
    val publishedAt: String,
    val region: String,
    val rules: List<Rule>,
    val contacts: List<Contact>,
    val guidance: List<GuidanceFlow>,
    val apps: List<App>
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
