package com.example.everysinglecatapp.presentation

import android.view.animation.OvershootInterpolator
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.everysinglecatapp.R
import com.example.everysinglecatapp.navigation.CatListRoute
import com.example.everysinglecatapp.navigation.SplashScreenRoute
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(navHostController: NavHostController) {
    val scale = remember { Animatable(0.2f) }
    val boltProgress = remember { Animatable(0f) }
    var showBolts by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {

        scale.animateTo(
            targetValue = 1.8f,
            animationSpec = tween(
                durationMillis = 900,
                easing = { OvershootInterpolator(2f).getInterpolation(it) }
            )
        )

        showBolts = true
        boltProgress.animateTo(
            targetValue = 1.2f,
            animationSpec = tween(durationMillis = 220)
        )

        delay(1000L.milliseconds)
        navHostController.navigate(CatListRoute) {
            popUpTo<SplashScreenRoute> { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .scale(scale.value),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.cat_splash_screen),
                contentDescription = "Splash cat logo",
                modifier = Modifier.fillMaxSize()
            )

            if (showBolts) {
                EyeLightningOverlay(
                    progress = boltProgress.value,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun EyeLightningOverlay(
    progress: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {

        val sx = size.width / 512f
        val sy = size.height / 512f

        val leftEye = Offset(198f * sx, 242f * sy)
        val rightEye = Offset(314f * sx, 242f * sy)

        fun buildBoltPath(start: Offset, dirX: Float): Path {
            val endX = start.x + (95f * sx * dirX) * progress
            val endY = start.y + (75f * sy) * progress

            return Path().apply {
                moveTo(start.x, start.y)
                lineTo(
                    start.x + (25f * sx * dirX) * progress,
                    start.y + (12f * sy) * progress
                )
                lineTo(
                    start.x + (18f * sx * dirX) * progress,
                    start.y + (34f * sy) * progress
                )
                lineTo(
                    start.x + (55f * sx * dirX) * progress,
                    start.y + (42f * sy) * progress
                )
                lineTo(
                    start.x + (46f * sx * dirX) * progress,
                    start.y + (62f * sy) * progress
                )
                lineTo(endX, endY)
            }
        }

        val alpha = progress.coerceIn(0f, 1f)

        drawPath(
            path = buildBoltPath(leftEye, -1f),
            color = Color(0xFF4FC3F7).copy(alpha = alpha * 0.45f),
            style = Stroke(width = 10f * sx, cap = StrokeCap.Round, join = StrokeJoin.Miter)
        )
        drawPath(
            path = buildBoltPath(rightEye, 1f),
            color = Color(0xFF4FC3F7).copy(alpha = alpha * 0.45f),
            style = Stroke(width = 10f * sx, cap = StrokeCap.Round, join = StrokeJoin.Miter)
        )

        drawPath(
            path = buildBoltPath(leftEye, -1f),
            color = Color(0xFFFFF59D).copy(alpha = alpha),
            style = Stroke(width = 4f * sx, cap = StrokeCap.Round, join = StrokeJoin.Miter)
        )
        drawPath(
            path = buildBoltPath(rightEye, 1f),
            color = Color(0xFFFFF59D).copy(alpha = alpha),
            style = Stroke(width = 4f * sx, cap = StrokeCap.Round, join = StrokeJoin.Miter)
        )
    }
}