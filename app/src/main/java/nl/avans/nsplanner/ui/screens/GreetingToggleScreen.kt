package nl.avans.nsplanner.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nl.avans.nsplanner.ui.components.Greeting
import nl.avans.nsplanner.ui.theme.Week3aTheme

@Composable
fun GreetingToggleScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(12.dp)
    ) {
        var isVisible by remember { mutableStateOf(false) }

        if (isVisible) {
            Greeting("Android")
        }
        Button(
            onClick = { isVisible = !isVisible },
            modifier = Modifier.semantics { contentDescription = "Toggle" }
        ) {
            Text(if (isVisible) "Hide" else "Show")
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 600)
@Composable
fun GreetingToggleScreenPreview() {
    Week3aTheme {
        GreetingToggleScreen()
    }
}