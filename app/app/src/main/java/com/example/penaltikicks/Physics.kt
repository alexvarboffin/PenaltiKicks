package com.example.penaltikicks

object Physics {
    fun update(ball: Ball, goalKeeper: GoalKeeper, game: Game) {
        ball.update()
        checkCollisions(ball, goalKeeper, game)
    }

    private fun checkCollisions(ball: Ball, goalKeeper: GoalKeeper, game: Game) {
        // Collision detection logic here
    }
}
