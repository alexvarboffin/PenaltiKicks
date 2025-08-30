package com.example.penaltikicks.utils

import androidx.compose.ui.geometry.Dimension
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

/**
 * A utility function to draw an ImageBitmap filling the destination size,
 * mimicking ContentScale.Crop.
 */
fun DrawScope.drawImage(image: ImageBitmap, dstSize: Size) {
    val imageSize = Size(image.width.toFloat(), image.height.toFloat())
    val scale = calculateScale(imageSize, dstSize)

    val scaledImageSize = imageSize * scale
    val topLeft = (dstSize - scaledImageSize) / 2f

    drawImage(
        image = image,
        dstOffset = IntOffset(topLeft.width.toInt(), topLeft.height.toInt()),
        dstSize = IntSize(scaledImageSize.width.toInt(), scaledImageSize.height.toInt())
    )
}

private fun calculateScale(sourceSize: Size, destinationSize: Size): Float {
    val widthScale = destinationSize.width / sourceSize.width
    val heightScale = destinationSize.height / sourceSize.height
    return maxOf(widthScale, heightScale)
}

// Operator helpers for Size
operator fun Size.times(operand: Float): Size = Size(width * operand, height * operand)
operator fun Size.minus(operand: Size): Size = Size(width - operand.width, height - operand.height)
operator fun Size.div(operand: Float): Size = Size(width / operand, height / operand)
