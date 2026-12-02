package com.example.homesupport.EMPLOYEE.components.dashboardscreen.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class StatType(
    val label: String,
    val icon: ImageVector,
    val tint: Color,
    val bg: Color
) {
    TOTAL("Total Complaints", Icons.Default.Description,
        Color(0xFF2F80ED), Color(0xFFEFF5FF)),

    NEW("New Complaints", Icons.Default.Schedule,
        Color(0xFFF2994A), Color(0xFFFFF7EC)),

    REVIEWED("Reviewed", Icons.Default.Visibility,
        Color(0xFF8B5CF6), Color(0xFFF5F0FF)),

    COMPLETED("Completed", Icons.Default.CheckCircle,
        Color(0xFF27AE60), Color(0xFFEDFAF3)),

    CANCELLED("Cancelled", Icons.Default.Cancel,
        Color(0xFFD32F2F), Color(0xFFFFEEEE))
}
