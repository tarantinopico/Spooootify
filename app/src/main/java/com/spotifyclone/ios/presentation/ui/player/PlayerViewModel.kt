package com.spotifyclone.ios.presentation.ui.player

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spotifyclone.ios.domain.model.Resource
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.usecase.AddToDownloadsUseCase
import com.spotifyclone.ios.domain.usecase.GetStreamUrlUseCase
import com.spotifyclone.ios.domain.usecase.ObserveDownloadStatusUseCase
import com.spotifyclone.ios.domain.usecase.RemoveDownloadUseCase
import com.spotifyclone.ios.service.MusicServiceConnection
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class PlayerViewModel constructor(
    private val musicServiceConnection: MusicServiceConnection,
    private val getStreamUrlUseCase: GetStreamUrlUseCase,
    private val addToDownloadsUseCase: AddToDownloadsUseCase,
    private val observeDownloadStatusUseCase: ObserveDownloadStatusUseCase,
    private val removeDownloadUseCase: RemoveDownloadUseCase
) : ViewModel() {

    val currentSong = musicServiceConnection.currentSong
    val isPlaying = musicServiceConnection.isPlaying
    val progress = musicServiceConnection.playbackPosition
    val duration = musicServiceConnection.duration
    
    private val _streamError = MutableStateFlow<String?>(null)
    val streamError: StateFlow<String?> = _streamError.asStateFlow()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val isDownloaded: StateFlow<Boolean> = currentSong.flatMapLatest { song ->
        if (song != null) {
            observeDownloadStatusUseCase(song.videoId)
        } else {
            flowOf(false)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun play(song: Song) {
        viewModelScope.launch {
            _streamError.value = null
            if (song.streamUrl != null) {
                // Offline playback
                musicServiceConnection.playStream(song, song.streamUrl)
            } else {
                // Online streaming
                when (val result = getStreamUrlUseCase(song.videoId)) {
                    is Resource.Success -> {
                        musicServiceConnection.playStream(song, result.data)
                    }
                    is Resource.Error -> {
                        _streamError.value = result.message
                    }
                    else -> {}
                }
            }
        }
    }

    fun togglePlayPause() = musicServiceConnection.togglePlayPause()

    fun seekTo(positionMs: Long) = musicServiceConnection.seekTo(positionMs)

    fun toggleDownload() {
        val song = currentSong.value ?: return
        viewModelScope.launch {
            if (isDownloaded.value) {
                removeDownloadUseCase(song.videoId)
            } else {
                when (val result = getStreamUrlUseCase(song.videoId)) {
                    is Resource.Success -> {
                        addToDownloadsUseCase(song, result.data)
                    }
                    is Resource.Error -> {
                        _streamError.value = "Failed to get download URL"
                    }
                    else -> {}
                }
            }
        }
    }
}
