package com.example.homesupport.EMPLOYEE.components.dashboardscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homesupport.ui.theme.NavyG
import com.example.homesupport.ui.theme.SubtleTextG


@Composable
fun WelcomeCardG(name: String, role: String, hostel: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFE8F1FD), RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("👋", fontSize = 28.sp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text("Good Morning,", fontSize = 14.sp, color = NavyG) // TODO: time ke hisaab se Morning/Afternoon/Evening
            Text("$name", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavyG)
            Text("$role  •  $hostel", fontSize = 13.sp, color = SubtleTextG)
        }
        // Profile avatar
        Box(
            Modifier
                .size(56.dp)
                .background(Color.White, CircleShape)
                .border(2.dp, Color(0xFFD6E4FA), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, null, tint = Color(0xFF1E4DB7), modifier = Modifier.size(30.dp))
        }
    }
}
