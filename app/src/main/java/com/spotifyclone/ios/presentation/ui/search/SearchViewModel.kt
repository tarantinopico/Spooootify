package com.spotifyclone.ios.presentation.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spotifyclone.ios.domain.model.Resource
import com.spotifyclone.ios.domain.model.Song
import com.spotifyclone.ios.domain.usecase.SearchSongsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class SearchViewModel constructor(
    private val searchSongsUseCase: SearchSongsUseCase
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _searchResults = MutableStateFlow<List<Song>>(emptyList())
    val searchResults: StateFlow<List<Song>> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun updateQuery(newQuery: String) {
        _query.value = newQuery
    }

    fun search() {
        val currentQuery = _query.value
        if (currentQuery.isBlank()) return
        
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            when (val result = searchSongsUseCase(currentQuery)) {
                is Resource.Success -> {
                    _searchResults.value = result.data
                }
                is Resource.Error -> {
                    _error.value = result.message
                }
                else -> {}
            }
            _isLoading.value = false
        }
    }
}
