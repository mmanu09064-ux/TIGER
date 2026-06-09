package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.TigerOrange

@Composable
fun TigerLogo(
    modifier: Modifier = Modifier,
    showSubtitle: Boolean = true
) {
    val infiniteTransition = rememberInfiniteTransition(label = "logo_glow")
    
    // Heartbeat-like soft scale breathing animation
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    // Soft rotating outer spark glow
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(18000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "spin"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF181308), Color(0xFF030302)),
                        radius = 220f
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            // Rotating Outer Gold Radial Rays (gives a luxurious glow)
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(2.dp)
            ) {
                // Outer Elegant Crest Circle
                drawCircle(
                    color = GoldAccent.copy(alpha = 0.25f),
                    radius = size.width / 2f - 6.dp.toPx(),
                    style = Stroke(width = 1.dp.toPx())
                )

                // Secondary Inner Golden Frame
                drawCircle(
                    color = GoldPrimary.copy(alpha = 0.6f),
                    radius = size.width / 2f - 12.dp.toPx(),
                    style = Stroke(width = 1.5f.dp.toPx())
                )
            }

            // High Fidelity Golden Tiger Face and Crown Vector rendering block
            Canvas(
                modifier = Modifier
                    .size(92.dp)
            ) {
                val w = size.width
                val h = size.height

                // Draw Majestic Imperial Crown sit on top (Y range: ~10% to ~28%)
                val crownPath = Path().apply {
                    // Base of the crown
                    moveTo(w * 0.35f, h * 0.28f)
                    lineTo(w * 0.65f, h * 0.28f)
                    lineTo(w * 0.63f, h * 0.32f)
                    lineTo(w * 0.37f, h * 0.32f)
                    close()

                    // Right peak
                    moveTo(w * 0.65f, h * 0.28f)
                    lineTo(w * 0.68f, h * 0.16f)
                    lineTo(w * 0.58f, h * 0.22f)
                    // Middle-right peak
                    lineTo(w * 0.55f, h * 0.08f)
                    // Center peak
                    lineTo(w * 0.50f, h * 0.04f)
                    // Middle-left peak
                    lineTo(w * 0.45f, h * 0.08f)
                    lineTo(w * 0.42f, h * 0.22f)
                    // Left peak
                    lineTo(w * 0.32f, h * 0.16f)
                    lineTo(w * 0.35f, h * 0.28f)
                    close()
                }

                // Fill Crown with luxurious Golden Gradient
                drawPath(
                    path = crownPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(GoldAccent, GoldPrimary)
                    )
                )

                // Little Imperial crown peak gems
                drawCircle(color = Color.White, radius = 1.5.dp.toPx(), center = Offset(w * 0.50f, h * 0.03f))
                drawCircle(color = Color.White, radius = 1.2.dp.toPx(), center = Offset(w * 0.32f, h * 0.15f))
                drawCircle(color = Color.White, radius = 1.2.dp.toPx(), center = Offset(w * 0.68f, h * 0.15f))
                drawCircle(color = Color.White, radius = 1.2.dp.toPx(), center = Offset(w * 0.45f, h * 0.07f))
                drawCircle(color = Color.White, radius = 1.2.dp.toPx(), center = Offset(w * 0.55f, h * 0.07f))

                // Draw Tiger Head (Y range: ~34% to ~90%)
                // We'll draw modern geometric high-contrast lines resembling the uploaded majestic tiger symbol!
                val goldBrush = Brush.verticalGradient(
                    colors = listOf(GoldPrimary, TigerOrange)
                )

                // 1. Right & Left Ears
                val leftEar = Path().apply {
                    moveTo(w * 0.36f, h * 0.40f) // connection to head
                    lineTo(w * 0.22f, h * 0.30f) // tip of ear
                    lineTo(w * 0.30f, h * 0.42f)
                    close()
                }
                val rightEar = Path().apply {
                    moveTo(w * 0.64f, h * 0.40f)
                    lineTo(w * 0.78f, h * 0.30f)
                    lineTo(w * 0.70f, h * 0.42f)
                    close()
                }
                drawPath(leftEar, brush = goldBrush)
                drawPath(rightEar, brush = goldBrush)

                // 2. Main Outlines (Cheeks to Chin)
                val facialOutline = Path().apply {
                    moveTo(w * 0.32f, h * 0.44f) // Left cheek high
                    cubicTo(
                        w * 0.18f, h * 0.58f, // Left cheek flare
                        w * 0.34f, h * 0.82f, // Left jaw down
                        w * 0.50f, h * 0.90f  // Chin center
                    )
                    cubicTo(
                        w * 0.66f, h * 0.82f, // Right jaw down
                        w * 0.82f, h * 0.58f, // Right cheek flare
                        w * 0.68f, h * 0.44f  // Right cheek high
                    )
                    lineTo(w * 0.60f, h * 0.46f)
                    quadraticTo(w * 0.50f, h * 0.48f, w * 0.40f, h * 0.46f)
                    close()
                }
                drawPath(
                    path = facialOutline,
                    color = Color.Black
                )
                drawPath(
                    path = facialOutline,
                    brush = goldBrush,
                    style = Stroke(width = 2.dp.toPx())
                )

                // 3. Glowing Tiger Eyes (slanted, intense gaze)
                val leftEye = Path().apply {
                    moveTo(w * 0.38f, h * 0.55f)
                    quadraticTo(w * 0.43f, h * 0.54f, w * 0.46f, h * 0.57f)
                    quadraticTo(w * 0.41f, h * 0.58f, w * 0.38f, h * 0.55f)
                }
                val rightEye = Path().apply {
                    moveTo(w * 0.62f, h * 0.55f)
                    quadraticTo(w * 0.57f, h * 0.54f, w * 0.54f, h * 0.57f)
                    quadraticTo(w * 0.59f, h * 0.58f, w * 0.62f, h * 0.55f)
                }
                drawPath(leftEye, color = Color.White)
                drawPath(rightEye, color = Color.White)
                drawCircle(color = GoldAccent, radius = 1.dp.toPx(), center = Offset(w * 0.41f, h * 0.56f))
                drawCircle(color = GoldAccent, radius = 1.dp.toPx(), center = Offset(w * 0.59f, h * 0.56f))

                // 4. Tiger Nose
                val noseShape = Path().apply {
                    moveTo(w * 0.46f, h * 0.65f)
                    lineTo(w * 0.54f, h * 0.65f)
                    lineTo(w * 0.50f, h * 0.72f)
                    close()
                }
                drawPath(noseShape, brush = goldBrush)

                // 5. Classic Tiger Stripes (Symmetric cheeks & forehead)
                // Forehead center stripe
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.50f, h * 0.36f),
                    end = Offset(w * 0.50f, h * 0.44f),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
                // Forehead diagonal branch left
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.50f, h * 0.40f),
                    end = Offset(w * 0.44f, h * 0.37f),
                    strokeWidth = 1.5f.dp.toPx(),
                    cap = StrokeCap.Round
                )
                // Forehead diagonal branch right
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.50f, h * 0.40f),
                    end = Offset(w * 0.56f, h * 0.37f),
                    strokeWidth = 1.5f.dp.toPx(),
                    cap = StrokeCap.Round
                )

                // Cheek side stripes left
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.28f, h * 0.57f),
                    end = Offset(w * 0.36f, h * 0.60f),
                    strokeWidth = 1.8f.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.30f, h * 0.66f),
                    end = Offset(w * 0.38f, h * 0.68f),
                    strokeWidth = 1.8f.dp.toPx(),
                    cap = StrokeCap.Round
                )

                // Cheek side stripes right
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.72f, h * 0.57f),
                    end = Offset(w * 0.64f, h * 0.60f),
                    strokeWidth = 1.8f.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.70f, h * 0.66f),
                    end = Offset(w * 0.62f, h * 0.68f),
                    strokeWidth = 1.8f.dp.toPx(),
                    cap = StrokeCap.Round
                )

                // Whiskers (thin glowing golden paths)
                drawLine(
                    color = GoldAccent.copy(alpha = 0.5f),
                    start = Offset(w * 0.44f, h * 0.72f),
                    end = Offset(w * 0.22f, h * 0.75f),
                    strokeWidth = 0.8f.dp.toPx()
                )
                drawLine(
                    color = GoldAccent.copy(alpha = 0.5f),
                    start = Offset(w * 0.44f, h * 0.74f),
                    end = Offset(w * 0.24f, h * 0.81f),
                    strokeWidth = 0.8f.dp.toPx()
                )
                drawLine(
                    color = GoldAccent.copy(alpha = 0.5f),
                    start = Offset(w * 0.56f, h * 0.72f),
                    end = Offset(w * 0.78f, h * 0.75f),
                    strokeWidth = 0.8f.dp.toPx()
                )
                drawLine(
                    color = GoldAccent.copy(alpha = 0.5f),
                    start = Offset(w * 0.56f, h * 0.74f),
                    end = Offset(w * 0.76f, h * 0.81f),
                    strokeWidth = 0.8f.dp.toPx()
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Brand Names referencing Tiger Event Management
        Text(
            text = "GOLDEN TIGER EVENTS",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = GoldPrimary,
            letterSpacing = 2.5.sp,
            fontFamily = FontFamily.Serif
        )

        if (showSubtitle) {
            Spacer(modifier = Modifier.height(3.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = GoldAccent,
                    modifier = Modifier.size(10.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = "CREATING UNFORGETTABLE EXPERIENCES",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.75f),
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.width(5.dp))
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = GoldAccent,
                    modifier = Modifier.size(10.dp)
                )
            }
        }
    }
}
