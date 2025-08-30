package com.example.penaltikicks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.penaltikicks.game.AssetLoader
import com.example.penaltikicks.game.Audio
import com.example.penaltikicks.ui.theme.PenaltiKicksTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PenaltiKicksTheme {
                var isLoading by remember { mutableStateOf(true) }
                val context = LocalContext.current

                LaunchedEffect(Unit) {
                    launch {
                        AssetLoader.loadAndCacheAssets(context)
                        Audio.initialize(context)
                        isLoading = false
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (isLoading) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    } else {
                        App()
                    }
                }
            }
        }
    }

    override fun onStop() {
        super.onStop()
        Audio.pauseMusic() // Pause music when the app is not visible
    }

    override fun onDestroy() {
        super.onDestroy()
        Audio.release() // Release all audio resources
    }
}
