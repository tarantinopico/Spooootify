package com.spotifyclone.ios.domain.model

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val videoId: String,
    val durationSec: Long,
    val thumbnailUrl: String,
    val streamUrl: String? = null
)
