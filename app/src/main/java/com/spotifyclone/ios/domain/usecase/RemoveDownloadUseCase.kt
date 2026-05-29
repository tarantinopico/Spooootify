package com.spotifyclone.ios.domain.usecase

import com.spotifyclone.ios.domain.repository.DownloadRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RemoveDownloadUseCase @Inject constructor(
    private val repository: DownloadRepository
) {
    suspend operator fun invoke(videoId: String) = withContext(Dispatchers.IO) {
        repository.removeDownload(videoId)
    }
}
