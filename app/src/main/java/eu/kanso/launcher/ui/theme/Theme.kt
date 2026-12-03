package eu.kanso.launcher.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    background = Paper,
    onBackground = Ink,
    surface = Paper,
    onSurface = Ink,
    primary = Ink,
    onPrimary = Light,
    onSurfaceVariant = SecondaryText,
    outline = Hairline
)

@Composable
fun KansoLauncherTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
