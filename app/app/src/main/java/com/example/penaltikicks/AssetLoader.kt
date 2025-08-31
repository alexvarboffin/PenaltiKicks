package com.example.penaltikicks

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource

object AssetLoader {
    @Composable
    fun getBallSprite(): Painter = painterResource(id = R.drawable.ball)

    @Composable
    fun getBallShadowSprite(): Painter = painterResource(id = R.drawable.ball_shadow)

    @Composable
    fun getGoalkeeperIdleSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Assuming gk_idle sprites are named gk_idle_0, gk_idle_1, etc.
        // Need to verify actual naming convention from html5/sprites/gk_idle
        // For now, just a placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveRightSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveLeftSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveCenterDownSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveCenterUpSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveDownLeftSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveDownRightSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveCenterSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveSideLeftSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveSideRightSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveSideUpLeftSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveSideUpRightSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveSideLowLeftSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveSideLowRightSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveUpLeftSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalkeeperSaveUpRightSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getPlayerSprites(): List<Painter> {
        val sprites = mutableListOf<Painter>()
        // Placeholder
        return sprites
    }

    @Composable
    fun getGoalSprite(): Painter = painterResource(id = R.drawable.goal)

    @Composable
    fun getFieldBackgroundSprite(): Painter = painterResource(id = R.drawable.bg_game)

    @Composable
    fun getMenuBackgroundSprite(): Painter = painterResource(id = R.drawable.bg_menu)

    @Composable
    fun getStartBallSprite(): Painter = painterResource(id = R.drawable.start_ball)

    @Composable
    fun getHandTouchSprite(): Painter = painterResource(id = R.drawable.hand_touch)

    @Composable
    fun getCursorSprite(): Painter = painterResource(id = R.drawable.cursor)

    @Composable
    fun getShotLeftSprite(): Painter = painterResource(id = R.drawable.shot_left)

    @Composable
    fun getPlayButtonSprite(): Painter = painterResource(id = R.drawable.but_play)

    @Composable
    fun getExitButtonSprite(): Painter = painterResource(id = R.drawable.but_exit)

    @Composable
    fun getPauseButtonSprite(): Painter = painterResource(id = R.drawable.but_pause)

    @Composable
    fun getContinueButtonSprite(): Painter = painterResource(id = R.drawable.but_continue)

    @Composable
    fun getRestartButtonSprite(): Painter = painterResource(id = R.drawable.but_restart)

    @Composable
    fun getHomeButtonSprite(): Painter = painterResource(id = R.drawable.but_home)

    @Composable
    fun getInfoButtonSprite(): Painter = painterResource(id = R.drawable.but_info)

    @Composable
    fun getAudioIconSprite(): Painter = painterResource(id = R.drawable.audio_icon)

    @Composable
    fun getFullscreenButtonSprite(): Painter = painterResource(id = R.drawable.but_fullscreen)

    @Composable
    fun getYesButtonSprite(): Painter = painterResource(id = R.drawable.but_yes)

    @Composable
    fun getNoButtonSprite(): Painter = painterResource(id = R.drawable.but_no)

    @Composable
    fun getArrowLeftSprite(): Painter = painterResource(id = R.drawable.arrow_left)

    @Composable
    fun getArrowRightSprite(): Painter = painterResource(id = R.drawable.arrow_right)

    @Composable
    fun getMessageBoxSprite(): Painter = painterResource(id = R.drawable.msg_box)

    @Composable
    fun getProgressBarSprite(): Painter = painterResource(id = R.drawable.progress_bar)

    @Composable
    fun getLogoSprite(): Painter = painterResource(id = R.drawable.logo_ctl)
}
