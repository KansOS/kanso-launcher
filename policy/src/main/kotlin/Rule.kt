package eu.kanso.launcher.policy

import kotlinx.serialization.Serializable
import java.time.LocalDate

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
