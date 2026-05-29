package com.spotifyclone.ios.di

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.media3.database.StandaloneDatabaseProvider
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.datasource.cache.NoOpCacheEvictor
import androidx.media3.datasource.cache.SimpleCache
import androidx.media3.exoplayer.offline.DownloadManager
import androidx.room.Room
import com.spotifyclone.ios.data.local.AppDatabase
import com.spotifyclone.ios.data.remote.api.InvidiousApi
import com.spotifyclone.ios.data.repository.DownloadRepositoryImpl
import com.spotifyclone.ios.data.repository.MusicRepositoryImpl
import com.spotifyclone.ios.data.repository.SettingsRepositoryImpl
import com.spotifyclone.ios.domain.repository.DownloadRepository
import com.spotifyclone.ios.domain.repository.MusicRepository
import com.spotifyclone.ios.domain.repository.SettingsRepository
import com.spotifyclone.ios.domain.usecase.*
import com.spotifyclone.ios.service.MusicServiceConnection
import com.spotifyclone.ios.util.Constants.DATABASE_NAME
import com.spotifyclone.ios.util.Constants.PREFERENCES_NAME
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.io.File
import java.util.concurrent.Executors

class AppContainer(private val context: Context) {
    private val dataStore = PreferenceDataStoreFactory.create(
        produceFile = { context.preferencesDataStoreFile(PREFERENCES_NAME) }
    )

    val settingsRepository: SettingsRepository by lazy {
        SettingsRepositoryImpl(dataStore)
    }

    private val okHttpClient: OkHttpClient by lazy {
        val dynamicHostInterceptor = Interceptor { chain ->
            var request = chain.request()
            val instance = runBlocking { settingsRepository.invidiousInstance.first() }
            val parsedUrl = instance.toHttpUrlOrNull()
            if (parsedUrl != null) {
                val newUrl = request.url.newBuilder()
                    .scheme(parsedUrl.scheme)
                    .host(parsedUrl.host)
                    .port(parsedUrl.port)
                    .build()
                request = request.newBuilder().url(newUrl).build()
            }
            chain.proceed(request)
        }
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }
        OkHttpClient.Builder()
            .addInterceptor(dynamicHostInterceptor)
            .addInterceptor(logging)
            .build()
    }

    private val invidiousApi: InvidiousApi by lazy {
        val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
        Retrofit.Builder()
            .baseUrl("https://invidious.snopyta.org/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(InvidiousApi::class.java)
    }

    val musicRepository: MusicRepository by lazy {
        MusicRepositoryImpl(invidiousApi, settingsRepository)
    }

    private val database: AppDatabase by lazy {
        Room.databaseBuilder(context, AppDatabase::class.java, DATABASE_NAME).build()
    }

    val downloadManager: DownloadManager by lazy {
        val downloadContentDirectory = File(context.filesDir, "downloads")
        val databaseProvider = StandaloneDatabaseProvider(context)
        val cache = SimpleCache(downloadContentDirectory, NoOpCacheEvictor(), databaseProvider)
        DownloadManager(context, databaseProvider, cache, DefaultHttpDataSource.Factory(), Executors.newFixedThreadPool(2))
    }

    val downloadRepository: DownloadRepository by lazy {
        DownloadRepositoryImpl(context, downloadManager, database.downloadedSongDao)
    }

    val musicServiceConnection: MusicServiceConnection by lazy {
        MusicServiceConnection(context)
    }

    // UseCases
    val searchSongsUseCase get() = SearchSongsUseCase(musicRepository)
    val getStreamUrlUseCase get() = GetStreamUrlUseCase(musicRepository)
    val addToDownloadsUseCase get() = AddToDownloadsUseCase(downloadRepository)
    val removeDownloadUseCase get() = RemoveDownloadUseCase(downloadRepository)
    val getDownloadsUseCase get() = GetDownloadsUseCase(downloadRepository)
    val observeDownloadStatusUseCase get() = ObserveDownloadStatusUseCase(downloadRepository)
    val updateSettingsUseCase get() = UpdateSettingsUseCase(settingsRepository)
}
