package com.spotifyclone.ios.domain.model

sealed class DownloadStatus {
    object NotDownloaded : DownloadStatus()
    object Downloading : DownloadStatus()
    object Downloaded : DownloadStatus()
}
