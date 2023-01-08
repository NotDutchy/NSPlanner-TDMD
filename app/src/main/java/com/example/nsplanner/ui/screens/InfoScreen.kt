package com.example.nsplanner.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.ui.viewmodels.InfoScreenViewmodel

@Composable
fun InfoScreen(
    viewmodel: InfoScreenViewmodel = hiltViewModel(),
    modifier: Modifier = Modifier,
    poi: Poi
){
    Column(modifier = modifier
        .padding(10.dp)
    ) {
        Text(text = poi.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}