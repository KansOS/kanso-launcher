package eu.kanso.launcher.policy

import java.time.LocalDate

fun isActive(expiresAt: LocalDate, today: LocalDate): Boolean {
    return today <= expiresAt
}
