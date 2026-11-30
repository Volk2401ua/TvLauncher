package com.example.tvlauncher

import android.content.Context
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable

object UiHelpers {

    // Цвета акцентов для 4 тем
    val ACCENT_COLORS = intArrayOf(
        0xFF4FC3F7.toInt(), // 0: Midnight (Cyan)
        0xFFFFD700.toInt(), // 1: Ukraine (Gold)
        0xFFFF007F.toInt(), // 2: Cyberpunk (Pink)
        0xFF81C784.toInt()  // 3: Forest (Mint)
    )

    // Фоновые цвета (верхний и нижний) для градиента
    private val BG_TOP = intArrayOf(0xFF0F1419.toInt(), 0xFF0A1D3A.toInt(), 0xFF0D0D0D.toInt(), 0xFF0A1A12.toInt())
    private val BG_BOTTOM = intArrayOf(0xFF0A0D11.toInt(), 0xFF061224.toInt(), 0xFF140014.toInt(), 0xFF05100A.toInt())

    fun getThemeBackground(context: Context, themeIndex: Int): Drawable {
        return GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, intArrayOf(BG_TOP[themeIndex], BG_BOTTOM[themeIndex]))
    }

    fun tile(context: Context, accent: Int): Drawable {
        val d = context.resources.displayMetrics.density
        fun make(fill: Int, strokeW: Int, strokeC: Int): Drawable =
            GradientDrawable().apply {
                cornerRadius = 18f * d
                setColor(fill)
                if (strokeW > 0) setStroke(strokeW, strokeC)
            }
        return StateListDrawable().apply {
            addState(intArrayOf(android.R.attr.state_focused), make(0xFF1F2A38.toInt(), (2 * d).toInt(), accent))
            addState(intArrayOf(android.R.attr.state_pressed), make(0xFF2A3542.toInt(), 0, 0))
            addState(intArrayOf(), make(0xFF1A2027.toInt(), (1 * d).toInt(), 0x22FFFFFF))
        }
    }

    fun ghostButton(context: Context, accent: Int): Drawable {
        val d = context.resources.displayMetrics.density
        fun make(fill: Int, strokeW: Int, strokeC: Int): Drawable =
            GradientDrawable().apply {
                cornerRadius = 20f * d
                setColor(fill)
                if (strokeW > 0) setStroke(strokeW, strokeC)
            }
        val accentTint = (accent and 0x00FFFFFF) or 0x33000000
        return StateListDrawable().apply {
            addState(intArrayOf(android.R.attr.state_focused), make(accentTint, (2 * d).toInt(), accent))
            addState(intArrayOf(android.R.attr.state_pressed), make(0x33FFFFFF, 0, 0))
            addState(intArrayOf(), make(0x00000000, (1 * d).toInt(), 0x33FFFFFF))
        }
    }
}
