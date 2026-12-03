package eu.kanso.launcher.policy

import java.time.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class Reason(
    val source: String,
    val domain: String,
    val value: Int
)

@Serializable
data class Rule(
    val value: String,
    val reason: Reason,
    @Serializable(with = LocalDateSerializer::class)
    val expiresAt: LocalDate
)
