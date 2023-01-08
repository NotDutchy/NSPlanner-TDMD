package com.example.nsplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nsplanner.R
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.RouteManager

@Composable
fun ConfirmScreen(
    modifier: Modifier = Modifier,
    poi: Poi,
    onConfirm: () -> Unit,
    onMoreInfo: (Poi) -> Unit
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Text("${stringResource(id = R.string.ask_travel)} ${poi.name}?", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Row (
            modifier = modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            Button(onClick = { onMoreInfo(poi) }, modifier = modifier.width(120.dp)) {
                Text(text = stringResource(id = R.string.more_info), color = Color.White)
            }
            Button(onClick = {
                RouteManager.vm.startRoute(poi)
                onConfirm() }
                , modifier = modifier.width(120.dp)) {
                Text(text = stringResource(id = R.string.confirm), color = Color.White)
            }
        }
    }
}