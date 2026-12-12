package com.example.movieapp

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.movieapp.ui.navigation.AppNavigation
import org.junit.Rule
import org.junit.Test

class AppNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun appNavigation_startsOnChooseProfileScreen() {
        composeTestRule.setContent {
            AppNavigation(windowWidthSizeClass = WindowWidthSizeClass.Compact)
        }

        composeTestRule.onNodeWithText("Who is watching?").assertIsDisplayed()
        composeTestRule.onNodeWithText("Create Profile").assertIsDisplayed()
    }

    @Test
    fun appNavigation_clickingCreateProfile_opensProfileScreen() {
        composeTestRule.setContent {
            AppNavigation(windowWidthSizeClass = WindowWidthSizeClass.Compact)
        }

        composeTestRule.onNodeWithText("Create Profile").performClick()
        composeTestRule.onNodeWithText("Choose your background").assertIsDisplayed()
    }
}