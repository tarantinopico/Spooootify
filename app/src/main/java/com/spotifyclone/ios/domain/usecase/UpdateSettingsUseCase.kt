package com.spotifyclone.ios.domain.usecase

import com.spotifyclone.ios.domain.repository.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UpdateSettingsUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    val theme: Flow<String> = repository.theme
    val streamQuality: Flow<String> = repository.streamQuality
    val downloadQuality: Flow<String> = repository.downloadQuality
    val invidiousInstance: Flow<String> = repository.invidiousInstance

    suspend fun setTheme(theme: String) = withContext(Dispatchers.IO) { repository.setTheme(theme) }
    suspend fun setStreamQuality(quality: String) = withContext(Dispatchers.IO) { repository.setStreamQuality(quality) }
    suspend fun setDownloadQuality(quality: String) = withContext(Dispatchers.IO) { repository.setDownloadQuality(quality) }
    suspend fun setInvidiousInstance(instance: String) = withContext(Dispatchers.IO) { repository.setInvidiousInstance(instance) }
}
