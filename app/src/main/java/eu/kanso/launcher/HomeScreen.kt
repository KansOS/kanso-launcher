package eu.kanso.launcher

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.delay
import java.util.Locale

// ==========================================================================
// COMPOSABLES
// ==========================================================================

@Composable
fun HomeScreen(now: Instant, modifier: Modifier = Modifier) {
    val local = now.atZone(ZoneId.systemDefault())

    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text(clockTime(local.toLocalTime()), style = MaterialTheme.typography.displayLarge)
        Text(clockDate(local.toLocalDate()))
    }
}

@Composable
fun rememberNow(): Instant {
    val now = remember { mutableStateOf(Instant.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000 - now.value.toEpochMilli() % 60_000)
            now.value = Instant.now()
        }
    }
    return now.value
}

// ==========================================================================
// UTILITIES
// ==========================================================================

fun clockTime(time: LocalTime): String {
    val formatter = DateTimeFormatter.ofPattern("HH:mm")
    return time.format(formatter)
}

fun clockDate(date: LocalDate): String {
    return DateTimeFormatter.ofPattern("EEEE d MMMM", Locale.FRENCH)
        .format(date)
        .replaceFirstChar { it.uppercase() }
}
