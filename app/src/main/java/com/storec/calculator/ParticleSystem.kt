package com.storec.calculator

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.*
import kotlin.random.Random

data class Particle(
    val startX: Float,
    val startY: Float,
    val velocityX: Float,
    val velocityY: Float,
    val color: Color,
    val size: Float,
    val life: Float = 1f
)

@Composable
fun ParticleSystem(
    trigger: Boolean,
    modifier: Modifier = Modifier,
    particleCount: Int = 20,
    colors: List<Color> = listOf(
        Color(0xFF6366F1),
        Color(0xFF8B5CF6),
        Color(0xFFEC4899),
        Color(0xFFF59E0B)
    )
) {
    var particles by remember { mutableStateOf(emptyList<Particle>()) }
    val animationProgress by animateFloatAsState(
        targetValue = if (trigger) 1f else 0f,
        animationSpec = tween(2000, easing = LinearEasing),
        label = "particles"
    )

    LaunchedEffect(trigger) {
        if (trigger) {
            particles = (0 until particleCount).map {
                Particle(
                    startX = Random.nextFloat() * 400f + 200f,
                    startY = Random.nextFloat() * 200f + 400f,
                    velocityX = (Random.nextFloat() - 0.5f) * 400f,
                    velocityY = Random.nextFloat() * -300f - 100f,
                    color = colors.random(),
                    size = Random.nextFloat() * 8f + 4f
                )
            }
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        if (animationProgress > 0f) {
            particles.forEach { particle ->
                val currentLife = 1f - animationProgress
                if (currentLife > 0f) {
                    val x = particle.startX + particle.velocityX * animationProgress
                    val y = particle.startY + particle.velocityY * animationProgress + 
                            0.5f * 500f * animationProgress * animationProgress // gravity
                    
                    drawCircle(
                        color = particle.color.copy(alpha = currentLife),
                        radius = particle.size * currentLife,
                        center = Offset(x, y)
                    )
                }
            }
        }
    }
}