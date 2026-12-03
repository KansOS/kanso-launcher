package eu.kanso.launcher.policy

import java.time.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class Guidance(
    val enabled: Boolean,
    val flows: List<String>,
    val mode: String
)

@Serializable
data class Policy(
    val version: Int,
    val publishedAt: String,
    @Serializable(with = LocalDateSerializer::class)
    val expiresAt: LocalDate,
    val communication: Map<String, Rule>,
    val guidance: Guidance
)