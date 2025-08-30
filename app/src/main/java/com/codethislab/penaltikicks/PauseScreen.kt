package com.codethislab.penaltikicks

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PauseScreen(
    onResumeClick: () -> Unit,
    onRestartClick: () -> Unit,
    onMenuClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Game Paused", modifier = Modifier.padding(16.dp))
        
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = onResumeClick) {
                Text("Resume")
            }
            Button(onClick = onRestartClick) {
                Text("Restart")
            }
            Button(onClick = onMenuClick) {
                Text("Main Menu")
            }
        }
    }
}