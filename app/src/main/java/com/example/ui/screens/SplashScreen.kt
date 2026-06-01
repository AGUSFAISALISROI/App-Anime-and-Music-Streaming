package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.Background
import com.example.ui.theme.Primary
import com.example.ui.theme.Secondary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onSplashFinished: () -> Unit) {
    // Pulse animation
    val infiniteTransition = rememberInfiniteTransition(label = "SplashTransition")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "LogoPulse"
    )

    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.15f,
        targetValue = 0.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "GlowPulse"
    )

    // Entry fade in
    var logoAlpha by remember { mutableStateOf(0f) }
    LaunchedEffect(Unit) {
        animate(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = tween(1000)
        ) { value, _ ->
            logoAlpha = value
        }
        delay(2500) // Keep splash short & sweet
        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .testTag("splash_screen"),
        contentAlignment = Alignment.Center
    ) {
        // Deep background blurring glow
        Box(
            modifier = Modifier
                .size(300.dp)
                .alpha(glowAlpha)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Primary.copy(alpha = 0.6f), Color.Transparent),
                        center = Offset.Unspecified,
                        radius = 400f
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.alpha(logoAlpha)
        ) {
            // Elegant Vector Logo Drawn on Canvas
            Canvas(
                modifier = Modifier
                    .size(160.dp)
                    .graphicsLayer(scaleX = scale, scaleY = scale)
                    .padding(16.dp)
            ) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val radius = size.width / 2.3f

                // Dashed outer circle
                drawCircle(
                    color = Primary,
                    radius = radius,
                    center = center,
                    style = Stroke(
                        width = 4.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                    )
                )

                // High fidelity letter "A" path
                val scaleFactor = size.width / 120f
                val path = Path().apply {
                    moveTo(35f * scaleFactor, 90f * scaleFactor)
                    lineTo(60f * scaleFactor, 36f * scaleFactor)
                    lineTo(85f * scaleFactor, 90f * scaleFactor)
                    moveTo(44f * scaleFactor, 70f * scaleFactor)
                    lineTo(76f * scaleFactor, 70f * scaleFactor)
                }

                drawPath(
                    path = path,
                    color = Secondary,
                    style = Stroke(
                        width = 7.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Brand Header text
            Text(
                text = "AFI-CORPORATION",
                fontSize = 26.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                letterSpacing = 2.sp,
                modifier = Modifier.testTag("splash_title")
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Accent Glow Bar
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(4.dp)
                    .background(Primary, shape = androidx.compose.foundation.shape.RoundedCornerShape(2.dp))
            )
        }
    }
}
