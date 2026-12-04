package eu.kanso.launcher

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

import eu.kanso.launcher.policy.activeRules
import eu.kanso.launcher.policy.parsePolicy
import eu.kanso.launcher.ui.theme.KansoLauncherTheme

enum class Screen { Home, Rules }

class MainActivity : ComponentActivity() {

    private var screen by mutableStateOf(Screen.Home)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val policy = try {
            parsePolicy(assets.open("policy.json").bufferedReader().readText())
        } catch (e: Exception) {
            Logger.error("Failed to load policy", e)
            null
        }

        setContent {
            KansoLauncherTheme {
                val now = rememberNow()
                BackHandler { screen = Screen.Home }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val padding = Modifier.padding(innerPadding)
                    when (screen) {
                        Screen.Home -> HomeScreen(now, onOpenRules = {
                            screen = Screen.Rules
                        }, modifier = padding)

                        Screen.Rules -> RulesScreen(
                            policy?.let {
                                activeRules(it, now)
                            },
                            now,
                            modifier = padding
                        )
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        screen = Screen.Home
    }
}
