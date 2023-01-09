package com.example.nsplanner

import androidx.compose.material.Text
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.test.espresso.internal.inject.InstrumentationContext
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.nsplanner.di.builders.NotificationBuilder
import com.example.nsplanner.domain.entities.Location
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.entities.Station
import com.example.nsplanner.ui.navigation.AppNavigator
import com.example.nsplanner.ui.navigation.Navigator
import com.example.nsplanner.ui.screens.ConfirmScreen
import com.example.nsplanner.ui.screens.InfoScreen
import com.example.nsplanner.ui.screens.MapScreen
import com.example.nsplanner.ui.theme.NsPlannerTheme
import com.example.nsplanner.ui.viewmodels.InfoScreenViewmodel
import com.example.nsplanner.ui.viewmodels.MapViewModel
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject


@HiltAndroidTest
class InstrumentedTest {
    private val context = InstrumentationRegistry.getInstrumentation().targetContext
    private val poi = Poi("Test", "test", Location(54.8, 29.8))

    @get:Rule(order = 1)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 2)
    val testRule = createComposeRule()

    @Inject
    lateinit var infoScreenViewModel: InfoScreenViewmodel
    @Inject
    lateinit var mapScreenViewModel: MapViewModel

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun testInfoScreen() {
        testRule.setContent {
            NsPlannerTheme() {
                InfoScreen(infoScreenViewModel, poi = poi)
            }
        }
        testRule.onNodeWithTag("FAVOR").assertIsDisplayed()
        testRule.onNodeWithTag("FAVOR").performClick()
        testRule.onNodeWithText("test").assertIsDisplayed()
    }

    @Test
    fun testMapScreen() {
        testRule.setContent {
            val navController: NavHostController = rememberNavController()
            NsPlannerTheme() {
                MapScreen(mapScreenViewModel, onPoiClicked = {
                    poi
                    NotificationBuilder.sendNotification(context, "title", "desc")
                    navController.navigate(AppNavigator.StationInfo.name)
                })
            }
        }
        testRule.onNodeWithTag("MAP").assertIsDisplayed()
    }

    @Test
    fun testConfirmScreen() {
        testRule.setContent {
            val navController: NavHostController = rememberNavController()
            NsPlannerTheme() {
                ConfirmScreen(
                    poi = poi,
                    onConfirm = { navController.popBackStack(AppNavigator.Map.name, false) },
                    onMoreInfo = {
                        poi
                        navController.navigate(AppNavigator.StationInfo.name)
                    })
            }
        }
        testRule.onNodeWithText("More Info").assertIsDisplayed()
        testRule.onNodeWithText("Confirm").assertIsDisplayed()
    }

/*    @Test
    fun happyInstrumentation(){
        testRule.onNodeWithTag("MENU").performClick()
        testRule.onNodeWithText(testRule.activity.getString(R.string.all_stations)).performClick()
        testRule.onNodeWithText("Rotterdam Centraal").performClick()
        testRule.onNodeWithText(testRule.activity.getString(R.string.confirm_route)).performClick()
    }*/
}