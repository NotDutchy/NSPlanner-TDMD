package nl.avans.nsplanner.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nl.avans.nsplanner.ui.components.Greeting
import nl.avans.nsplanner.ui.theme.Week3aTheme

@Composable
fun GreetingListScreen(
    greetings: List<String> = List(500) { "List $it" },
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp),
    ) {
        items(greetings) { name ->
            Greeting(name)
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 600)
@Composable
fun GreetingListScreenPreview() {
    Week3aTheme {
        GreetingListScreen(
            listOf(
                "Android",
                "World",
                "Compose",
            )
        )
    }
}