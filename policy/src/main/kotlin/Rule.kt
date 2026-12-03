package eu.kanso.launcher.policy

import kotlinx.serialization.Serializable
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
    val value: String,
    val reason: Reason,
    @Serializable(with = OffsetDateTimeSerializer::class)
    val expiresAt: OffsetDateTime
)
