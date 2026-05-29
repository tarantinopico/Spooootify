package com.spotifyclone.ios.data.repository

import android.content.Context
import androidx.media3.exoplayer.offline.Download
import androidx.media3.exoplayer.offline.DownloadManager
import androidx.media3.exoplayer.offline.DownloadRequest
import android.net.Uri
import com.spotifyclone.ios.data.local.dao.DownloadedSongDao
import com.spotifyclone.ios.data.local.entity.DownloadedSongEntity
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.repository.DownloadRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.File
import javax.inject.Inject

class DownloadRepositoryImpl constructor(
    private val context: Context,
    private val downloadManager: DownloadManager,
    private val dao: DownloadedSongDao
) : DownloadRepository {

    override val downloadedSongs: Flow<List<Song>> = dao.getAll().map { entities ->
        entities.map { entity ->
            Song(
                id = entity.videoId,
                title = entity.title,
                artist = entity.artist,
                videoId = entity.videoId,
                durationSec = entity.durationSec,
                thumbnailUrl = entity.thumbnailUrl,
                streamUrl = Uri.fromFile(File(entity.localPath)).toString()
            )
        }
    }

    override fun isDownloaded(videoId: String): Flow<Boolean> = dao.isDownloaded(videoId)

    override suspend fun addDownload(song: Song, url: String) {
        val downloadRequest = DownloadRequest.Builder(song.videoId, Uri.parse(url)).build()
        downloadManager.addDownload(downloadRequest)
        
        // Save metadata to Room immediately to show in UI
        val entity = DownloadedSongEntity(
            videoId = song.videoId,
            title = song.title,
            artist = song.artist,
            durationSec = song.durationSec,
            localPath = File(context.filesDir, "downloads/${song.videoId}.mp4").absolutePath,
            thumbnailUrl = song.thumbnailUrl,
            fileSize = 0L // To be updated if needed
        )
        dao.insert(entity)
    }

    override suspend fun removeDownload(videoId: String) {
        downloadManager.removeDownload(videoId)
        dao.delete(videoId)
        val file = File(context.filesDir, "downloads/$videoId.mp4")
        if (file.exists()) {
            file.delete()
        }
    }

    override suspend fun clearAll() {
        downloadManager.removeAllDownloads()
        dao.deleteAll()
        val dir = File(context.filesDir, "downloads")
        if (dir.exists() && dir.isDirectory) {
            dir.deleteRecursively()
        }
    }
}
