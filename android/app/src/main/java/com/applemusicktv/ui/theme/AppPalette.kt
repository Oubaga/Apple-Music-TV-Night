package com.applemusicktv.ui.theme

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

/** Browsing surfaces follow the selected appearance; artwork and player retain their own colors. */
object AppPalette {
    var isDark by mutableStateOf(false)
        private set
    fun load(context: Context) { isDark = context.getSharedPreferences("appearance", Context.MODE_PRIVATE).getBoolean("dark", false) }
    fun setDark(context: Context, enabled: Boolean) {
        isDark = enabled
        context.getSharedPreferences("appearance", Context.MODE_PRIVATE).edit().putBoolean("dark", enabled).apply()
    }
    /**
     * Night dimming: 0 = off, 1 = low, 2 = mid, 3 = high. One black veil is laid over the ENTIRE app
     * (every page plus the header), so moving between the player, search and browse never flashes
     * back to full brightness in a dark room. Independent of [isDark], which only restyles surfaces.
     */
    var nightDim by mutableStateOf(0)
        private set
    fun loadNightDim(context: Context) {
        nightDim = context.getSharedPreferences("appearance", Context.MODE_PRIVATE).getInt("nightDim", 0).coerceIn(0, MAX_NIGHT_DIM)
    }
    fun setNightDim(context: Context, level: Int) {
        nightDim = level.coerceIn(0, MAX_NIGHT_DIM)
        context.getSharedPreferences("appearance", Context.MODE_PRIVATE).edit().putInt("nightDim", nightDim).apply()
    }
    /**
     * 右上角常驻时钟。默认开启；关掉后壳层不再绘制时间，也不再为它预留安全边距。
     */
    var showClock by mutableStateOf(true)
        private set
    fun loadShowClock(context: Context) {
        showClock = context.getSharedPreferences("appearance", Context.MODE_PRIVATE)
            .getBoolean("showClock", true)
    }
    fun setShowClock(context: Context, enabled: Boolean) {
        showClock = enabled
        context.getSharedPreferences("appearance", Context.MODE_PRIVATE).edit()
            .putBoolean("showClock", enabled).apply()
    }

    const val MAX_NIGHT_DIM = 3
    /** Black-veil alpha over the whole app. */
    val nightDimAlpha: Float get() = when (nightDim) { 1 -> 0.35f; 2 -> 0.55f; 3 -> 0.72f; else -> 0f }
    /** Extra veil for the player backdrop only, so the fluid picture sinks deeper than the text above it. */
    val nightDimBackdropAlpha: Float get() = when (nightDim) { 1 -> 0.20f; 2 -> 0.34f; 3 -> 0.46f; else -> 0f }
    fun adaptive(light: Color, dark: Color): Color = if (isDark) dark else light
    val background get() = adaptive(Color.White, Color(0xFF101012))
    val primary get() = adaptive(Color(0xFF1D1D1F), Color(0xFFF5F5F7))
    val secondary get() = adaptive(Color(0xFF6E6E73), Color(0xFFB1B1B8))
    val surface get() = adaptive(Color(0xFFF5F5F7), Color(0xFF222225))
    val selected get() = adaptive(Color(0xFFE8E8ED), Color(0xFF38383D))
    val accent = Color(0xFFFA233B)
    fun contentOn(background: Color): Color = if (background.luminance() < 0.4f) Color.White else Color(0xFF1D1D1F)
}
