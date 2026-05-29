package com.spotifyclone.ios.domain.usecase

import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.repository.DownloadRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetDownloadsUseCase @Inject constructor(
    private val repository: DownloadRepository
) {
    operator fun invoke(): Flow<List<Song>> {
        return repository.downloadedSongs
    }
}
