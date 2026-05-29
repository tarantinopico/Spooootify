package com.spotifyclone.ios.domain.repository

import com.spotifyclone.ios.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface DownloadRepository {
    val downloadedSongs: Flow<List<Song>>
    fun isDownloaded(videoId: String): Flow<Boolean>
    suspend fun addDownload(song: Song, url: String)
    suspend fun removeDownload(videoId: String)
    suspend fun clearAll()
}
