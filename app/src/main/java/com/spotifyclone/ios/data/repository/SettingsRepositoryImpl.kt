package com.spotifyclone.ios.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.spotifyclone.ios.domain.repository.SettingsRepository
import com.spotifyclone.ios.util.Constants.DEFAULT_INVIDIOUS_INSTANCE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : SettingsRepository {

    private object Keys {
        val THEME = stringPreferencesKey("theme")
        val STREAM_QUALITY = stringPreferencesKey("stream_quality")
        val DOWNLOAD_QUALITY = stringPreferencesKey("download_quality")
        val INVIDIOUS_INSTANCE = stringPreferencesKey("invidious_instance")
    }

    override val theme: Flow<String> = dataStore.data.map { it[Keys.THEME] ?: "System" }
    override val streamQuality: Flow<String> = dataStore.data.map { it[Keys.STREAM_QUALITY] ?: "Auto" }
    override val downloadQuality: Flow<String> = dataStore.data.map { it[Keys.DOWNLOAD_QUALITY] ?: "High" }
    override val invidiousInstance: Flow<String> = dataStore.data.map { it[Keys.INVIDIOUS_INSTANCE] ?: DEFAULT_INVIDIOUS_INSTANCE }

    override suspend fun setTheme(theme: String) { dataStore.edit { it[Keys.THEME] = theme } }
    override suspend fun setStreamQuality(quality: String) { dataStore.edit { it[Keys.STREAM_QUALITY] = quality } }
    override suspend fun setDownloadQuality(quality: String) { dataStore.edit { it[Keys.DOWNLOAD_QUALITY] = quality } }
    override suspend fun setInvidiousInstance(instance: String) { dataStore.edit { it[Keys.INVIDIOUS_INSTANCE] = instance } }
}
