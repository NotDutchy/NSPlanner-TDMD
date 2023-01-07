package nl.avans.nsplanner.ui.components

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import nl.avans.nsplanner.ui.theme.Week3aTheme

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
            .semantics {
                contentDescription = "Greeting"
            },
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Week3aTheme {
        Greeting("Android")
    }
}
