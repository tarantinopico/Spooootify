package com.spotifyclone.ios.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val theme: Flow<String>
    val streamQuality: Flow<String>
    val downloadQuality: Flow<String>
    val invidiousInstance: Flow<String>

    suspend fun setTheme(theme: String)
    suspend fun setStreamQuality(quality: String)
    suspend fun setDownloadQuality(quality: String)
    suspend fun setInvidiousInstance(instance: String)
}
