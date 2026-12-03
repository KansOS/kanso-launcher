package eu.kanso.launcher

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import eu.kanso.launcher.policy.Rule

@Composable
fun RulesScreen(rules: Map<String, Rule>, modifier: Modifier = Modifier) {
    LazyColumn(modifier) {
        items(rules.entries.toList()) { (name, rule) ->
            Text(text = "$name: ${rule.value} (expires at ${rule.expiresAt})")
        }
    }
}
