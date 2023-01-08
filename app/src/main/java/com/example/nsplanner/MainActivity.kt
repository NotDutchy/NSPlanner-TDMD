package com.example.nsplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.preference.PreferenceManager
import com.example.nsplanner.domain.managers.StationManager
import com.example.nsplanner.ui.navigation.Navigator
import com.example.nsplanner.ui.theme.NsPlannerTheme
import dagger.hilt.android.AndroidEntryPoint
import org.osmdroid.config.Configuration

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this))

        val json = application.assets.open("stations.json").bufferedReader().use { it.readText() }
        StationManager.init(json)

        setContent {
            NsPlannerTheme {
                Navigator(context = this)
            }
        }
    }
}
