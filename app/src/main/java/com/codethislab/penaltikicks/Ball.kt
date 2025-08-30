package com.codethislab.penaltikicks

data class Ball(
    var position: Vector2D = Vector2D(0f, 0f),
    var velocity: Vector2D = Vector2D(0f, 0f),
    var acceleration: Vector2D = Vector2D(0f, 0f),
    val radius: Float = GameConstants.BALL_RADIUS,
    var isMoving: Boolean = false
) {
    fun update(deltaTime: Float) {
        if (!isMoving) return
        
        // Update velocity with acceleration
        velocity += acceleration * deltaTime
        
        // Update position with velocity
        position += velocity * deltaTime
        
        // Apply drag to slow down the ball
        velocity *= 0.98f
        
        // Stop the ball if velocity is very small
        if (velocity.magnitude() < 0.1f) {
            velocity = Vector2D(0f, 0f)
            isMoving = false
        }
    }
    
    fun kick(force: Vector2D) {
        velocity = force
        isMoving = true
    }
    
    fun reset() {
        position = Vector2D(GameConstants.FIELD_WIDTH / 2, GameConstants.FIELD_HEIGHT - 100)
        velocity = Vector2D(0f, 0f)
        acceleration = Vector2D(0f, 0f)
        isMoving = false
    }
}