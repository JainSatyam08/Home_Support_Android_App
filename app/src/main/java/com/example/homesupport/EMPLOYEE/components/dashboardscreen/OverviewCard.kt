package com.example.homesupport.EMPLOYEE.components.dashboardscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.OverviewStat
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.TimeRange
import com.example.homesupport.ui.theme.NavyG
import com.example.homesupport.ui.theme.SubtleTextG


@Composable
fun OverviewHeaderG(selected: TimeRange, onSelect: (TimeRange) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("Overview", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = NavyG, modifier = Modifier.weight(1f))
        Box {
            Row(
                modifier = Modifier.clickable { expanded = true },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(selected.label, fontSize = 14.sp, color = SubtleTextG)
                Icon(Icons.Default.KeyboardArrowDown, null, tint = SubtleTextG)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                TimeRange.values().forEach { range ->
                    DropdownMenuItem(
                        text = { Text(range.label) },
                        onClick = { expanded = false; onSelect(range) }
                    )
                }
            }
        }
    }
}

@Composable
fun OverviewRowG(stats: List<OverviewStat>) {
    // List jitni badi hogi utne cards weight se barabar bat jayenge
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        items(stats) { stat -> StatCardG(stat, modifier = Modifier.width(150.dp)) }
    }
}

@Composable
fun StatCardG(stat: OverviewStat, modifier: Modifier = Modifier) {
    //val isUp = stat.changePercent >= 0
    //val trendColor = if (isUp) Color(0xFF27AE60) else Color(0xFFD32F2F)

    Column(
        modifier = modifier
            .background(stat.type.bg, RoundedCornerShape(16.dp))
            .border(1.dp, stat.type.tint.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
            .padding(10.dp)
    ) {
        Box(
            Modifier.size(38.dp).background(stat.type.tint.copy(alpha = 0.15f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(stat.type.icon, null, tint = stat.type.tint, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.height(10.dp))
        Text(stat.count.toString(), fontSize = 26.sp, fontWeight = FontWeight.Bold, color = NavyG)
        Text(stat.type.label, fontSize = 11.sp, color = SubtleTextG, lineHeight = 14.sp, minLines = 2)
        Spacer(Modifier.height(6.dp))

        //We are not Calculating change Percentage
//        Row(verticalAlignment = Alignment.CenterVertically) {
//            Icon(
//                if (isUp) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward,
//                null, tint = trendColor, modifier = Modifier.size(12.dp)
//            )
//            //Text("${kotlin.math.abs(stat.changePercent)}%", fontSize = 11.sp, color = trendColor, fontWeight = FontWeight.SemiBold)
//        }
//        //Text("vs last week", fontSize = 9.sp, color = SubtleTextG)
    }
}
