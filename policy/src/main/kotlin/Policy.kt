package eu.kanso.launcher.policy

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.time.LocalDate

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

fun parsePolicy(json: String): Policy {
    return Json.decodeFromString<Policy>(json)
}
