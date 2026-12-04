package eu.kanso.launcher

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

import eu.kanso.launcher.ui.Tile

// ==========================================================================
// COMPOSABLES
// ==========================================================================

@Composable
fun HomeScreen(
    now: Instant,
    onOpenRules: () -> Unit,
    modifier: Modifier = Modifier
) {
    val local = now.atZone(ZoneId.systemDefault())
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text(clockTime(local.toLocalTime()), style = MaterialTheme.typography.displayLarge)
        Text(clockDate(local.toLocalDate()))
        Spacer(Modifier.height(32.dp))
        Tile(
            R.drawable.ic_eye,
            stringResource(R.string.tile_rules),
            onOpenRules,
            Modifier.fillMaxWidth()
        )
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
