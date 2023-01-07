package com.example.nsplanner.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nsplanner.R

@Composable
fun DrawerHeader() {
    Card(
        elevation = 10.dp, modifier = Modifier
            .background(Color.Blue)
            .fillMaxWidth(), backgroundColor = colorResource(
            id = R.color.black
        )

    ) {
        Text(text = stringResource(id = R.string.app_name), fontSize = 26.sp, color = Color.White, modifier = Modifier
            .padding(12.dp)
            .padding(start = 20.dp), fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DrawerBody(){

}