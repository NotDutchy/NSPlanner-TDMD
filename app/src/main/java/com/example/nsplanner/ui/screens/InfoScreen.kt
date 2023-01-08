package com.example.nsplanner.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nsplanner.domain.entities.Poi

@Composable
fun InfoScreen(
    modifier: Modifier = Modifier,
    poi: Poi
){
    Column(modifier = modifier
        .padding(10.dp)
    ) {
        Text(text = poi.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}