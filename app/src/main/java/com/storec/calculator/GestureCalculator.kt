package com.storec.calculator

import androidx.compose.animation.core.*
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import kotlin.math.abs

@Composable
fun GestureEnhancedCalculator(
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = viewModel()
) {
    val state = viewModel.state
    var showParticles by remember { mutableStateOf(false) }
    var dragOffset by remember { mutableStateOf(Offset.Zero) }
    val scope = rememberCoroutineScope()
    
    // Animated background with drag influence
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val backgroundAnimation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "background_gradient"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF0F0F23),
                        Color(0xFF1A1A2E),
                        Color(0xFF16213E)
                    ),
                    radius = 1000f + backgroundAnimation * 200f,
                    center = Offset(
                        500f + dragOffset.x * 0.1f,
                        500f + dragOffset.y * 0.1f
                    )
                )
            )
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        // Detect swipe gestures
                        when {
                            abs(dragOffset.x) > abs(dragOffset.y) -> {
                                if (dragOffset.x > 100) {
                                    // Swipe right - clear
                                    viewModel.onAction(CalculatorAction.Clear)
                                } else if (dragOffset.x < -100) {
                                    // Swipe left - delete
                                    viewModel.onAction(CalculatorAction.Delete)
                                }
                            }
                            dragOffset.y < -100 -> {
                                // Swipe up - calculate
                                viewModel.onAction(CalculatorAction.Calculate)
                                showParticles = true
                            }
                        }
                        dragOffset = Offset.Zero
                    }
                ) { _, dragAmount ->
                    dragOffset += dragAmount
                }
            }
    ) {
        // Particle system overlay
        ParticleSystem(
            trigger = showParticles,
            modifier = Modifier.fillMaxSize()
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.systemBars)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Enhanced display with history
            EnhancedCalculatorDisplay(
                state = state,
                dragOffset = dragOffset,
                modifier = Modifier.weight(1f)
            )
            
            // Enhanced button grid
            EnhancedButtonGrid(
                onAction = { action ->
                    if (action is CalculatorAction.Calculate) {
                        showParticles = true
                        scope.launch {
                            kotlinx.coroutines.delay(2000)
                            showParticles = false
                        }
                    }
                    viewModel.onAction(action)
                }
            )
        }
    }
}

@Composable
fun EnhancedButtonGrid(
    onAction: (CalculatorAction) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Using the glowing buttons for enhanced visual appeal
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlowingCalculatorButton(
                symbol = "C",
                modifier = Modifier.weight(1f),
                color = Color(0xFFFF6B6B),
                onClick = { onAction(CalculatorAction.Clear) }
            )
            GlowingCalculatorButton(
                symbol = "⌫",
                modifier = Modifier.weight(1f),
                color = Color(0xFFFF9F43),
                onClick = { onAction(CalculatorAction.Delete) }
            )
            GlowingCalculatorButton(
                symbol = "÷",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Divide)) }
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlowingCalculatorButton(
                symbol = "7",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(7)) }
            )
            GlowingCalculatorButton(
                symbol = "8",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(8)) }
            )
            GlowingCalculatorButton(
                symbol = "9",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(9)) }
            )
            GlowingCalculatorButton(
                symbol = "×",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Multiply)) }
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlowingCalculatorButton(
                symbol = "4",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(4)) }
            )
            GlowingCalculatorButton(
                symbol = "5",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(5)) }
            )
            GlowingCalculatorButton(
                symbol = "6",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(6)) }
            )
            GlowingCalculatorButton(
                symbol = "-",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Subtract)) }
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlowingCalculatorButton(
                symbol = "1",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(1)) }
            )
            GlowingCalculatorButton(
                symbol = "2",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(2)) }
            )
            GlowingCalculatorButton(
                symbol = "3",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(3)) }
            )
            GlowingCalculatorButton(
                symbol = "+",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Add)) }
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlowingCalculatorButton(
                symbol = "0",
                modifier = Modifier.weight(2f),
                onClick = { onAction(CalculatorAction.Number(0)) }
            )
            GlowingCalculatorButton(
                symbol = ".",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Decimal) }
            )
            GlowingCalculatorButton(
                symbol = "=",
                modifier = Modifier.weight(1f),
                color = Color(0xFF6C5CE7),
                onClick = { onAction(CalculatorAction.Calculate) }
            )
        }
    }
}