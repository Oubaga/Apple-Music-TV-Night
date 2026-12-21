package com.applemusicktv.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.ScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text
import com.applemusicktv.ui.theme.AppPalette
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 全局“内容已滑到顶栏下面”的信号。由列表自己上报（见 [TrackTopScroll]），
 * 壳层据此决定右上角的渐隐要不要浮出来。用单例而不是 CompositionLocal，
 * 是因为列表和壳层中间隔了导航容器，逐层 provide 反而更容易漏。
 */
object TopScrollSignal {
    var scrolled by mutableStateOf(false)
}

/** 页面级竖向列表调用一次即可，不参与布局。 */
@Composable
fun TrackTopScroll(listState: LazyListState) {
    LaunchedEffect(listState) {
        snapshotFlow { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 0 }
            .collect { TopScrollSignal.scrolled = it }
    }
    DisposableEffect(listState) { onDispose { TopScrollSignal.scrolled = false } }
}

@Composable
fun TrackTopScroll(scrollState: ScrollState) {
    LaunchedEffect(scrollState) {
        snapshotFlow { scrollState.value > 0 }.collect { TopScrollSignal.scrolled = it }
    }
    DisposableEffect(scrollState) { onDispose { TopScrollSignal.scrolled = false } }
}

/**
 * 右上角常驻时钟。挂在壳层而不是顶栏里，所以播放页、MV 全屏都照样显示。
 * 24 小时制、等宽数字：分钟跳动时不会左右抖。
 */
@Composable
fun ClockOverlay(modifier: Modifier = Modifier) {
    if (!AppPalette.showClock) return
    var text by remember { mutableStateOf(currentClockText()) }
    LaunchedEffect(Unit) {
        while (true) {
            val next = currentClockText()
            if (next != text) text = next
            delay(500L)
        }
    }
    Text(
        text = text,
        modifier = modifier,
        color = AppPalette.adaptive(Color(0xFF3C3C43).copy(alpha = 0.80f), Color(0xFFEBEBF0).copy(alpha = 0.94f)),
        fontSize = 17.sp,
        fontWeight = FontWeight.SemiBold,
        style = TextStyle(letterSpacing = 0.5.sp, fontFeatureSettings = "tnum"),
    )
}

private fun currentClockText(): String =
    SimpleDateFormat("HH:mm", Locale.US).format(Date())

/**
 * 顶栏下方的渐隐：只在内容滑上来遮住右上角时才浮现，0→1 用 220ms 缓入，不跳变。
 * 深色用黑、浅色用白——浅色模式的白纱就是把同一条曲线换个底色。
 * [visible] 传 false（播放页 / MV 全屏）时立刻退回全透明，不和播放画面抢。
 */
@Composable
fun TopScrim(modifier: Modifier = Modifier, visible: Boolean = true) {
    val scrolled = TopScrollSignal.scrolled
    val alpha by animateFloatAsState(
        targetValue = if (visible && scrolled) 1f else 0f,
        animationSpec = tween(durationMillis = 220, easing = FastOutSlowInEasing),
        label = "topScrim",
    )
    if (alpha <= 0.002f) return
    val base = if (AppPalette.isDark) Color.Black else Color.White
    Box(
        modifier.fillMaxWidth().height(100.dp).graphicsLayer { this.alpha = alpha }
            .background(
                Brush.verticalGradient(
                    0f to base.copy(alpha = 0.92f),
                    0.44f to base.copy(alpha = 0.74f),
                    0.78f to base.copy(alpha = 0.30f),
                    1f to Color.Transparent,
                )
            )
    )
}
