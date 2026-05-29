package com.spotifyclone.ios.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "downloaded_songs")
data class DownloadedSongEntity(
    @PrimaryKey val videoId: String,
    val title: String,
    val artist: String,
    val durationSec: Long,
    val localPath: String,
    val thumbnailUrl: String,
    val fileSize: Long
)
