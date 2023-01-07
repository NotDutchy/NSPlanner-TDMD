package nl.avans.nsplanner.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import nl.avans.nsplanner.ui.theme.Week3aTheme
import nl.avans.week3a.R

/**
 * enum values that represent the screens in the app
 */
enum class DemoAppScreen(@StringRes val title: Int) {
    Start(title = R.string.app_name),
    Greeting(title = R.string.greeting),
    GreetingToggle(title = R.string.greeting_toggle),
    GreetingList(title = R.string.greeting_list),
    GreetingGrid(title = R.string.greeting_grid),
    Weather(title = R.string.weather),
    Map(title = R.string.map),
}

@Composable
fun DemoAppBar(
    currentScreen: DemoAppScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(stringResource(currentScreen.title)) },
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        }
    )
}

@Composable
fun DemoApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    // Get current back stack entry
    val backStackEntry by navController.currentBackStackEntryAsState()

    // Get the name of the current screen
    val currentScreen = DemoAppScreen.valueOf(
        backStackEntry?.destination?.route ?: DemoAppScreen.Start.name
    )

    println(stringResource(currentScreen.title))

    Scaffold(
        topBar = {
            DemoAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = DemoAppScreen.Start.name,
            modifier = modifier.padding(innerPadding),
        ) {
            composable(route = DemoAppScreen.Start.name) {
                StartScreen(
                    onGreetingButtonClicked = {
                        navController.navigate(DemoAppScreen.Greeting.name)
                    },
                    onGreetingToggleButtonClicked = {
                        navController.navigate(DemoAppScreen.GreetingToggle.name)
                    },
                    onGreetingListButtonClicked = {
                        navController.navigate(DemoAppScreen.GreetingList.name)
                    },
                    onGreetingGridButtonClicked = {
                        navController.navigate(DemoAppScreen.GreetingGrid.name)
                    },
                    onWeatherButtonClicked = {
                        navController.navigate(DemoAppScreen.Weather.name)
                    },
                    onMapButtonClicked = {
                        navController.navigate(DemoAppScreen.Map.name)
                    },
                )
            }
            composable(route = DemoAppScreen.Greeting.name) {
                GreetingScreen()
            }
            composable(route = DemoAppScreen.GreetingToggle.name) {
                GreetingToggleScreen()
            }
            composable(route = DemoAppScreen.GreetingList.name) {
                GreetingListScreen()
            }
            composable(route = DemoAppScreen.GreetingGrid.name) {
                GreetingGridScreen()
            }
            composable(route = DemoAppScreen.Weather.name) {
                WeatherScreen()
            }
            composable(route = DemoAppScreen.Map.name) {
                OSMMapScreen()
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 600)
@Composable
fun DemoAppPreview() {
    Week3aTheme {
        DemoApp()
    }
}