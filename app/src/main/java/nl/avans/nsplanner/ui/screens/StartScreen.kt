package nl.avans.nsplanner.ui

import android.Manifest
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import nl.avans.nsplanner.ui.theme.Week3aTheme

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun StartScreen(
    onGreetingButtonClicked: () -> Unit,
    onGreetingToggleButtonClicked: () -> Unit,
    onGreetingListButtonClicked: () -> Unit,
    onGreetingGridButtonClicked: () -> Unit,
    onWeatherButtonClicked: () -> Unit,
    onMapButtonClicked: () -> Unit,
    modifier:Modifier = Modifier,
) {
    val locationPermissionsState = rememberMultiplePermissionsState(
        listOf(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION,
        )
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(12.dp)
            .fillMaxSize(),
    ) {
        Button(
            onClick = onGreetingButtonClicked,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(id = R.string.greeting))
        }
        Button(
            onClick = onGreetingToggleButtonClicked,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(id = R.string.greeting_toggle))
        }
        Button(
            onClick = onGreetingListButtonClicked,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(id = R.string.greeting_list))
        }
        Button(
            onClick = onGreetingGridButtonClicked,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(id = R.string.greeting_grid))
        }
        // TODO: Not according to best practices for asking permissions
        if (locationPermissionsState.allPermissionsGranted) {
            Button(
                onClick = onWeatherButtonClicked,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(text = stringResource(id = R.string.weather))
            }
            Button(
                onClick = onMapButtonClicked,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(text = stringResource(id = R.string.map))
            }
        } else {
            val allPermissionsRevoked =
                locationPermissionsState.permissions.size == locationPermissionsState.revokedPermissions.size
            if (!allPermissionsRevoked) {
                // If not all the permissions are revoked, it's because the user accepted the COARSE
                // location permission, but not the FINE one.
                Text(stringResource(R.string.location_permission_fine))
            } else if (locationPermissionsState.shouldShowRationale) {
                // Both location permissions have been denied
                Text(stringResource(R.string.location_permission_rationale))
            } else {
                // First time the user sees this feature or the user doesn't want to be asked again
                Text(stringResource(R.string.location_permission))
            }

            Button(onClick = { locationPermissionsState.launchMultiplePermissionRequest() }) {
                Text(
                    if (!allPermissionsRevoked)
                        stringResource(R.string.request_prices_location)
                    else
                        stringResource(R.string.request_permissions)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 600)
@Composable
fun StartScreenPreview() {
    Week3aTheme {
        StartScreen(
            onGreetingButtonClicked = {},
            onGreetingToggleButtonClicked = {},
            onGreetingListButtonClicked = {},
            onGreetingGridButtonClicked = {},
            onWeatherButtonClicked = {},
            onMapButtonClicked = {},
        )
    }
}
