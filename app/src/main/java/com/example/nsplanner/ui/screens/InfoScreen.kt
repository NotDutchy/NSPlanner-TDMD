package com.example.nsplanner.ui.screens

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role.Companion.Button
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.ui.components.DepartureItem
import com.example.nsplanner.ui.viewmodels.InfoScreenViewmodel
import com.example.nsplanner.R

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun InfoScreen(
    viewmodel: InfoScreenViewmodel = hiltViewModel(),
    @SuppressLint("ModifierParameter") modifier: Modifier = Modifier,
    poi: Poi,
) {
    LaunchedEffect(key1 = true) {
        viewmodel.getDeparturesForStation(poi.id)
        Log.d("INFOSCREEN", viewmodel.currentDepartureList.toString())
    }

    viewmodel.state.value = poi.favourite
    val currentDepartures = viewmodel.currentDepartureList.observeAsState()

    val favourite by viewmodel.stateFlow.collectAsState()

    Column(
        modifier = modifier.padding(20.dp)
    ) {
        Text(text = poi.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Button(onClick = {
            if(favourite){
                viewmodel.state.value = false
                poi.favourite = false
                viewmodel.unfavouriteStation(poi)
            }else{
                viewmodel.state.value = true
                poi.favourite = true
                viewmodel.favouriteStation(poi)
            }
        }, modifier = modifier.width(220.dp).testTag("FAVOR")){
            if(favourite){
                Text(text = stringResource(id = R.string.del_fav))
            }else{
                Text(text = stringResource(id = R.string.make_fav))
            }
        }
        currentDepartures.value?.let { departures ->
            LazyColumn(
                modifier = modifier.padding(10.dp)
            ) {
                items(items = departures) { departure ->
                    DepartureItem(departure = departure)
                }
            }
        }
    }
}