package com.spotifyclone.ios.presentation.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spotifyclone.ios.domain.usecase.UpdateSettingsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class SettingsViewModel constructor(
    private val updateSettingsUseCase: UpdateSettingsUseCase
) : ViewModel() {

    val theme = updateSettingsUseCase.theme.stateIn(viewModelScope, SharingStarted.Lazily, "System")
    val streamQuality = updateSettingsUseCase.streamQuality.stateIn(viewModelScope, SharingStarted.Lazily, "Auto")
    val downloadQuality = updateSettingsUseCase.downloadQuality.stateIn(viewModelScope, SharingStarted.Lazily, "High")
    val invidiousInstance = updateSettingsUseCase.invidiousInstance.stateIn(viewModelScope, SharingStarted.Lazily, "https://invidious.snopyta.org/")

    fun setTheme(theme: String) = viewModelScope.launch { updateSettingsUseCase.setTheme(theme) }
    fun setStreamQuality(quality: String) = viewModelScope.launch { updateSettingsUseCase.setStreamQuality(quality) }
    fun setDownloadQuality(quality: String) = viewModelScope.launch { updateSettingsUseCase.setDownloadQuality(quality) }
    fun setInvidiousInstance(instance: String) = viewModelScope.launch { updateSettingsUseCase.setInvidiousInstance(instance) }
}
