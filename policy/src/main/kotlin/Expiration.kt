package eu.kanso.launcher.policy

import java.time.LocalDate

fun isActive(expiresAt: LocalDate, today: LocalDate): Boolean {
    return today <= expiresAt
}

fun activeRules(policy: Policy, today: LocalDate): Map<String, Rule> {
    if (!isActive(policy.expiresAt, today)) {
        return emptyMap()
    }
    return policy.communication.filterValues { rule ->
        isActive(rule.expiresAt, today)
    }
}
