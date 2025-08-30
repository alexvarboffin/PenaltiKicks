package com.codethislab.penaltikicks

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GameScreen(
    score: Int,
    attempts: Int,
    maxAttempts: Int,
    onPauseClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Score and attempts display
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Score: $score")
            Text("Attempts: $attempts/$maxAttempts")
        }
        
        // Pause button
        Button(
            onClick = onPauseClick,
            modifier = Modifier
                .align(Alignment.End)
                .padding(16.dp)
        ) {
            Text("Pause")
        }
        
        // Game field and elements would go here
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Game Field")
        }
    }
}