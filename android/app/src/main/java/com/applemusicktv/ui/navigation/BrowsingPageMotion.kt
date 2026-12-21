package com.applemusicktv.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import com.applemusicktv.ui.components.UiMotion

/** Browsing/settings roots crossfade; player and detail transitions retain their existing behavior. */
object BrowsingPageMotion {
    private val roots = listOf(Screen.NowPlaying.route, Screen.Home.route, Screen.Browse.route, Screen.Library.route, Screen.Search.route, Screen.DevMenu.route)

    /** Positive = move towards the right-hand tab; incoming page starts on the right. */
    fun direction(from: String?, to: String?): Int {
        val before = roots.indexOf(from)
        val after = roots.indexOf(to)
        if (before < 0 || after < 0) return 0
        return (after - before).compareTo(0)
    }

    private val browsingRoots = roots.filterNot { it == Screen.NowPlaying.route }.toSet()
    internal fun browsingFade(from: String?, to: String?): Boolean =
        from != to && from in browsingRoots && to in browsingRoots

    // Only player/root transitions still translate; retain V11's 500ms duration.
    private const val durationMs = PlayerEntryMotion.crossfadeMs

    // 播放页是全屏、背景还在跑流体着色器（默认 960px / 60fps），如果和目标页同时渲染，
    // 等于两整屏一起上屏——这是「从播放页返回时卡一下」的主要来源。
    // 改成先后：先让播放页淡出，再让目标页淡入，总时长不变，峰值负载减半。
    private const val playerOutMs = 280
    private const val playerInMs = 220
    // Symmetric, gradual acceleration/deceleration for the full-width content pane.
    // Both pages use the same curve so their shared edge remains contiguous.
    internal val pageEasing = TabMotion.easing

    // Settings has no horizontal tab position. Finish fading its outgoing content
    // before revealing incoming content to avoid overlapping text in the same place.
    internal fun settingsFade(from: String?, to: String?): Boolean =
        from != to && (from == Screen.DevMenu.route || to == Screen.DevMenu.route) &&
            from != Screen.NowPlaying.route && to != Screen.NowPlaying.route

    /** 播放页是唯一带实时着色器背景的全屏页，进出单独走淡入淡出，不参与标签横滑。 */
    private fun isPlayerTransition(from: String?, to: String?): Boolean =
        from != to && (from == Screen.NowPlaying.route || to == Screen.NowPlaying.route)

    fun enter(from: String?, to: String?, motion: UiMotion): EnterTransition {
        if (browsingFade(from, to)) return fadeIn(tween(
            if (motion.enabled) TabMotion.durationMillis else 0, easing = pageEasing))
        // 播放页先淡出（playerOutMs），目标页再淡入，避免两整屏同时绘制。
        if (isPlayerTransition(from, to)) {
            return fadeIn(tween(
                if (motion.enabled) playerInMs else 0,
                delayMillis = if (motion.enabled) playerOutMs else 0,
                easing = PlayerEntryMotion.easing,
            ))
        }
        val rootDirection=direction(from,to)
        if(rootDirection!=0 && motion.enabled) return slideInHorizontally(tween(durationMs,easing=pageEasing)) { rootDirection * it }

        if (settingsFade(from, to)) return fadeIn(tween(
            durationMillis = if (motion.enabled) motion.enterMs else 0,
            delayMillis = if (motion.enabled) motion.exitMs else 0,
        ))
        val direction = direction(from, to)
        return if (motion.enabled && direction != 0) {
            slideInHorizontally(tween(durationMs, easing = pageEasing)) { direction * it }
        } else fadeIn(tween(if (motion.enabled) motion.enterMs else 0))
    }

    fun exit(from: String?, to: String?, motion: UiMotion): ExitTransition {
        if (browsingFade(from, to)) return fadeOut(tween(
            if (motion.enabled) TabMotion.durationMillis else 0, easing = pageEasing))
        // 播放页淡出，紧接着才轮到目标页淡入（fadeIn 带 delay）。不再两页叠着画。
        if (isPlayerTransition(from, to)) {
            return fadeOut(tween(
                if (motion.enabled) playerOutMs else 0,
                easing = PlayerEntryMotion.easing,
            ))
        }
        val rootDirection=direction(from,to)
        if(rootDirection!=0 && motion.enabled) return slideOutHorizontally(tween(durationMs,easing=pageEasing)) { -rootDirection * it }

        if (settingsFade(from, to)) return fadeOut(tween(if (motion.enabled) motion.exitMs else 0))
        val direction = direction(from, to)
        return if (motion.enabled && direction != 0) {
            slideOutHorizontally(tween(durationMs, easing = pageEasing)) { -direction * it }
        } else fadeOut(tween(
            durationMillis = if (motion.enabled) motion.exitMs else 0,
            // Keep the outgoing page under the incoming page until it is visible.
            delayMillis = if (motion.enabled) (motion.enterMs - motion.exitMs).coerceAtLeast(0) else 0,
        ))
    }
}
