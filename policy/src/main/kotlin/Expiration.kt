package eu.kanso.launcher.policy

import java.time.Instant
import java.time.OffsetDateTime
import java.time.temporal.ChronoUnit

fun isActive(
    expiresAt: OffsetDateTime,
    now: Instant
): Boolean {
    return now <= expiresAt.toInstant()
}

fun activeRules(
    policy: Policy,
    now: Instant
): List<Rule> {
    return policy.rules.filter {
        isActive(it.expiresAt, now)
    }
}

fun daysLeft(
    expiresAt: OffsetDateTime,
    now: Instant
): Int {
    val today = now.atOffset(expiresAt.offset).toLocalDate()
    return ChronoUnit.DAYS.between(today, expiresAt.toLocalDate()).toInt()
}
