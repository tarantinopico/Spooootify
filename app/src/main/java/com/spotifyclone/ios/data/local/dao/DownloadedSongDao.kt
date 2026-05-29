package com.spotifyclone.ios.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.spotifyclone.ios.data.local.entity.DownloadedSongEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DownloadedSongDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(song: DownloadedSongEntity)

    @Query("DELETE FROM downloaded_songs WHERE videoId = :videoId")
    suspend fun delete(videoId: String)

    @Query("SELECT * FROM downloaded_songs")
    fun getAll(): Flow<List<DownloadedSongEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM downloaded_songs WHERE videoId = :videoId LIMIT 1)")
    fun isDownloaded(videoId: String): Flow<Boolean>

    @Query("DELETE FROM downloaded_songs")
    suspend fun deleteAll()
}
