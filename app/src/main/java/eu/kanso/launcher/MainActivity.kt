package eu.kanso.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import java.time.Instant

import eu.kanso.launcher.policy.activeRules
import eu.kanso.launcher.policy.parsePolicy
import eu.kanso.launcher.ui.theme.KansoLauncherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val now = Instant.now()
        val rules = try {
            val policy = parsePolicy(assets.open("policy.json").bufferedReader().readText())
            activeRules(policy, now)
        } catch (e: Exception) {
            Logger.error("Failed to load policy", e)
            null
        }

        setContent {
            KansoLauncherTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RulesScreen(rules, now, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
