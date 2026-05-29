package com.spotifyclone.ios.domain.usecase

import com.spotifyclone.ios.domain.repository.DownloadRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveDownloadStatusUseCase @Inject constructor(
    private val repository: DownloadRepository
) {
    operator fun invoke(videoId: String): Flow<Boolean> {
        return repository.isDownloaded(videoId)
    }
}
