package eu.kanso.launcher

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.Instant
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

import eu.kanso.launcher.policy.Rule
import eu.kanso.launcher.policy.daysLeft
import eu.kanso.launcher.policy.listValue
import eu.kanso.launcher.policy.textValue
import eu.kanso.launcher.ui.IconLabel
import eu.kanso.launcher.ui.StatusPill
import eu.kanso.launcher.ui.Title
import eu.kanso.launcher.ui.theme.PlumBackground
import eu.kanso.launcher.ui.theme.PlumText

const val ENDING_SOON_DAYS = 7

// ==========================================================================
// COMPOSABLES
// ==========================================================================

@Composable
fun RulesScreen(
    rules: List<Rule>?,
    now: Instant,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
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
            items(rules) { rule ->
                RuleCard(rule, now)
            }
        }
    }
}

@Composable
fun RuleCard(
    rule: Rule,
    now: Instant
) {
    val secondary = MaterialTheme.colorScheme.onSurfaceVariant
    val endDate = stringResource(R.string.expires_on, frenchDate(rule.expiresAt))
    val days = daysLeft(rule.expiresAt, now)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        IconLabel(
            ruleIcon(rule.id),
            stringResource(ruleLabel(rule.id)),
            fontWeight = FontWeight.Medium
        )
        Text(stringResource(ruleValueLabel(rule)))
        IconLabel(
            reasonIcon(rule.reason.source),
            stringResource(reasonLabel(rule.reason.source)),
            color = secondary
        )
        if (isEndingSoon(days)) {
            StatusPill(
                R.drawable.ic_clock,
                stringResource(endingSoonLabel(days), days),
                background = PlumBackground,
                content = PlumText
            )
        } else {
            IconLabel(R.drawable.ic_calendar, endDate, color = secondary)
        }
    }
}

// ==========================================================================
// STRING RESOURCES
// ==========================================================================

@StringRes
fun ruleLabel(id: String): Int = when (id) {
    "unknownIncomingCall" -> R.string.rule_unknown_incoming_call
    "unknownIncomingSms" -> R.string.rule_unknown_incoming_sms
    "unknownOutgoingCall" -> R.string.rule_unknown_outgoing_call
    "unknownOutgoingSms" -> R.string.rule_unknown_outgoing_sms
    "telemarketingCalls" -> R.string.rule_telemarketing_calls
    "visibleApps" -> R.string.rule_visible_apps
    else -> R.string.rule_unknown
}

@StringRes
fun valueLabel(value: String): Int = when (value) {
    "allow" -> R.string.value_allow
    "warn" -> R.string.value_warn
    "notifyCaregiver" -> R.string.value_notify_caregiver
    "askCaregiver" -> R.string.value_ask_caregiver
    "silence" -> R.string.value_silence
    "reject" -> R.string.value_reject
    else -> R.string.value_unknown
}

@StringRes
fun ruleValueLabel(rule: Rule): Int {
    val text = rule.textValue
    return when {
        text != null -> valueLabel(text)
        rule.listValue != null -> R.string.value_visible_apps
        else -> R.string.value_unknown
    }
}

@StringRes
fun reasonLabel(source: String): Int = when (source) {
    "caregiver" -> R.string.reason_caregiver
    "agreement" -> R.string.reason_agreement
    "request" -> R.string.reason_request
    else -> R.string.reason_unknown
}

@StringRes
fun endingSoonLabel(daysLeft: Int): Int = when (daysLeft) {
    0 -> R.string.ends_today
    1 -> R.string.ends_tomorrow
    else -> R.string.ends_in_days
}

// ==========================================================================
// ICONS
// ==========================================================================

@DrawableRes
fun ruleIcon(id: String): Int? = when (id) {
    "unknownIncomingCall" -> R.drawable.ic_phone_incoming
    "unknownIncomingSms" -> R.drawable.ic_message_square
    "unknownOutgoingCall" -> R.drawable.ic_phone_outgoing
    "unknownOutgoingSms" -> R.drawable.ic_send
    "telemarketingCalls" -> R.drawable.ic_phone_off
    "visibleApps" -> R.drawable.ic_layout_grid
    else -> null
}

@DrawableRes
fun reasonIcon(source: String): Int? = when (source) {
    "caregiver" -> R.drawable.ic_user_round
    "agreement" -> R.drawable.ic_handshake
    "request" -> R.drawable.ic_hand
    else -> null
}

// ==========================================================================
// UTILITIES
// ==========================================================================

fun frenchDate(date: OffsetDateTime): String {
    return DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.FRENCH).format(date)
}

fun isEndingSoon(daysLeft: Int): Boolean {
    return daysLeft <= ENDING_SOON_DAYS
}
