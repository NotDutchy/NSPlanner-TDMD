package nl.avans.nsplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel;
import nl.avans.nsplanner.ui.viewmodels.WeatherViewModel
import nl.avans.nsplanner.di.WeatherViewModelFactory
import nl.avans.nsplanner.data.datasources.entities.Location
import nl.avans.nsplanner.data.datasources.entities.WeatherInfo
import nl.avans.nsplanner.ui.theme.Week3aTheme

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel(
        factory = WeatherViewModelFactory(LocalContext.current)
    ),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsState()
    val isTracking by viewModel.isTracking.collectAsState()

    Surface(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        WeatherContent(
            state = uiState,
            isTracking = isTracking,
            onRefreshClicked = { viewModel.refresh() },
            onStartTrackingClicked = { viewModel.startTracking() },
            onStopTrackingClicked = { viewModel.stopTracking() },
        )
    }
}

@Composable
fun WeatherContent(
    state: WeatherViewModel.UIState,
    isTracking: Boolean,
    onRefreshClicked: () -> Unit,
    onStartTrackingClicked: () -> Unit,
    onStopTrackingClicked: () -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when (state) {
            is WeatherViewModel.UIState.Loading -> {
                Text(
                    text = stringResource(R.string.loading),
                    fontSize = 24.sp
                )
            }
            is WeatherViewModel.UIState.Success -> {
                Text(
                    text = stringResource(R.string.latitude, state.weatherInfo.location.latitude),
                    fontSize = 24.sp,
                )
                Text(
                    text = stringResource(R.string.longitude, state.weatherInfo.location.longitude),
                    fontSize = 24.sp,
                )
                Text(
                    text = stringResource(R.string.temperature, state.weatherInfo.temperature),
                    fontSize = 24.sp,
                )
            }
            is WeatherViewModel.UIState.Failure -> {
                Text(
                    text = state.exception.message ?: stringResource(R.string.unknown_error),
                    fontSize = 24.sp,
                )
            }
        }
        Button(
            onClick = onRefreshClicked,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(stringResource(R.string.refresh), fontSize = 24.sp)
        }
        if (isTracking) {
            Button(
                onClick = onStopTrackingClicked,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(R.string.stop_tracking), fontSize = 24.sp)
            }
        } else {
            Button(
                onClick = onStartTrackingClicked,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(R.string.start_tracking), fontSize = 24.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherContentLoadingPreview() {
    Week3aTheme {
        WeatherContent(
            state = WeatherViewModel.UIState.Loading,
            isTracking = false,
            onRefreshClicked = {},
            onStartTrackingClicked = {},
            onStopTrackingClicked = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherContentSuccessPreview() {
    Week3aTheme {
        WeatherContent(
            state = WeatherViewModel.UIState.Success(
                WeatherInfo(
                    location = Location(
                        latitude = 40.416775,
                        longitude = -3.703790,
                    ),
                    temperature = 15.5,
                )
            ),
            isTracking = false,
            onRefreshClicked = {},
            onStartTrackingClicked = {},
            onStopTrackingClicked = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherContentFailurePreview() {
    Week3aTheme {
        WeatherContent(
            state = WeatherViewModel.UIState.Failure(Exception("Something went wrong")),
            isTracking = false,
            onRefreshClicked = {},
            onStartTrackingClicked = {},
            onStopTrackingClicked = {},
        )
    }
}
