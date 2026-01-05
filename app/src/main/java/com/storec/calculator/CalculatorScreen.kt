package com.storec.calculator

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun CalculatorScreen(
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = viewModel()
) {
    val state = viewModel.state
    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp
    val scope = rememberCoroutineScope()
    
    var showParticles by remember { mutableStateOf(false) }
    
    // Animated background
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
                    radius = 1000f + backgroundAnimation * 200f
                )
            )
    ) {
        // Particle system overlay
        ParticleSystem(
            trigger = showParticles,
            modifier = Modifier.fillMaxSize()
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Display
            CalculatorDisplay(
                text = state.number2.ifBlank { state.number1 },
                modifier = Modifier.weight(1f)
            )
            
            // Button grid
            CalculatorButtonGrid(
                onAction = { action ->
                    if (action is CalculatorAction.Calculate) {
                        showParticles = true
                        // Reset particles after animation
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
fun CalculatorButtonGrid(
    onAction: (CalculatorAction) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Row 1: Clear, Delete, ÷
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton(
                symbol = "C",
                modifier = Modifier.weight(1f),
                color = Color(0xFFFF6B6B),
                onClick = { onAction(CalculatorAction.Clear) }
            )
            CalculatorButton(
                symbol = "⌫",
                modifier = Modifier.weight(1f),
                color = Color(0xFFFF9F43),
                onClick = { onAction(CalculatorAction.Delete) }
            )
            CalculatorButton(
                symbol = "÷",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Divide)) }
            )
        }
        
        // Row 2: 7, 8, 9, ×
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton(
                symbol = "7",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(7)) }
            )
            CalculatorButton(
                symbol = "8",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(8)) }
            )
            CalculatorButton(
                symbol = "9",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(9)) }
            )
            CalculatorButton(
                symbol = "×",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Multiply)) }
            )
        }
        
        // Row 3: 4, 5, 6, -
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton(
                symbol = "4",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(4)) }
            )
            CalculatorButton(
                symbol = "5",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(5)) }
            )
            CalculatorButton(
                symbol = "6",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(6)) }
            )
            CalculatorButton(
                symbol = "-",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Subtract)) }
            )
        }
        
        // Row 4: 1, 2, 3, +
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton(
                symbol = "1",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(1)) }
            )
            CalculatorButton(
                symbol = "2",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(2)) }
            )
            CalculatorButton(
                symbol = "3",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(3)) }
            )
            CalculatorButton(
                symbol = "+",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4ECDC4),
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.Add)) }
            )
        }
        
        // Row 5: 0, ., =
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton(
                symbol = "0",
                modifier = Modifier.weight(2f),
                onClick = { onAction(CalculatorAction.Number(0)) }
            )
            CalculatorButton(
                symbol = ".",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Decimal) }
            )
            CalculatorButton(
                symbol = "=",
                modifier = Modifier.weight(1f),
                color = Color(0xFF6C5CE7),
                onClick = { onAction(CalculatorAction.Calculate) }
            )
        }
    }
}