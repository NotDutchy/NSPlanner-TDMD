package nl.avans.nsplanner

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.printToLog
// import nl.avans.week3a.ui.GreetingScreen
import nl.avans.nsplanner.ui.theme.Week3aTheme
import org.junit.Rule
import org.junit.Test

class GreetingScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()
    // use createAndroidComposeRule<YourActivity>() if you need access to
    // an activity
    // val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun a_greeting_must_exist() {
        // Start the app
        composeTestRule.setContent {
            Week3aTheme {
                GreetingScreen()
            }
        }

        composeTestRule.onRoot().printToLog("HelloTest")

        composeTestRule.onNodeWithContentDescription("Greeting").assertExists()
    }

}