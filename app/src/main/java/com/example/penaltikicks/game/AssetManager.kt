package com.example.penaltikicks.game

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

object AssetManager {

    private val imageMap = mutableMapOf<String, ImageBitmap>()
    private val animationMap = mutableMapOf<String, List<ImageBitmap>>()
    private var fontMap: FontFamily? = null

    private val imageResourceNameMap = mapOf(
        "200x200.jpg" to "s_200x200",
        "arrow_left.png" to "arrow_left",
        "arrow_right.png" to "arrow_right",
        "audio_icon.png" to "audio_icon",
        "ball.png" to "ball",
        "ball_shadow.png" to "ball_shadow",
        "bg_game.jpg" to "bg_game",
        "bg_menu.jpg" to "bg_menu",
        "but_continue.png" to "but_continue",
        "but_exit.png" to "but_exit",
        "but_fullscreen.png" to "but_fullscreen",
        "but_home.png" to "but_home",
        "but_info.png" to "but_info",
        "but_level.png" to "but_level",
        "but_no.png" to "but_no",
        "but_pause.png" to "but_pause",
        "but_play.png" to "but_play",
        "but_restart.png" to "but_restart",
        "but_yes.png" to "but_yes",
        "cursor.png" to "cursor",
        "goal.png" to "goal",
        "hand_touch.png" to "hand_touch",
        "logo_ctl.png" to "logo_ctl",
        "msg_box.png" to "msg_box",
        "progress_bar.png" to "progress_bar",
        "shot_left.png" to "shot_left",
        "start_ball.png" to "start_ball"
    )

    private val animationResourceNameMap = mapOf(
        "gk_idle" to (0..18).map { "gk_idle_$it" },
        "gk_save_center" to (0..14).map { "gk_save_center_$it" },
        "gk_save_down_left" to (0..14).map { "gk_save_down_left_$it" },
        "gk_save_down_right" to (0..14).map { "gk_save_down_right_$it" },
        "gk_save_left" to (0..14).map { "gk_save_left_$it" },
        "gk_save_right" to (0..14).map { "gk_save_right_$it" }
    )

    @Composable
    fun LoadAssets(context: Context) {
        val resources = context.resources
        val packageName = context.packageName

        if (imageMap.isEmpty()) {
            imageResourceNameMap.forEach { (originalName, resName) ->
                val resId = resources.getIdentifier(resName, "drawable", packageName)
                if (resId != 0) {
                    imageMap[originalName] = ImageBitmap.imageResource(id = resId)
                }
            }
        }
        if (animationMap.isEmpty()) {
            animationResourceNameMap.forEach { (animName, frameNames) ->
                animationMap[animName] = frameNames.mapNotNull {
                    val resId = resources.getIdentifier(it, "drawable", packageName)
                    if (resId != 0) ImageBitmap.imageResource(id = resId) else null
                }
            }
        }
        if (fontMap == null) {
            val fontId = resources.getIdentifier("trade_gothic_bold", "font", packageName)
            if (fontId != 0) {
                fontMap = FontFamily(Font(fontId, FontWeight.Bold))
            }
        }
    }

    fun getImage(name: String): ImageBitmap {
        return imageMap[name] ?: throw IllegalArgumentException("Image not found: $name. Available: ${imageMap.keys}")
    }

    fun getAnimation(name: String): List<ImageBitmap> {
        return animationMap[name] ?: throw IllegalArgumentException("Animation not found: $name. Available: ${animationMap.keys}")
    }

    fun getFontFamily(): FontFamily {
        return fontMap ?: throw IllegalStateException("Fonts not loaded")
    }
}