package com.spotifyclone.ios.domain.usecase

import com.spotifyclone.ios.domain.model.Resource
import com.spotifyclone.ios.domain.repository.MusicRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetStreamUrlUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(videoId: String): Resource<String> = withContext(Dispatchers.IO) {
        repository.getStreamUrl(videoId)
    }
}
