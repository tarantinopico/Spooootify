package com.spotifyclone.ios.presentation.ui.downloads

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.usecase.GetDownloadsUseCase
import com.spotifyclone.ios.domain.usecase.RemoveDownloadUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class DownloadsViewModel constructor(
    getDownloadsUseCase: GetDownloadsUseCase,
    private val removeDownloadUseCase: RemoveDownloadUseCase
) : ViewModel() {

    val downloads: StateFlow<List<Song>> = getDownloadsUseCase().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun removeDownload(videoId: String) {
        viewModelScope.launch {
            removeDownloadUseCase(videoId)
        }
    }
}
