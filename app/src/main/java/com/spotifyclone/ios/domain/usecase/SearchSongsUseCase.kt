package com.spotifyclone.ios.domain.usecase

import com.spotifyclone.ios.domain.model.Resource
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.repository.MusicRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SearchSongsUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(query: String): Resource<List<Song>> = withContext(Dispatchers.IO) {
        repository.searchSongs(query)
    }
}
