package com.applemusicktv.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.applemusicktv.R
import kotlinx.coroutines.delay

const val StartupLogoWidthDp = 272f

/** 品牌字标图的宽高比（已裁掉四周黑边，只留字标与色散光晕）。 */
const val StartupMarkAspect = 1408f / 221f

/** 开屏时字标占屏幕宽度的比例：留白多些，看起来更精致。 */
const val StartupMarkWidthRatio = 0.32f

/** 开屏底色：近黑，与品牌图同底色，切换时看不出边界。 */
val StartupRed = Color(0xFF050507)

/** 品牌图至少要显示这么久，避免闪一下就跳进主界面。 */
private const val StartupMinVisibleMillis = 900L

/** 应用内加载状态用的小字标。 */
@Composable
fun StartupBrand(modifier: Modifier = Modifier) {
    BoxWithConstraints(modifier.fillMaxSize().background(StartupRed), Alignment.Center) {
        Image(painterResource(R.drawable.startup_mark), contentDescription = "Apple Music",
            modifier = Modifier.width((maxWidth * 0.8f).coerceAtMost(StartupLogoWidthDp.dp))
                .aspectRatio(StartupMarkAspect))
    }
}

/** 开屏：黑底正中一枚小尺寸品牌字标，位图自带黑底，与背景无缝。 */
@Composable
fun StartupBrandArtwork(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().background(StartupRed), contentAlignment = Alignment.Center) {
        Image(painterResource(R.drawable.startup_mark), contentDescription = "Apple Music",
            modifier = Modifier.fillMaxWidth(StartupMarkWidthRatio).aspectRatio(StartupMarkAspect))
    }
}

/** The content is already drawn beneath the overlay when data (or an error/setup page) is ready. */
@Composable
fun StartupHost(content: @Composable (() -> Unit) -> Unit) {
    var ready by remember { mutableStateOf(false) }
    var introDone by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxSize().background(StartupRed)) {
        content { ready = true }
        AnimatedVisibility(visible = !ready || !introDone, enter = EnterTransition.None,
            exit = fadeOut(tween(600))) {
            StartupBrandArtwork()
        }
    }
    LaunchedEffect(Unit) {
        delay(StartupMinVisibleMillis)
        introDone = true
    }
}
