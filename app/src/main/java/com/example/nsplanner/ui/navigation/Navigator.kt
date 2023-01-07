package com.example.nsplanner.ui.navigation

import android.Manifest
import android.annotation.SuppressLint
import android.util.Log
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.nsplanner.R
import com.example.nsplanner.ui.screens.MapScreen
import com.example.nsplanner.ui.theme.NavigationDrawerComposeTheme
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import compose.icons.EvaIcons
import compose.icons.evaicons.Outline
import compose.icons.evaicons.outline.QuestionMarkCircle
import kotlinx.coroutines.*


enum class AppNavigator(@StringRes val title: Int){
    Map(title = R.string.app_name),
    StationChoice(title = R.string.station_choice),
    StartRoute(title = R.string.enable_route),
    ConfirmRoute(title = R.string.confirm_route),
    StationInfo(title = R.string.station_info)
}

@SuppressLint("PermissionLaunchedDuringComposition")
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun Navigator(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
){
    val locationPermissionsState = rememberMultiplePermissionsState(
        listOf(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION,
        )
    )

    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentScreen = AppNavigator.valueOf(
        backStackEntry?.destination?.route?: AppNavigator.Map.name
    )

    NavigationDrawerComposeTheme{
        val scaffoldState = rememberScaffoldState()
        val scope = rememberCoroutineScope()
        Scaffold(
            scaffoldState = scaffoldState,
            topBar = {
                     MenuBar(
                         onNavigationIconClick = {
                             scope.launch{
                                 scaffoldState.drawerState.open()
                             }
                         },
                         canNavigateBack = navController.previousBackStackEntry != null,
                         navigateUp = {
                             navController.navigateUp()
                         })
            },
            drawerGesturesEnabled = scaffoldState.drawerState.isOpen,
        ) { innerPadding ->
            NavHost(
                navController = navController,
                modifier = modifier.padding(innerPadding),
                startDestination = AppNavigator.Map.name
            ){
                composable(route = AppNavigator.Map.name){
                    MapScreen()
                }
            }
        }
    }
}