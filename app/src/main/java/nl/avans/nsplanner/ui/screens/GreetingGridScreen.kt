package nl.avans.nsplanner.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nl.avans.nsplanner.ui.components.Greeting
import nl.avans.nsplanner.ui.theme.Week3aTheme

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun GreetingGridScreen(
    greetings: List<String> = List(500) { "List $it" },
    modifier: Modifier = Modifier,
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 128.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp),
    ) {
        items(greetings) { name ->
            Greeting(name, modifier = Modifier.background(Color.Green).padding(8.dp))
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 600)
@Composable
fun GreetingGridScreenPreview() {
    Week3aTheme {
        GreetingGridScreen(
            listOf(
                "Android",
                "World",
                "Compose",
            )
        )
    }
}