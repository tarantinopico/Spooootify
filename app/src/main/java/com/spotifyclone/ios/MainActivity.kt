package com.spotifyclone.ios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.spotifyclone.ios.presentation.ui.ViewModelFactory
import androidx.navigation.compose.rememberNavController
import com.spotifyclone.ios.presentation.components.BottomPlayerBar
import com.spotifyclone.ios.presentation.components.IOSTabBar
import com.spotifyclone.ios.presentation.navigation.NavGraph
import com.spotifyclone.ios.presentation.theme.IOSTheme
import com.spotifyclone.ios.presentation.ui.player.PlayerScreen
import com.spotifyclone.ios.presentation.ui.player.PlayerViewModel

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IOSTheme {
                val appContainer = (application as SpotifyCloneApp).container
                val factory = ViewModelFactory(appContainer)
                
                val navController = rememberNavController()
                val playerViewModel: PlayerViewModel = viewModel(factory = factory)
                val currentSong by playerViewModel.currentSong.collectAsState()
                val isPlaying by playerViewModel.isPlaying.collectAsState()
                
                var showPlayer by remember { mutableStateOf(false) }

                Scaffold(
                    bottomBar = { IOSTabBar(navController = navController) },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(modifier = Modifier.fillMaxSize()) {
                        NavGraph(
                            navController = navController,
                            factory = factory,
                            onSongClick = { song -> 
                                playerViewModel.play(song)
                                showPlayer = true
                            }
                        )

                        // Bottom Player Bar
                        if (currentSong != null && !showPlayer) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(bottom = innerPadding.calculateBottomPadding())
                            ) {
                                BottomPlayerBar(
                                    song = currentSong,
                                    isPlaying = isPlaying,
                                    onPlayPause = { playerViewModel.togglePlayPause() },
                                    onClick = { showPlayer = true }
                                )
                            }
                        }
                    }

                    // Full Screen Player Overlay (Half Sheet / Full Sheet)
                    AnimatedVisibility(
                        visible = showPlayer,
                        enter = slideInVertically(initialOffsetY = { it }),
                        exit = slideOutVertically(targetOffsetY = { it })
                    ) {
                        PlayerScreen(
                            viewModel = playerViewModel,
                            onClose = { showPlayer = false }
                        )
                    }
                }
            }
        }
    }
}
