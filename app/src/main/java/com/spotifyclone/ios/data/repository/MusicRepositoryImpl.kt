package com.spotifyclone.ios.data.repository

import com.spotifyclone.ios.data.remote.api.InvidiousApi
import com.spotifyclone.ios.domain.model.Resource
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.repository.MusicRepository
import com.spotifyclone.ios.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class MusicRepositoryImpl @Inject constructor(
    private val api: InvidiousApi,
    private val settingsRepository: SettingsRepository
) : MusicRepository {

    override suspend fun searchSongs(query: String): Resource<List<Song>> {
        return try {
            val response = api.searchVideos(query)
            val songs = response.mapNotNull { dto ->
                if (dto.videoId == null || dto.title == null) return@mapNotNull null
                Song(
                    id = dto.videoId,
                    title = dto.title,
                    artist = dto.author ?: "Unknown",
                    videoId = dto.videoId,
                    durationSec = dto.lengthSeconds ?: 0L,
                    thumbnailUrl = dto.videoThumbnails?.firstOrNull()?.url ?: ""
                )
            }
            Resource.Success(songs)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "An error occurred during search")
        }
    }

    override suspend fun getStreamUrl(videoId: String): Resource<String> {
        return try {
            val response = api.getVideoDetails(videoId)
            val quality = settingsRepository.streamQuality.first()
            
            val allFormats = (response.formatStreams.orEmpty() + response.adaptiveFormats.orEmpty())
                .filter { (it.type?.contains("audio/mp4") == true) || (it.type?.contains("audio/webm") == true) }
            
            if (allFormats.isEmpty()) {
                return Resource.Error("No audio format found")
            }
            
            val sortedFormats = allFormats.sortedByDescending { it.bitrate?.toIntOrNull() ?: 0 }
            
            val selectedFormat = when (quality.lowercase()) {
                "low" -> sortedFormats.last()
                "high" -> sortedFormats.first()
                else -> sortedFormats.first() // auto
            }
            
            Resource.Success(selectedFormat.url)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Failed to get stream url")
        }
    }
}
