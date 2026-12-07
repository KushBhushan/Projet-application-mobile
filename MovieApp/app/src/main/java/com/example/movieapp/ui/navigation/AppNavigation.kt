package com.example.movieapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.example.movieapp.ui.screens.HomeScreen
import com.example.movieapp.ui.screens.SearchScreen
import androidx.compose.runtime.LaunchedEffect
import com.example.movieapp.ui.screens.MovieDetailsScreen
import com.example.movieapp.ui.screens.ProfileScreen
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.movieapp.ui.viewmodel.MovieViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val movieViewModel: MovieViewModel = viewModel()
    val uiState by movieViewModel.uiState.collectAsState()
    NavHost(
        navController = navController,
        startDestination = MovieAppScreen.Home.name
    ) {

        composable(route = MovieAppScreen.Home.name) {
            HomeScreen(
                onLoginClick = {
                    navController.navigate(MovieAppScreen.Search.name)
                }
            )
        }

        composable(route = MovieAppScreen.Search.name) {
            SearchScreen(
                movies = uiState.popularMovies,
                searchResults = uiState.searchResults,
                isLoading = uiState.isLoading,
                error = uiState.error,
                onSearch = { query ->
                    movieViewModel.searchMovies(query)
                },
                onMovieClick = { id ->
                    navController.navigate(
                        "${MovieAppScreen.Details.name}/$id"
                    )
                }
            )
        }

        composable(
            route = "${MovieAppScreen.Details.name}/{movieId}",
            arguments = listOf(
                navArgument("movieId") {
                    type = NavType.IntType
                }
            )
        ) { entry ->

            val movieId = entry.arguments?.getInt("movieId") ?: 0

            LaunchedEffect(movieId) {
                movieViewModel.loadMovieDetails(movieId)
            }

            MovieDetailsScreen(
                movie = uiState.selectedMovie,
                isLoading = uiState.isLoading,
                error = uiState.error
            )
        }

        composable(MovieAppScreen.Profile.name) {
            ProfileScreen()
        }
    }
}