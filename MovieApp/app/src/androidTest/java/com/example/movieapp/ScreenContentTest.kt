package com.example.movieapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.movieapp.data.local.Profile
import com.example.movieapp.data.local.ProfileRole
import com.example.movieapp.model.Movie
import com.example.movieapp.ui.screens.ChooseProfileScreen
import com.example.movieapp.ui.screens.MovieDetailsScreen
import com.example.movieapp.ui.screens.SearchScreen
import com.example.movieapp.ui.theme.MovieAppTheme
import org.junit.Rule
import org.junit.Test

class ScreenContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun chooseProfileScreen_displaysProfilesAndColors() {
        val sampleProfiles = listOf(
            Profile(id = 1, name = "Maya", photoUri = null, role = ProfileRole.BLUE),
            Profile(id = 2, name = "Leo", photoUri = null, role = ProfileRole.PURPLE)
        )

        composeTestRule.setContent {
            MovieAppTheme {
                ChooseProfileScreen(
                    profiles = sampleProfiles,
                    onProfileSelected = {},
                    onCreateProfileClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Maya").assertIsDisplayed()
        composeTestRule.onNodeWithText("Blue").assertIsDisplayed()
        composeTestRule.onNodeWithText("Leo").assertIsDisplayed()
        composeTestRule.onNodeWithText("Purple").assertIsDisplayed()
    }

    @Test
    fun searchScreen_displaysSearchFieldAndHeading() {
        composeTestRule.setContent {
            MovieAppTheme {
                SearchScreen(
                    movies = emptyList(),
                    onMovieClick = {},
                    onSearch = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Search movies").assertIsDisplayed()
        composeTestRule.onNodeWithText("Popular Movies").assertIsDisplayed()
    }

    @Test
    fun movieDetailsScreen_displaysMovieInfo() {
        val sampleMovie = Movie(
            id = 42,
            title = "Arrival",
            overview = "A linguist works with the military to communicate with aliens.",
            posterPath = null,
            voteAverage = 7.9,
            releaseDate = "2016-11-11"
        )

        composeTestRule.setContent {
            MovieAppTheme {
                MovieDetailsScreen(
                    movie = sampleMovie,
                    isLoading = false,
                    error = null
                )
            }
        }

        composeTestRule.onNodeWithText("Arrival").assertIsDisplayed()
        composeTestRule.onNodeWithText("Rating: 7.9/10").assertIsDisplayed()
    }
}