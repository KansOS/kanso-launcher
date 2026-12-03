package eu.kanso.launcher.policy

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive
import java.time.OffsetDateTime

// ==========================================================================
// DATA CLASSES
// ==========================================================================

@Serializable
data class Reason(val source: String)

@Serializable
data class Rule(
    val id: String,
    val domain: String? = null,
    val value: JsonElement,
    val reason: Reason,
    @Serializable(with = OffsetDateTimeSerializer::class)
    val expiresAt: OffsetDateTime
)

// ==========================================================================
// VALUES
// ==========================================================================

// Text value ("askCaregiver", "allow"…), or null if the value is not a text
val Rule.textValue: String?
    get() = (value as? JsonPrimitive)?.takeIf { it.isString }?.content

// List value (visibleApps: package names), or null if the value is not a list
val Rule.listValue: List<String>?
    get() = (value as? JsonArray)?.mapNotNull { (it as? JsonPrimitive)?.content }
