package com.autodiag.android.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.autodiag.android.ui.theme.TextMuted

@Composable
fun CircularGauge(
    value: Float,
    max: Float,
    min: Float = 0f,
    color: Color,
    size: Dp = 140.dp,
    strokeWidth: Dp = 10.dp,
    unit: String = ""
) {
    val animatedValue by animateFloatAsState(
        targetValue = value,
        animationSpec = tween(durationMillis = 1000)
    )

    val normalizedValue = (animatedValue - min).coerceIn(0f, max - min)
    val sweepAngle = (normalizedValue / (max - min)) * 360f

    val strokeWidthPx = with(LocalDensity.current) { strokeWidth.toPx() }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(size)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val diameter = this.size.minDimension - strokeWidthPx
            val topLeftOffset = Offset(
                (this.size.width - diameter) / 2,
                (this.size.height - diameter) / 2
            )
            val center = Offset(this.size.width / 2, this.size.height / 2)

            // Background Track
            drawArc(
                color = Color.White.copy(alpha = 0.05f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeftOffset,
                size = Size(diameter, diameter),
                style = Stroke(width = strokeWidthPx)
            )

            // Outer Glow ring
            drawCircle(
                color = color.copy(alpha = 0.15f),
                radius = (diameter / 2) + strokeWidthPx,
                center = center,
                style = Stroke(width = 1.dp.toPx())
            )

            // Active Progress Arc
            drawArc(
                brush = Brush.sweepGradient(
                    0.0f to color.copy(alpha = 0.5f),
                    0.5f to color,
                    1.0f to color.copy(alpha = 0.5f),
                    center = center
                ),
                startAngle = -90f,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = topLeftOffset,
                size = Size(diameter, diameter),
                style = Stroke(width = strokeWidthPx, cap = StrokeCap.Round)
            )
            
            // Inner decorative ring
            drawCircle(
                color = Color.White.copy(alpha = 0.02f),
                radius = (diameter / 2) - strokeWidthPx,
                center = center,
                style = Stroke(width = 0.5.dp.toPx())
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = if (unit == "V") String.format("%.1f", animatedValue) else String.format("%.0f", animatedValue),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = color,
                    letterSpacing = (-1).sp
                )
            )
            if (unit.isNotEmpty()) {
                Text(
                    text = unit,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextMuted,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                )
            }
        }
    }
}
