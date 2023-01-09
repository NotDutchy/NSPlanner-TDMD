package com.example.nsplanner

import android.app.AlertDialog
import android.content.pm.PackageManager
import android.os.Build
import android.Manifest as Man
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.preference.PreferenceManager
import com.example.nsplanner.datasources.database.StationDao
import com.example.nsplanner.datasources.departure.mapper.toStringList
import com.example.nsplanner.domain.managers.StationManager
import com.example.nsplanner.ui.navigation.Navigator
import com.example.nsplanner.ui.theme.NsPlannerTheme
import dagger.hilt.android.AndroidEntryPoint
import org.osmdroid.config.Configuration
import javax.inject.Inject

@AndroidEntryPoint

class MainActivity : ComponentActivity() {
    @Inject lateinit var dao: StationDao
    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this))

        val json = application.assets.open("stations.json").bufferedReader().use { it.readText() }
        Log.d("", json)

        StationManager.init(json, dao.getAll().toStringList())

        setLocationPermissions()
        setBackgroundPermissions()
        setBackgroundLocationPermissions()

        setContent {
            NsPlannerTheme {
                Navigator(context = this)
            }
        }
    }

    private fun setLocationPermissions(){
        if (checkSinglePermission(Man.permission.ACCESS_FINE_LOCATION) &&
            checkSinglePermission(Man.permission.ACCESS_COARSE_LOCATION)) return
        val permList = arrayOf(Man.permission.ACCESS_FINE_LOCATION, Man.permission.ACCESS_COARSE_LOCATION)
        requestPermissions(permList, 1)
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    private fun setBackgroundLocationPermissions(){
        if(checkSinglePermission(Man.permission.ACCESS_BACKGROUND_LOCATION)) return
        AlertDialog.Builder(this)
            .setTitle(R.string.location_title)
            .setMessage(R.string.location_perms)
            .setPositiveButton(R.string.allow){ _,_ ->
                requestPermissions(arrayOf(Man.permission.ACCESS_BACKGROUND_LOCATION), 1)
            }
            .setNegativeButton(R.string.deny){ dialog,_ ->
                dialog.dismiss()
            }
            .create()
            .show()
    }

    private fun setBackgroundPermissions(){
        if(checkSinglePermission(Man.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)) return
        AlertDialog.Builder(this)
            .setTitle(R.string.title_run_in_background)
            .setMessage(R.string.desc_run_in_background)
            .setPositiveButton(R.string.allow){ _,_ ->
                requestPermissions(arrayOf(Man.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS), 1)
            }
            .setNegativeButton(R.string.deny){ dialog,_ ->
                dialog.dismiss()
            }
            .create()
            .show()
    }

    private fun checkSinglePermission(permission: String) : Boolean {
        return ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED
    }
}
