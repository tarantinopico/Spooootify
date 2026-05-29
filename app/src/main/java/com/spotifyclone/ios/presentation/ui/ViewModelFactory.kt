package com.spotifyclone.ios.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.spotifyclone.ios.di.AppContainer
import com.spotifyclone.ios.presentation.ui.downloads.DownloadsViewModel
import com.spotifyclone.ios.presentation.ui.home.HomeViewModel
import com.spotifyclone.ios.presentation.ui.player.PlayerViewModel
import com.spotifyclone.ios.presentation.ui.search.SearchViewModel
import com.spotifyclone.ios.presentation.ui.settings.SettingsViewModel

class ViewModelFactory(private val container: AppContainer) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(container.getDownloadsUseCase) as T
            }
            modelClass.isAssignableFrom(SearchViewModel::class.java) -> {
                SearchViewModel(container.searchSongsUseCase) as T
            }
            modelClass.isAssignableFrom(DownloadsViewModel::class.java) -> {
                DownloadsViewModel(container.getDownloadsUseCase, container.removeDownloadUseCase) as T
            }
            modelClass.isAssignableFrom(PlayerViewModel::class.java) -> {
                PlayerViewModel(
                    container.musicServiceConnection,
                    container.getStreamUrlUseCase,
                    container.addToDownloadsUseCase,
                    container.observeDownloadStatusUseCase,
                    container.removeDownloadUseCase
                ) as T
            }
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> {
                SettingsViewModel(container.updateSettingsUseCase) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
