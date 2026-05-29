package com.spotifyclone.ios.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.presentation.ui.downloads.DownloadsScreen
import com.spotifyclone.ios.presentation.ui.home.HomeScreen
import com.spotifyclone.ios.presentation.ui.search.SearchScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.spotifyclone.ios.presentation.ui.ViewModelFactory

@Composable
fun NavGraph(
    navController: NavHostController,
    factory: ViewModelFactory,
    modifier: Modifier = Modifier,
    onSongClick: (Song) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel(factory = factory),
                onSongClick = onSongClick
            )
        }
        composable(Screen.Search.route) {
            SearchScreen(
                viewModel = viewModel(factory = factory),
                onSongClick = onSongClick
            )
        }
        composable(Screen.Downloads.route) {
            DownloadsScreen(
                viewModel = viewModel(factory = factory),
                onSongClick = onSongClick
            )
        }
        composable(Screen.Settings.route) {
            com.spotifyclone.ios.presentation.ui.settings.SettingsScreen(
                viewModel = viewModel(factory = factory)
            )
        }
    }
}
