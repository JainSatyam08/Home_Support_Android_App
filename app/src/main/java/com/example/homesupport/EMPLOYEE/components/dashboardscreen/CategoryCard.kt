package com.example.homesupport.EMPLOYEE.components.dashboardscreen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.CategorySlice
import com.example.homesupport.ui.theme.CardBorderG
import com.example.homesupport.ui.theme.NavyG
import com.example.homesupport.ui.theme.SubtleTextG

import kotlin.collections.forEach

@Composable
fun CategoryCardG(slices: List<CategorySlice>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, CardBorderG, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text("Complaints by Category", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = NavyG)
        Spacer(Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            DonutChartG(slices, Modifier.size(150.dp))
            Spacer(Modifier.width(20.dp))
            CategoryLegendG(slices, Modifier.weight(1f))
        }
    }
}

// Dynamic donut: har slice ka angle = count / total * 360, data change hote hi re-animate hota hai
@Composable
fun DonutChartG(slices: List<CategorySlice>, modifier: Modifier = Modifier) {
    val total = slices.sumOf { it.count }

    // 0 -> 1 animation, slices change hone par dobara chalta hai
    val progress = remember { Animatable(0f) }
    LaunchedEffect(slices) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(durationMillis = 800))
    }

    Box(modifier, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val strokeWidth = size.minDimension * 0.2f
            val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
            val topLeft = Offset(strokeWidth / 2, strokeWidth / 2)

            if (total == 0L) {
                // Data nahi hai to grey ring
                drawArc(Color(0xFFE3EAF6), 0f, 360f, false, topLeft, arcSize, style = Stroke(strokeWidth))
                return@Canvas
            }

            val gap = if (slices.size > 1) 2f else 0f // slices ke beech chhota gap
            var startAngle = -90f
            slices.forEach { slice ->
                val sweep = slice.count.toFloat() / total * 360f * progress.value
                drawArc(
                    color = slice.category.color,
                    startAngle = startAngle,
                    sweepAngle = (sweep - gap).coerceAtLeast(0f),
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                )
                startAngle += sweep
            }
        }
        // Center me total (sum of counts)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(total.toString(), fontSize = 24.sp, fontWeight = FontWeight.Bold, color = NavyG)
            Text("Total", fontSize = 12.sp, color = SubtleTextG)
        }
    }
}

@Composable
fun CategoryLegendG(slices: List<CategorySlice>, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        slices.forEach { slice ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(10.dp).background(slice.category.color, CircleShape))
                Spacer(Modifier.width(8.dp))
                Text(slice.category.label, fontSize = 14.sp, color = SubtleTextG, modifier = Modifier.weight(1f))
                Text(slice.count.toString(), fontSize = 14.sp, color = SubtleTextG)
            }
        }
    }
}