package com.solestudio.mibilletera.navigation

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.solestudio.mibilletera.R
import com.solestudio.mibilletera.ui.theme.MiBilleteraTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppNavHostTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun startDestinationShowsCaptureScreen() {
        composeTestRule.setContent {
            MiBilleteraTheme {
                AppNavHost()
            }
        }

        composeTestRule
            .onNodeWithText(
                composeTestRule.activity.getString(R.string.capture_placeholder),
                substring = true,
            )
            .assertExists()
    }
}
