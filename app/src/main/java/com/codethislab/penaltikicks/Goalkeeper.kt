package com.codethislab.penaltikicks

data class Goalkeeper(
    var position: Vector2D = Vector2D(GameConstants.FIELD_WIDTH / 2, 100f),
    var state: GoalkeeperState = GoalkeeperState.IDLE,
    var currentFrame: Int = 0,
    var isAnimating: Boolean = false
) {
    fun update() {
        if (isAnimating) {
            // Update animation frame
            currentFrame++
            
            // Reset animation when it reaches the end
            val frameCount = when (state) {
                GoalkeeperState.IDLE -> 24
                GoalkeeperState.SAVE_RIGHT -> 34
                GoalkeeperState.SAVE_LEFT -> 34
                GoalkeeperState.SAVE_CENTER_DOWN -> 51
                GoalkeeperState.SAVE_CENTER_UP -> 25
                GoalkeeperState.SAVE_DOWN_LEFT -> 34
                GoalkeeperState.SAVE_DOWN_RIGHT -> 34
                GoalkeeperState.SAVE_CENTER -> 25
                GoalkeeperState.SAVE_SIDE_LEFT -> 30
                GoalkeeperState.SAVE_SIDE_RIGHT -> 30
                GoalkeeperState.SAVE_SIDE_UP_LEFT -> 30
                GoalkeeperState.SAVE_SIDE_UP_RIGHT -> 30
                GoalkeeperState.SAVE_SIDE_LOW_LEFT -> 51
                GoalkeeperState.SAVE_SIDE_LOW_RIGHT -> 51
                GoalkeeperState.SAVE_UP_LEFT -> 36
                GoalkeeperState.SAVE_UP_RIGHT -> 36
            }
            
            if (currentFrame >= frameCount) {
                currentFrame = 0
                isAnimating = false
                state = GoalkeeperState.IDLE
            }
        }
    }
    
    fun save(saveType: GoalkeeperState) {
        state = saveType
        currentFrame = 0
        isAnimating = true
    }
}