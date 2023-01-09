package com.example.nsplanner

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@HiltAndroidTest
class InstrumentedTest {

    @get:Rule(order = 1)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 2)
    val testRule = createAndroidComposeRule(MainActivity::class.java)

    @Before
    fun setup(){
        hiltRule.inject()
    }

    @Test
    fun happyInstrumentation(){
        testRule.onNodeWithTag("MENU").performClick()
        testRule.onNodeWithText(testRule.activity.getString(R.string.all_stations)).performClick()
        testRule.onNodeWithText("Rotterdam Centraal").performClick()
        testRule.onNodeWithText(testRule.activity.getString(R.string.confirm_route)).performClick()
    }
}