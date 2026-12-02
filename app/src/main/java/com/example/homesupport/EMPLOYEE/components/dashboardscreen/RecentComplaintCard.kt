package com.example.homesupport.EMPLOYEE.components.dashboardscreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.Complaint

import com.example.homesupport.ui.theme.BlueG
import com.example.homesupport.ui.theme.CardBorderG
import com.example.homesupport.ui.theme.NavyG
import com.example.homesupport.ui.theme.SubtleTextG

@Composable
fun RecentHeaderG(onViewAll: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("Recent Complaints", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = NavyG, modifier = Modifier.weight(1f))
        Row(Modifier.clickable { onViewAll() }, verticalAlignment = Alignment.CenterVertically) {
            Text("View All", fontSize = 14.sp, color = BlueG)
            Icon(Icons.Default.ChevronRight, null, tint = BlueG)
        }
    }
}


@Composable
fun RecentComplaintsCardG(complaints: List<Complaint>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(BorderStroke(1.dp, CardBorderG), RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp)
    ) {
        complaints.forEachIndexed { index, complaint ->
            ComplaintItemG(complaint)
            // Last item ke baad divider nahi
            if (index != complaints.lastIndex) HorizontalDivider(color = CardBorderG)
        }
    }
}

@Composable
fun ComplaintItemG(complaint: Complaint) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* TODO: navController.navigate("complaint_details/${complaint.id}") */ }
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Category icon
        Box(
            Modifier.size(48.dp).background(complaint.category.color.copy(alpha = 0.12f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(complaint.category.icon, null, tint = complaint.category.color)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(complaint.id, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = NavyG)
            Text(complaint.title, fontSize = 14.sp, color = SubtleTextG)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = SubtleTextG, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(2.dp))
                Text(complaint.location, fontSize = 12.sp, color = SubtleTextG)
            }
        }
        Column(horizontalAlignment = Alignment.End) {
            //PriorityChipG(complaint.priority)
            Spacer(Modifier.height(6.dp))
            Text(complaint.timeAgo, fontSize = 12.sp, color = SubtleTextG)
        }
    }
}

