package com.spotifyclone.ios.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SearchResponse(
    val title: String? = null,
    val videoId: String? = null,
    val author: String? = null,
    val lengthSeconds: Long? = null,
    val videoThumbnails: List<Thumbnail>? = null
)

@JsonClass(generateAdapter = true)
data class Thumbnail(
    val quality: String,
    val url: String,
    val width: Int,
    val height: Int
)

@JsonClass(generateAdapter = true)
data class VideoDetailsResponse(
    val title: String,
    val videoId: String,
    val author: String,
    val lengthSeconds: Long,
    val formatStreams: List<Format>? = null,
    val adaptiveFormats: List<Format>? = null
)

@JsonClass(generateAdapter = true)
data class Format(
    val url: String,
    val itag: String,
    val type: String,
    val bitrate: String? = null,
    val audioQuality: String? = null
)
