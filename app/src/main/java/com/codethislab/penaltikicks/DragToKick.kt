package com.codethislab.penaltikicks

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput

@Composable
fun DragToKick(
    onKick: (Vector2D) -> Unit
) {
    var dragStart by remember { mutableStateOf(Offset.Zero) }
    var dragEnd by remember { mutableStateOf(Offset.Zero) }
    
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset ->
                        dragStart = offset
                    },
                    onDragEnd = {
                        dragEnd = dragStart
                        // Calculate kick force based on drag distance and direction
                        val deltaX = dragEnd.x - dragStart.x
                        val deltaY = dragEnd.y - dragStart.y
                        val force = Vector2D(deltaX * 0.1f, deltaY * 0.1f)
                        onKick(force)
                    },
                    onDrag = { change, dragAmount ->
                        dragEnd = change.position
                    }
                )
            }
    ) {
        // Visualize the drag gesture
        if (dragStart != Offset.Zero && dragEnd != Offset.Zero) {
            drawLine(
                color = Color.White,
                start = dragStart,
                end = dragEnd,
                strokeWidth = 4f
            )
        }
    }
}