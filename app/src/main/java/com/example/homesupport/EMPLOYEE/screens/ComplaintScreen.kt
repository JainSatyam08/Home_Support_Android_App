package com.example.homesupport.EMPLOYEE.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.homesupport.EMPLOYEE.components.BottomBarG
import com.example.homesupport.ui.theme.BlueCl
import com.example.homesupport.ui.theme.BorderCl
import com.example.homesupport.ui.theme.NavyCl
import com.example.homesupport.ui.theme.ScreenBgCl
import com.example.homesupport.ui.theme.SubtleCl

/* ------------------------------------------------------------------ */
/*  Dependencies chahiye:                                              */
/*  - androidx.compose.material:material-icons-extended                */
/*  - androidx.navigation:navigation-compose                           */
/*  - androidx.compose.ui:ui-tooling-preview (preview ke liye)         */
/*  Note: is file ke saare models/composables ke naam alag rakhe hai   */
/*  taaki Dashboard file ke saath same package mai clash na ho.        */
/* ------------------------------------------------------------------ */

// ===================== COLORS =====================


// ===================== MODELS =====================

// Category -> card ke left wale circle ka icon + colors
enum class RowCategory(val icon: ImageVector, val tint: Color, val bg: Color) {
    PLUMBING(Icons.Default.Plumbing, Color(0xFF2F80ED), Color(0xFFE8F1FD)),
    POWER(Icons.Default.Bolt, Color(0xFFF5A623), Color(0xFFFFF3E0)),
    CLEANING(Icons.Default.CleaningServices, Color(0xFF27AE60), Color(0xFFE6F8EE)),
    AC(Icons.Default.AcUnit, Color(0xFF2F80ED), Color(0xFFE8F1FD)),
    ELECTRICAL(Icons.Default.Power, Color(0xFF7C4DDD), Color(0xFFF1EAFF)),
    WASTE(Icons.Default.Delete, Color(0xFF27AE60), Color(0xFFE6F8EE))
}

enum class RowPriority(val label: String, val textColor: Color, val bg: Color) {
    HIGH("High", Color(0xFFD32F2F), Color(0xFFFFE4E4)),
    MEDIUM("Medium", Color(0xFFE67E00), Color(0xFFFFF0D6)),
    LOW("Low", Color(0xFF1E8E3E), Color(0xFFE3F7E8))
}

enum class RowStatus(val label: String, val textColor: Color, val bg: Color) {
    NEW("New", Color(0xFF2F80ED), Color(0xFFE3F0FF)),
    IN_PROGRESS("In Progress", Color(0xFF7C4DDD), Color(0xFFEDE7FF)),
    RESOLVED("Resolved", Color(0xFF1E8E3E), Color(0xFFE3F7E8))
}

// Filter chips: ALL ke saath status wale 3
enum class StatusFilter(val label: String, val status: RowStatus?) {
    ALL("All", null),
    NEW("New", RowStatus.NEW),
    IN_PROGRESS("In Progress", RowStatus.IN_PROGRESS),
    RESOLVED("Resolved", RowStatus.RESOLVED)
}

data class ComplaintRow(
    val id: String,
    val title: String,
    val block: String,
    val room: String?, // common area jaise case mai null
    val dateTime: String,
    val category: RowCategory,
    val priority: RowPriority,
    val status: RowStatus
)

// ===================== DUMMY DATA (hardcoded) =====================
// TODO: baad mai ye list ViewModel / API se replace kar dena
private val dummyComplaintRows = listOf(
    ComplaintRow("#HS-2026-00048", "Water leakage in Room 204", "Block B", "Room 204", "22 Oct 2026, 10:24 AM", RowCategory.PLUMBING, RowPriority.HIGH, RowStatus.NEW),
    ComplaintRow("#HS-2026-00047", "Power issue in Room 312", "Block C", "Room 312", "21 Oct 2026, 06:18 PM", RowCategory.POWER, RowPriority.MEDIUM, RowStatus.IN_PROGRESS),
    ComplaintRow("#HS-2026-00046", "Room cleaning not done", "Block A", "Room 101", "21 Oct 2026, 04:12 PM", RowCategory.CLEANING, RowPriority.LOW, RowStatus.RESOLVED),
    ComplaintRow("#HS-2026-00045", "AC not working in Room 108", "Block B", "Room 108", "21 Oct 2026, 01:45 PM", RowCategory.AC, RowPriority.MEDIUM, RowStatus.IN_PROGRESS),
    ComplaintRow("#HS-2026-00044", "Electrical fault in common area", "Common Area", null, "20 Oct 2026, 11:22 AM", RowCategory.ELECTRICAL, RowPriority.HIGH, RowStatus.NEW),
    ComplaintRow("#HS-2026-00043", "Garbage not collected", "Block C", "Near C Block Gate", "20 Oct 2026, 09:17 AM", RowCategory.WASTE, RowPriority.LOW, RowStatus.NEW)
)

// ===================== SCREEN =====================
@Composable
fun ComplaintsScreenG(navController: NavController) {
    // Local state: search text + selected chip
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(StatusFilter.ALL) }

    val allComplaints = dummyComplaintRows // TODO: yaha real list aayegi

    // Search + chip dono ke hisaab se list filter hoti hai
    val visibleComplaints = allComplaints.filter { c ->
        val statusOk = selectedFilter.status == null || c.status == selectedFilter.status
        val queryOk = query.isBlank() ||
                c.id.contains(query, ignoreCase = true) ||
                c.title.contains(query, ignoreCase = true) ||
                (c.room?.contains(query, ignoreCase = true) ?: false)
        statusOk && queryOk
    }

    Scaffold(
        containerColor = ScreenBgCl,
        bottomBar = { BottomBarG(navController) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: navController.navigate("add_complaint") */ },
                containerColor = BlueCl,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add complaint")
            }
        }
    ) { padding ->
        // Poori screen scrollable
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ComplaintsTopBarG(
                onMenuClick = { /* TODO: drawer open */ },
                onBellClick = { /* TODO: navController.navigate("notifications") */ }
            )
            ComplaintsSearchBarG(query) { query = it }
            FilterChipsRowG(
                allComplaints = allComplaints,
                selected = selectedFilter,
                onSelect = { selectedFilter = it }
            )

            if (visibleComplaints.isEmpty()) {
                EmptyStateG()
            } else {
                visibleComplaints.forEach { complaint ->
                    ComplaintCardG(
                        complaint = complaint,
                        onClick = { /* TODO: navController.navigate("complaint_details/${complaint.id}") */ }
                    )
                }
            }

            // FAB ke neeche last card chhup na jaye
            Spacer(Modifier.height(72.dp))
        }
    }
}

// ===================== TOP BAR =====================
@Composable
fun ComplaintsTopBarG(onMenuClick: () -> Unit, onBellClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = NavyCl)
        }
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text("Complaints", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavyCl)
            Text("Manage and track all hostel complaints", fontSize = 12.sp, color = SubtleCl)
        }
        // Bell + red dot
        Box {
            IconButton(onClick = onBellClick) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = NavyCl)
            }
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 10.dp, end = 10.dp)
                    .size(9.dp)
                    .background(Color.Red, CircleShape)
            )
        }
    }
}

// ===================== SEARCH =====================
@Composable
fun ComplaintsSearchBarG(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(50),
        leadingIcon = { Icon(Icons.Default.Search, null, tint = BlueCl) },
        placeholder = { Text("Search by Complaint ID, Title or Room No.", fontSize = 14.sp, color = SubtleCl) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BlueCl,
            unfocusedBorderColor = BorderCl,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color(0xFFF3F7FE)
        )
    )
}

// ===================== FILTER CHIPS =====================
@Composable
fun FilterChipsRowG(
    allComplaints: List<ComplaintRow>,
    selected: StatusFilter,
    onSelect: (StatusFilter) -> Unit
) {
    // Chips ke count list se calculate hote hai (real data aaya to apne aap sahi honge)
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatusFilter.values().forEach { filter ->
            val count = if (filter.status == null) allComplaints.size
            else allComplaints.count { it.status == filter.status }

            FilterChipG(
                text = "${filter.label} ($count)",
                isSelected = filter == selected,
                onClick = { onSelect(filter) }
            )
        }
    }
}

@Composable
fun FilterChipG(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = if (isSelected) Color.White else SubtleCl,
        modifier = Modifier
            .background(if (isSelected) BlueCl else Color(0xFFF3F7FE), RoundedCornerShape(50))
            .border(1.dp, if (isSelected) BlueCl else BorderCl, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 10.dp)
    )
}

// ===================== COMPLAINT CARD =====================
@Composable
fun ComplaintCardG(complaint: ComplaintRow, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, BorderCl, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Category icon
        Box(
            Modifier.size(52.dp).background(complaint.category.bg, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(complaint.category.icon, null, tint = complaint.category.tint, modifier = Modifier.size(26.dp))
        }
        Spacer(Modifier.width(12.dp))

        // Middle: id, title, location, date
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(complaint.id, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = NavyCl)
            Text(complaint.title, fontSize = 14.sp, color = NavyCl)
            ComplaintMetaRowG(
                icon = Icons.Default.LocationOn,
                text = listOfNotNull(complaint.block, complaint.room).joinToString("  •  ")
            )
            ComplaintMetaRowG(icon = Icons.Default.CalendarToday, text = complaint.dateTime)
        }

        Spacer(Modifier.width(8.dp))

        // Right: priority + status chips
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            TagChipG(complaint.priority.label, complaint.priority.textColor, complaint.priority.bg)
            TagChipG(complaint.status.label, complaint.status.textColor, complaint.status.bg)
        }
        Icon(Icons.Default.ChevronRight, null, tint = NavyCl)
    }
}

// Icon + chhota text (location / date wali rows)
@Composable
fun ComplaintMetaRowG(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = SubtleCl, modifier = Modifier.size(14.dp))
        Spacer(Modifier.width(4.dp))
        Text(text, fontSize = 12.sp, color = SubtleCl)
    }
}

// Priority aur status dono ke liye same pill
@Composable
fun TagChipG(text: String, textColor: Color, bgColor: Color) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = textColor,
        modifier = Modifier
            .background(bgColor, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

@Composable
fun EmptyStateG() {
    Box(Modifier.fillMaxWidth().padding(vertical = 48.dp), contentAlignment = Alignment.Center) {
        Text("No complaints found", fontSize = 14.sp, color = SubtleCl)
    }
}

// ===================== BOTTOM BAR =====================


// ===================== PREVIEW =====================
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ComplaintsScreenPreview() {
    MaterialTheme {
        ComplaintsScreenG(navController = rememberNavController())
    }
}