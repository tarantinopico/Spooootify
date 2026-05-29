package com.spotifyclone.ios.domain.repository

import com.spotifyclone.ios.domain.model.Resource
import com.spotifyclone.ios.domain.model.Song

interface MusicRepository {
    suspend fun searchSongs(query: String): Resource<List<Song>>
    suspend fun getStreamUrl(videoId: String): Resource<String>
}
