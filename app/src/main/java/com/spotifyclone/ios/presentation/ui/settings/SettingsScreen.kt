package com.spotifyclone.ios.presentation.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel
) {
    val theme by viewModel.theme.collectAsState()
    val streamQuality by viewModel.streamQuality.collectAsState()
    val downloadQuality by viewModel.downloadQuality.collectAsState()
    val invidiousInstance by viewModel.invidiousInstance.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(top = 64.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))

        SettingsSection(title = "General") {
            SettingsOptionRow(
                label = "Theme",
                value = theme,
                options = listOf("System", "Light", "Dark"),
                onValueChange = { viewModel.setTheme(it) },
                isLast = true
            )
        }

        SettingsSection(title = "Playback") {
            SettingsOptionRow(
                label = "Stream Quality",
                value = streamQuality,
                options = listOf("Low", "Auto", "High"),
                onValueChange = { viewModel.setStreamQuality(it) },
                isLast = true
            )
        }
        SettingsSection(title = "Downloads") {
            SettingsOptionRow(
                label = "Download Quality",
                value = downloadQuality,
                options = listOf("Low", "High"),
                onValueChange = { viewModel.setDownloadQuality(it) },
                isLast = true
            )
        }

        SettingsSection(title = "Server") {
            SettingsOptionRow(
                label = "Invidious Instance",
                value = invidiousInstance,
                options = listOf("https://invidious.snopyta.org/", "https://yewtu.be/"),
                onValueChange = { viewModel.setInvidiousInstance(it) },
                isLast = true
            )
        }
        
        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun SettingsSection(title: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSecondary,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surface)
        ) {
            content()
        }
    }
}

@Composable
fun SettingsOptionRow(
    label: String,
    value: String,
    options: List<String>,
    onValueChange: (String) -> Unit,
    isLast: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val nextIndex = (options.indexOf(value) + 1) % options.size
                onValueChange(options[nextIndex])
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Normal),
                color = MaterialTheme.colorScheme.onSecondary
            )
        }
    }
    if (!isLast) {
        Divider(
            modifier = Modifier.padding(start = 16.dp),
            color = MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.2f),
            thickness = 0.5.dp
        )
    }
}
