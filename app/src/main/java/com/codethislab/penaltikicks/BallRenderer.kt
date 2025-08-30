package com.codethislab.penaltikicks

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.codethislab.penaltikicks.ui.theme.BallColor

@Composable
fun Ball(ball: Ball) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawBall(ball)
    }
}

fun DrawScope.drawBall(ball: Ball) {
    drawCircle(
        color = BallColor,
        radius = ball.radius,
        center = Offset(ball.position.x, ball.position.y)
    )
}