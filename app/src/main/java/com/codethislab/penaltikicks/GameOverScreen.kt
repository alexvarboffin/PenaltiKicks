package com.codethislab.penaltikicks

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GameOverScreen(
    score: Int,
    onRestartClick: () -> Unit,
    onMenuClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Game Over", modifier = Modifier.padding(16.dp))
        Text("Final Score: $score", modifier = Modifier.padding(16.dp))
        
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = onRestartClick) {
                Text("Restart")
            }
            Button(onClick = onMenuClick) {
                Text("Main Menu")
            }
        }
    }
}