package com.example.penaltikicks

import androidx.compose.runtime.Composable

@Composable
fun MenuScreen(onPlayClick: () -> Unit, onHelpClick: () -> Unit, onCreditsClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = onPlayClick) {
                Text("Play")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onHelpClick) {
                Text("Help")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onCreditsClick) {
                Text("Credits")
            }
        }
    }
}
