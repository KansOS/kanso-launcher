package eu.kanso.launcher.policy

import java.time.Instant
import java.time.OffsetDateTime

fun isActive(expiresAt: OffsetDateTime, now: Instant): Boolean {
    return now <= expiresAt.toInstant()
}

fun activeRules(policy: Policy, now: Instant): List<Rule> {
    return policy.rules.filter {
        isActive(it.expiresAt, now)
    }
}
