package eu.kanso.launcher

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

import eu.kanso.launcher.policy.Rule
import eu.kanso.launcher.ui.Title

// ==========================================================================
// COMPOSABLES
// ==========================================================================

@Composable
fun RulesScreen(rules: Map<String, Rule>?, modifier: Modifier = Modifier) {
    LazyColumn(modifier) {
        item {
            Title(stringResource(R.string.rules_title))
        }
        if (rules == null) {
            item {
                Text(stringResource(R.string.rules_unreadable))
            }
        } else if (rules.isEmpty()) {
            item {
                Text(stringResource(R.string.rules_empty))
            }
        } else {
            items(rules.entries.toList()) { (name, rule) ->
                RuleCard(name, rule)
            }
        }
    }
}

@Composable
fun RuleCard(name: String, rule: Rule) {
    val domain = stringResource(domainLabel(rule.reason.domain))

    Column {
        Text(stringResource(ruleLabel(name)))
        Text(stringResource(valueLabel(rule.value)))
        Text(stringResource(R.string.reason_level, rule.reason.value, domain))
        Text(stringResource(R.string.expires_on, frenchDate(rule.expiresAt)))
    }
}

// ==========================================================================
// STRING RESOURCES
// ==========================================================================

@StringRes
fun ruleLabel(name: String): Int = when (name) {
    "unknownOutgoingSms" -> R.string.rule_unknown_outgoing_sms
    else -> R.string.rule_unknown
}

@StringRes
fun valueLabel(value: String): Int = when (value) {
    "askCaregiver" -> R.string.value_ask_caregiver
    else -> R.string.value_unknown
}

@StringRes
fun domainLabel(domain: String): Int = when (domain) {
    "communication" -> R.string.domain_communication
    else -> R.string.domain_unknown
}

// ==========================================================================
// UTILITIES
// ==========================================================================

fun frenchDate(date: LocalDate): String {
    return DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.FRENCH).format(date)
}
