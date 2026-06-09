package com.example.ui.theme

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Procedural Dynamic Luxury Background.
 * Renders a gorgeous deep royal charcoal velvet canvas, golden glowing light orbs,
 * and high-contrast sparkling starry sparkles - providing custom ambient themes for our galleries!
 */
fun Modifier.luxuryBackground(): Modifier = this.drawBehind {
    val width = size.width
    val height = size.height

    // 1. Draw a spectacular smooth deep royal gold-black Velvet linear gradient
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF060503), // Radiant void velvet base
                Color(0xFF140F06), // Royal amber gold tone
                Color(0xFF040302), // Contrast bottom void
            )
        )
    )

    // 2. Draw soft ambient gold & tiger-orange glowing light bubbles
    // Top-Right Gold Glow Orb
    drawCircle(
        color = Color(0xFFD4AF37).copy(alpha = 0.09f),
        radius = width * 0.45f,
        center = Offset(width * 0.9f, height * 0.15f)
    )
    
    // Bottom-Left Amber Glow Orb
    drawCircle(
        color = Color(0xFFE65100).copy(alpha = 0.08f),
        radius = width * 0.55f,
        center = Offset(width * 0.1f, height * 0.75f)
    )

    // Center Soft Lavender/Rose accent glow
    drawCircle(
        color = Color(0xFFC5A02B).copy(alpha = 0.05f),
        radius = width * 0.35f,
        center = Offset(width * 0.5f, height * 0.45f)
    )

    // 3. Draw multiple delicate diamond-glowing luxury star sparkles
    val starPositions = listOf(
        Offset(width * 0.15f, height * 0.08f),
        Offset(width * 0.85f, height * 0.22f),
        Offset(width * 0.08f, height * 0.38f),
        Offset(width * 0.92f, height * 0.52f),
        Offset(width * 0.18f, height * 0.74f),
        Offset(width * 0.82f, height * 0.88f),
        Offset(width * 0.45f, height * 0.28f),
        Offset(width * 0.65f, height * 0.65f),
        Offset(width * 0.35f, height * 0.93f)
    )

    starPositions.forEach { center ->
        // Outer warm golden glow
        drawCircle(
            color = Color(0xFFFFD700).copy(alpha = 0.16f),
            radius = 6.dp.toPx(),
            center = center
        )
        // Core white shiny coordinate
        drawCircle(
            color = Color.White.copy(alpha = 0.75f),
            radius = 1.5f.dp.toPx(),
            center = center
        )
    }
}
