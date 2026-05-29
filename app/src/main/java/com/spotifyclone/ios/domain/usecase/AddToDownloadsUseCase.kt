package com.spotifyclone.ios.domain.usecase

import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.repository.DownloadRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AddToDownloadsUseCase @Inject constructor(
    private val repository: DownloadRepository
) {
    suspend operator fun invoke(song: Song, url: String) = withContext(Dispatchers.IO) {
        repository.addDownload(song, url)
    }
}
