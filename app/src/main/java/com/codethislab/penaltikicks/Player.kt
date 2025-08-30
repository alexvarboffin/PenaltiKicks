package com.codethislab.penaltikicks

data class Player(
    var position: Vector2D = Vector2D(GameConstants.FIELD_WIDTH / 2, GameConstants.FIELD_HEIGHT - 150),
    var currentFrame: Int = 0,
    var isAnimating: Boolean = false
) {
    fun update() {
        if (isAnimating) {
            // Update animation frame
            currentFrame++
            
            // Reset animation when it reaches the end (31 frames)
            if (currentFrame >= 31) {
                currentFrame = 0
                isAnimating = false
            }
        }
    }
    
    fun kick() {
        currentFrame = 0
        isAnimating = true
    }
}