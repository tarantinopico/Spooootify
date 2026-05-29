package com.spotifyclone.ios.presentation.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.usecase.GetDownloadsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

class HomeViewModel constructor(
    getDownloadsUseCase: GetDownloadsUseCase
) : ViewModel() {

    val recentSongs: StateFlow<List<Song>> = getDownloadsUseCase().map { it.take(10) }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
}
