package com.example.movieapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movieapp.data.local.Profile
import com.example.movieapp.data.local.ProfileRole
import com.example.movieapp.ui.navigation.MovieAppScreen
import com.example.movieapp.ui.screens.ChooseProfileScreen
import com.example.movieapp.ui.screens.ProfileScreen
import com.example.movieapp.ui.theme.MovieAppTheme
import org.junit.Rule
import org.junit.Test

class AppNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun navigation_startsOnChooseProfile_andOpensProfileScreen() {
        val sampleProfiles = listOf(
            Profile(id = 1, name = "Maya", photoUri = null, role = ProfileRole.BLUE)
        )

        composeTestRule.setContent {
            MovieAppTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "ChooseProfile"
                ) {
                    composable("ChooseProfile") {
                        ChooseProfileScreen(
                            profiles = sampleProfiles,
                            onProfileSelected = {
                                navController.navigate(MovieAppScreen.Home.name)
                            },
                            onCreateProfileClick = {
                                navController.navigate(MovieAppScreen.Profile.name)
                            }
                        )
                    }
                    composable(MovieAppScreen.Home.name) {
                        androidx.compose.material3.Text("Discover Movies")
                    }
                    composable(MovieAppScreen.Profile.name) {
                        ProfileScreen(
                            onSwitchProfile = {
                                navController.popBackStack("ChooseProfile", inclusive = false)
                            }
                        )
                    }
                }
            }
        }

        composeTestRule.onNodeWithText("Who is watching?").assertIsDisplayed()
        composeTestRule.onNodeWithText("Create Profile").performClick()
        composeTestRule.onNodeWithText("Choose your background").assertIsDisplayed()
    }
}