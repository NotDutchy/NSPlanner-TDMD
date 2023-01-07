package nl.avans.nsplanner.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nl.avans.nsplanner.ui.components.Greeting
import nl.avans.nsplanner.ui.theme.Week3aTheme

@Composable
fun GreetingScreen(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Greeting("Android")
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 600)
@Composable
fun GreetingScreenPreview() {
    Week3aTheme {
        GreetingScreen()
    }
}