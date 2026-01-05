package com.storec.calculator

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorDisplay(
    text: String,
    modifier: Modifier = Modifier
) {
    val animatedGradient by rememberInfiniteTransition(label = "gradient").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gradient_animation"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF1A1A1A).copy(alpha = 0.9f),
                        Color(0xFF2D2D2D).copy(alpha = 0.8f),
                        Color(0xFF1A1A1A).copy(alpha = 0.9f)
                    ),
                    start = androidx.compose.ui.geometry.Offset(
                        animatedGradient * 1000f,
                        0f
                    ),
                    end = androidx.compose.ui.geometry.Offset(
                        animatedGradient * 1000f + 500f,
                        500f
                    )
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        AnimatedContent(
            targetState = text,
            transitionSpec = {
                (slideInVertically { -it } + fadeIn()).togetherWith(
                    slideOutVertically { it } + fadeOut()
                )
            },
            label = "display_text"
        ) { displayText ->
            Text(
                text = displayText.ifBlank { "0" },
                fontSize = 48.sp,
                fontWeight = FontWeight.Light,
                color = Color.White,
                textAlign = TextAlign.End,
                maxLines = 1
            )
        }
    }
}