package com.example.nsplanner.ui.navigation

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.nsplanner.R
import com.example.nsplanner.di.builders.NotificationBuilder
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.ui.components.DrawerBody
import com.example.nsplanner.ui.components.DrawerHeader
import com.example.nsplanner.ui.components.MenuBar
import com.example.nsplanner.ui.components.MenuItem
import com.example.nsplanner.ui.screens.*
import com.example.nsplanner.ui.theme.NavigationDrawerComposeTheme
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import kotlinx.coroutines.*


enum class AppNavigator(@StringRes val title: Int){
    Map(title = R.string.app_name),
    StationChoice(title = R.string.station_choice),
    AllStation(title = R.string.all_stations),
    ConfirmRoute(title = R.string.confirm_route),
    StationInfo(title = R.string.station_info),
    Favourites(title = R.string.favourites)
}

@SuppressLint("PermissionLaunchedDuringComposition")
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun Navigator(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    context: Context,
){
    val title = stringResource(id = R.string.near_dest)
    val desc = stringResource(id = R.string.desc_near)
    val locationPermissionsState = rememberMultiplePermissionsState(
        listOf(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION,
        )
    )

    var poi by remember { mutableStateOf<Poi?>(null) }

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
                         },
                     )
            },
            drawerGesturesEnabled = scaffoldState.drawerState.isOpen,
            drawerContent = {
                DrawerHeader()
                DrawerBody(items = listOf(
                    MenuItem(
                        id = "go",
                        title = stringResource(id = R.string.go_to_station),
                        contentDescription = stringResource(id = R.string.desc_go_to),
                        vectorIcon = Icons.Default.Place
                    ),
                    MenuItem(
                        id = "stations",
                        title = stringResource(id = R.string.all_stations),
                        contentDescription = stringResource(id = R.string.desc_all_stations),
                        vectorIcon = Icons.Default.DateRange
                    ),
                    MenuItem(
                        id = "favourites",
                        title = stringResource(id = R.string.favourites),
                        contentDescription = stringResource(id = R.string.desc_favourites),
                        vectorIcon = Icons.Default.Star
                    )
                ), onItemClick = {

                    when(it.id){
                        "stations" -> navController.navigate(AppNavigator.AllStation.name)
                        "go" -> navController.navigate(AppNavigator.StationChoice.name)
                        "favourites" -> navController.navigate(AppNavigator.Favourites.name)
                    }
                    scope.launch { scaffoldState.drawerState.close() }
                })
            },
        ) { innerPadding ->
            NavHost(
                navController = navController,
                modifier = modifier.padding(innerPadding),
                startDestination = AppNavigator.Map.name
            ){
                composable(route = AppNavigator.Map.name){
                    MapScreen(onPoiClicked = {
                        poi = it
                        NotificationBuilder.sendNotification(context, title, desc)
                        navController.navigate(AppNavigator.StationInfo.name)
                    })
                }
                composable(route = AppNavigator.AllStation.name){
                    StationsScreen { poi = it
                        navController.navigate(AppNavigator.ConfirmRoute.name)}
                }
                composable(route = AppNavigator.StationChoice.name){
                    SelectionScreen(onStationSelected = {
                        poi = it
                        navController.navigate(AppNavigator.ConfirmRoute.name)
                    })
                }
                composable(route = AppNavigator.ConfirmRoute.name){
                    ConfirmScreen(poi = poi!!, onConfirm = {
                        navController.popBackStack(AppNavigator.Map.name, false)
                    }, onMoreInfo = {
                        poi = it
                        navController.navigate(AppNavigator.StationInfo.name)
                    })
                }
                composable(route = AppNavigator.StationInfo.name){
                    InfoScreen(poi = poi!!)
                }
                composable(route = AppNavigator.Favourites.name){
                    FavouriteScreen(onStationSelected = {
                        poi = it
                        navController.navigate(AppNavigator.ConfirmRoute.name)
                    })
                }
            }
        }
    }
}