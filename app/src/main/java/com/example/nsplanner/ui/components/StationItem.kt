package com.example.nsplanner.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nsplanner.R
import com.example.nsplanner.domain.entities.Location
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.LocationManager
import com.example.nsplanner.domain.managers.RouteManager
import java.math.RoundingMode
import kotlin.math.roundToInt

@Composable
fun StationItem(
    poi : Poi,
    modifier : Modifier = Modifier,
    onClick : (Poi) -> Unit
) {
    Box(
        modifier = modifier
            .padding(5.dp, 10.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color.Gray)
            .border(BorderStroke(1.dp, Color.Black), RoundedCornerShape(20.dp))
            .fillMaxWidth()
            .clickable { onClick(poi) }
    ) {
        Row(
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.Top
        ) {

            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .padding(10.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Top
            ) {
                Text(text = poi.name, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start
                ) {
                    val distance = (LocationManager.calculateDistance(poi) + 1).roundToInt()
                    Text("${stringResource(R.string.distance)}: ~ $distance km")
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewRouteChoiceView() {
    StationItem(poi = Poi("HEG", "Lansingerland-Zoetermeer", Location(23.2, 23.2)), onClick = {})
}