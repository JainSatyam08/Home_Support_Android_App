package com.example.homesupport.EMPLOYEE.components.dashboardscreen.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class ComplaintCategory(val label: String, val color: Color, val icon: ImageVector) {
    ELECTRICAL("Electrical", Color(0xFF2F80ED), Icons.Default.Bolt),
    PLUMBING("Plumbing", Color(0xFFFFA726), Icons.Default.WaterDrop),
    CLEANING("Cleaning", Color(0xFF3DBE6C), Icons.Default.CleaningServices),
    APPLIANCE("Appliance", Color(0xFFB57EDC), Icons.Default.HomeRepairService),
    OTHERS("Others", Color(0xFF9FB0CC), Icons.Default.MoreHoriz)
}