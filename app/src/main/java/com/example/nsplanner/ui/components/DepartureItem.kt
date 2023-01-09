package com.example.nsplanner.ui.components

import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.entities.RouteStation
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import com.example.nsplanner.R

@Composable
fun DepartureItem(
    departure: Departure,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(125.dp)
            .padding(5.dp, 10.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color.Gray)
            .border(BorderStroke(1.dp, Color.Black), RoundedCornerShape(20.dp))
            .fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = modifier
                    .height(125.dp)
                    .padding(10.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Top
            ) {
                Text(text = departure.direction, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(text = departure.trainCategory, fontSize = 16.sp)
                Text(text = departure.name, fontSize = 16.sp)
            }
            Column(
                modifier = modifier
                    .height(125.dp)
                    .padding(10.dp),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = "${stringResource(id = R.string.track)} ${departure.track}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    Text(text = "${stringResource(id = R.string.departure)} ${LocalDateTime.parse(departure.departureTime.dropLast(5)).toString().replace("T", " ")}", fontSize = 16.sp)
                }
            }
        }
    }
}

@Preview
@Composable
fun previewDepartureItem() {
    DepartureItem(
        departure = Departure(
            "Zuid",
            "Thuis",
            "2023-01-07T17:45:00+0100",
            "3",
            false,
            listOf(RouteStation("Haha", "123")),
            "SPR",
            "INCOMING"
        )
    )

}