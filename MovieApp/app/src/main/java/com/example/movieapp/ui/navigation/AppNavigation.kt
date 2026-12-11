package com.example.movieapp.ui.navigation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlinx.coroutines.flow.flowOf

import com.example.movieapp.data.local.Profile
import com.example.movieapp.data.local.ProfileRole
import com.example.movieapp.ui.screens.ChooseProfileScreen
import com.example.movieapp.ui.screens.HomeScreen
import com.example.movieapp.ui.screens.SearchScreen
import com.example.movieapp.ui.screens.MovieDetailsScreen
import com.example.movieapp.ui.screens.ProfileScreen
import com.example.movieapp.ui.screens.TopMoviesScreen
import com.example.movieapp.ui.theme.MovieAppTheme
import com.example.movieapp.ui.viewmodel.MovieViewModel
import com.example.movieapp.ui.viewmodel.ProfileViewModel
import com.example.movieapp.ui.viewmodel.TopMovieViewModel

@Composable
fun AppNavigation(
    windowWidthSizeClass: WindowWidthSizeClass = WindowWidthSizeClass.Compact
) {
    val navController = rememberNavController()
    val isExpandedScreen = windowWidthSizeClass != WindowWidthSizeClass.Compact

    val movieViewModel: MovieViewModel = viewModel()
    val uiState by movieViewModel.uiState.collectAsState()

    val profileViewModel: ProfileViewModel = viewModel()
    val profiles by profileViewModel.profiles.collectAsState()

    val topMovieViewModel: TopMovieViewModel = viewModel()

    var activeProfile by remember {
        mutableStateOf<Profile?>(null)
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val activeProfileMoviesFlow = remember(activeProfile?.id) {
        if (activeProfile != null) {
            topMovieViewModel.getTopMovies(activeProfile!!.id)
        } else {
            flowOf(emptyList())
        }
    }

    val activeProfileMovies by activeProfileMoviesFlow.collectAsState(
        initial = emptyList()
    )

    val isPurple = activeProfile?.let {
        ProfileRole.normalize(it.role) == ProfileRole.PURPLE
    } == true



    MovieAppTheme(isPurple = isPurple) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Row(modifier = Modifier.fillMaxSize()) {
                // 1. Tablet / Foldable Navigation: Side NavigationRail
                if (isExpandedScreen && activeProfile != null) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        Spacer(Modifier.weight(1f))

                        NavigationRailItem(
                            selected = currentRoute == MovieAppScreen.Home.name,
                            onClick = {
                                navController.navigate(MovieAppScreen.Home.name) {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("⌂") },
                            label = { Text("Home") }
                        )

                        NavigationRailItem(
                            selected = currentRoute == MovieAppScreen.Search.name,
                            onClick = {
                                navController.navigate(MovieAppScreen.Search.name) {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("⌕") },
                            label = { Text("Search") }
                        )

                        NavigationRailItem(
                            selected = currentRoute == MovieAppScreen.TopMovies.name,
                            onClick = {
                                navController.navigate(MovieAppScreen.TopMovies.name) {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("★") },
                            label = { Text("Top 10") }
                        )



                        NavigationRailItem(
                            selected = currentRoute == MovieAppScreen.Profile.name,
                            onClick = {
                                navController.navigate(MovieAppScreen.Profile.name) {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("●") },
                            label = { Text("Profile") }
                        )

                        Spacer(Modifier.weight(1f))
                    }
                }

                // 2. Main Screen Content + Phone Bottom NavigationBar
                Scaffold(
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = {
                        if (!isExpandedScreen && activeProfile != null) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface
                            ) {
                                NavigationBarItem(
                                    selected = currentRoute == MovieAppScreen.Home.name,
                                    onClick = {
                                        navController.navigate(MovieAppScreen.Home.name) {
                                            launchSingleTop = true
                                        }
                                    },
                                    icon = { Text("⌂") },
                                    label = { Text("Home") }
                                )

                                NavigationBarItem(
                                    selected = currentRoute == MovieAppScreen.Search.name,
                                    onClick = {
                                        navController.navigate(MovieAppScreen.Search.name) {
                                            launchSingleTop = true
                                        }
                                    },
                                    icon = { Text("⌕") },
                                    label = { Text("Search") }
                                )

                                NavigationBarItem(
                                    selected = currentRoute == MovieAppScreen.TopMovies.name,
                                    onClick = {
                                        navController.navigate(MovieAppScreen.TopMovies.name) {
                                            launchSingleTop = true
                                        }
                                    },
                                    icon = { Text("★") },
                                    label = { Text("Top 10") }
                                )


                                NavigationBarItem(
                                    selected = currentRoute == MovieAppScreen.Profile.name,
                                    onClick = {
                                        navController.navigate(MovieAppScreen.Profile.name) {
                                            launchSingleTop = true
                                        }
                                    },
                                    icon = { Text("●") },
                                    label = { Text("Profile") }
                                )
                            }
                        }
                    }
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "ChooseProfile",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("ChooseProfile") {
                            ChooseProfileScreen(
                                profiles = profiles,

                                onProfileSelected = { profile ->
                                    activeProfile = profile

                                    navController.navigate(MovieAppScreen.Home.name) {
                                        popUpTo("ChooseProfile") {
                                            inclusive = false
                                        }
                                    }
                                },

                                onCreateProfileClick = {
                                    navController.navigate(MovieAppScreen.Profile.name)
                                }
                            )
                        }

                        composable(MovieAppScreen.Home.name) {
                            HomeScreen(
                                uiState = uiState,
                                onMovieClick = { id ->
                                    navController.navigate(
                                        "${MovieAppScreen.Details.name}/$id"
                                    )
                                }
                            )
                        }

                        composable(MovieAppScreen.Search.name) {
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
                                error = uiState.error,

                                onAddToTop10 = if (activeProfile != null) {
                                    {
                                        topMovieViewModel.addMovie(
                                            profileId = activeProfile!!.id,
                                            movieId = movieId
                                        )
                                    }
                                } else null,

                                isAlreadyInTop10 = activeProfileMovies.any {
                                    it.movieId == movieId
                                },

                                isTop10Full = activeProfileMovies.size >= 10
                            )
                        }

                        composable(MovieAppScreen.Profile.name) {
                            ProfileScreen(
                                onSwitchProfile = {
                                    activeProfile = null
                                    navController.popBackStack(
                                        route = "ChooseProfile",
                                        inclusive = false
                                    )
                                }
                            )
                        }

                        composable(MovieAppScreen.TopMovies.name) {
                            if (activeProfile != null) {
                                TopMoviesScreen(
                                    profileId = activeProfile!!.id
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
