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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun EnhancedCalculatorDisplay(
    state: CalculatorState,
    dragOffset: Offset = Offset.Zero,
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

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF1A1A1A).copy(alpha = 0.95f),
                        Color(0xFF2D2D2D).copy(alpha = 0.85f),
                        Color(0xFF1A1A1A).copy(alpha = 0.95f)
                    ),
                    start = Offset(
                        animatedGradient * 1000f + dragOffset.x * 0.1f,
                        dragOffset.y * 0.1f
                    ),
                    end = Offset(
                        animatedGradient * 1000f + 500f + dragOffset.x * 0.1f,
                        500f + dragOffset.y * 0.1f
                    )
                )
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // History section
        if (state.history.isNotEmpty()) {
            HistorySection(
                history = state.history,
                modifier = Modifier.weight(1f)
            )
        }
        
        // Current expression
        ExpressionDisplay(
            expression = state.expression,
            modifier = Modifier.fillMaxWidth()
        )
        
        // Current result/input
        ResultDisplay(
            text = when {
                state.result.isNotBlank() -> state.result
                state.number2.isNotBlank() -> state.number2
                state.number1.isNotBlank() -> state.number1
                else -> "0"
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun HistorySection(
    history: List<CalculationHistory>,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    
    LaunchedEffect(history.size) {
        if (history.isNotEmpty()) {
            listState.animateScrollToItem(history.size - 1)
        }
    }
    
    LazyColumn(
        state = listState,
        modifier = modifier.heightIn(max = 120.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(history) { calculation ->
            HistoryItem(calculation = calculation)
        }
    }
}

@Composable
fun HistoryItem(
    calculation: CalculationHistory,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Color.White.copy(alpha = 0.05f),
                RoundedCornerShape(8.dp)
            )
            .padding(8.dp)
    ) {
        Text(
            text = calculation.expression,
            fontSize = 14.sp,
            color = Color.White.copy(alpha = 0.7f),
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "= ${calculation.result}",
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.9f),
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ExpressionDisplay(
    expression: String,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = expression,
        transitionSpec = {
            slideInVertically { -it } + fadeIn() togetherWith
                    slideOutVertically { it } + fadeOut()
        },
        label = "expression"
    ) { expr ->
        Text(
            text = expr,
            fontSize = 24.sp,
            color = Color.White.copy(alpha = 0.8f),
            textAlign = TextAlign.End,
            modifier = modifier
        )
    }
}

@Composable
fun ResultDisplay(
    text: String,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = text,
        transitionSpec = {
            slideInVertically { -it } + fadeIn() togetherWith
                    slideOutVertically { it } + fadeOut()
        },
        label = "result"
    ) { displayText ->
        Text(
            text = displayText,
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            color = Color.White,
            textAlign = TextAlign.End,
            maxLines = 1,
            modifier = modifier
        )
    }
}