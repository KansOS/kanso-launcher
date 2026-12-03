package eu.kanso.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier

import eu.kanso.launcher.policy.activeRules
import eu.kanso.launcher.policy.parsePolicy
import eu.kanso.launcher.ui.theme.KansoLauncherTheme

class MainActivity : ComponentActivity() {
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
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(now, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
