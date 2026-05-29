package com.spotifyclone.ios.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.spotifyclone.ios.data.local.dao.DownloadedSongDao
import com.spotifyclone.ios.data.local.entity.DownloadedSongEntity

@Database(entities = [DownloadedSongEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract val downloadedSongDao: DownloadedSongDao
}
