package com.codethislab.penaltikicks

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.codethislab.penaltikicks.ui.theme.FieldBackground
import com.codethislab.penaltikicks.ui.theme.GoalBackground
import com.codethislab.penaltikicks.ui.theme.GoalNet

@Composable
fun GameField() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        // Draw the field background
        drawRect(FieldBackground)
        
        // Draw the goal
        drawGoal()
    }
}

fun DrawScope.drawGoal() {
    // Goal dimensions
    val goalWidth = 200f
    val goalHeight = 100f
    val goalTopLeft = Offset(
        x = (size.width - goalWidth) / 2,
        y = 50f // Positioned at the top of the field
    )
    
    // Draw goal background
    drawRect(
        color = GoalBackground,
        topLeft = goalTopLeft,
        size = androidx.compose.ui.geometry.Size(goalWidth, goalHeight)
    )
    
    // Draw goal net (simplified)
    val netSpacing = 20f
    for (i in 0..(goalWidth / netSpacing).toInt()) {
        drawLine(
            color = GoalNet,
            start = Offset(goalTopLeft.x + i * netSpacing, goalTopLeft.y),
            end = Offset(goalTopLeft.x + i * netSpacing, goalTopLeft.y + goalHeight),
            strokeWidth = 2f
        )
    }
    
    for (i in 0..(goalHeight / netSpacing).toInt()) {
        drawLine(
            color = GoalNet,
            start = Offset(goalTopLeft.x, goalTopLeft.y + i * netSpacing),
            end = Offset(goalTopLeft.x + goalWidth, goalTopLeft.y + i * netSpacing),
            strokeWidth = 2f
        )
    }
}