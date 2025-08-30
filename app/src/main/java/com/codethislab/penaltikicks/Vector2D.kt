package com.codethislab.penaltikicks

data class Vector2D(val x: Float, val y: Float) {
    operator fun plus(other: Vector2D): Vector2D = Vector2D(x + other.x, y + other.y)
    operator fun minus(other: Vector2D): Vector2D = Vector2D(x - other.x, y - other.y)
    operator fun times(scalar: Float): Vector2D = Vector2D(x * scalar, y * scalar)
    operator fun div(scalar: Float): Vector2D = Vector2D(x / scalar, y / scalar)
    
    fun magnitude(): Float = kotlin.math.sqrt(x * x + y * y)
    fun normalize(): Vector2D {
        val mag = magnitude()
        return if (mag > 0) this / mag else Vector2D(0f, 0f)
    }
    
    fun dot(other: Vector2D): Float = x * other.x + y * other.y
}