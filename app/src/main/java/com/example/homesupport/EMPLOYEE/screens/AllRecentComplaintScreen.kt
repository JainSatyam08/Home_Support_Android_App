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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.homesupport.EMPLOYEE.components.BottomBarG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.RecentComplaintsCardG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.Complaint
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.ComplaintCategory
import com.example.homesupport.EMPLOYEE.viewmodel.DashBoardViewModel
import com.example.homesupport.ui.theme.BlueG
import com.example.homesupport.ui.theme.CardBorderG
import com.example.homesupport.ui.theme.NavyG
import com.example.homesupport.ui.theme.ScreenBgG
import com.example.homesupport.ui.theme.SubtleTextG

// ===================== SCREEN =====================
// Dashboard ke "View All" se yahi screen khulegi (route: "emp_complaints")
@Composable
fun AllRecentComplaintScreenG(
    navController: NavController,
    viewModel: DashBoardViewModel = hiltViewModel()
) {
    val isLoading = viewModel.isLoadingRecentService
    val error = viewModel.errorMessageRecentService
    val items = viewModel.recentService

    // Local UI state: search text + selected category chip (null = All)
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<ComplaintCategory?>(null) }

    // hiltViewModel() har destination ka apna instance deta hai, isliye yaha bhi load call zaroori hai
    LaunchedEffect(viewModel) {
        viewModel.loadRecentService()
    }

    // Backend item -> UI Complaint (dashboard jaisa hi mapping, bas take(5) nahi hai, saari aayengi)
    val allComplaints = items.map { item ->
        val category = when (item.serviceType.lowercase()) {
            "plumbing" -> ComplaintCategory.PLUMBING
            "electrician", "electrical" -> ComplaintCategory.ELECTRICAL
            "cleaning" -> ComplaintCategory.CLEANING
            "appliance" -> ComplaintCategory.APPLIANCE
            else -> ComplaintCategory.APPLIANCE
        }
        Complaint(
            id = item.bookingId,
            title = item.problemDesc?.takeIf { it.isNotBlank() } ?: "No description provided",
            location = listOfNotNull(item.location, item.roomNo)
                .joinToString(" • ")
                .ifBlank { "Location unavailable" },
            category = category,
            timeAgo = item.timeCalculated
        )
    }

    // Search + category chip dono ke hisaab se filter
    val visibleComplaints = allComplaints.filter { c ->
        val categoryOk = selectedCategory == null || c.category == selectedCategory
        val queryOk = query.isBlank() ||
                c.id.contains(query, ignoreCase = true) ||
                c.title.contains(query, ignoreCase = true) ||
                c.location.contains(query, ignoreCase = true)
        categoryOk && queryOk
    }

    Scaffold(
        containerColor = ScreenBgG,
        bottomBar = { BottomBarG(navController) }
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
            AllComplaintsTopBarG(
                onMenuClick = { /* TODO: drawer open */ },
                onBellClick = { /* TODO: navController.navigate("notifications") */ }
            )
            AllComplaintsSearchBarG(query) { query = it }

            // Chips tabhi dikhao jab data aa chuka ho
            if (allComplaints.isNotEmpty()) {
                AllComplaintsChipsRowG(
                    allComplaints = allComplaints,
                    selected = selectedCategory,
                    onSelect = { selectedCategory = it }
                )
            }

            when {
                isLoading -> {
                    Box(Modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                error != null -> {
                    Text(text = error, color = Color.Red)
                    TextButton(onClick = { viewModel.loadRecentService() }) { Text("Retry") }
                }

                visibleComplaints.isEmpty() -> {
                    Box(Modifier.fillMaxWidth().padding(vertical = 48.dp), contentAlignment = Alignment.Center) {
                        Text("No complaints found", fontSize = 14.sp, color = SubtleTextG)
                    }
                }

                else -> {
                    // Dashboard wala hi list card reuse ho raha hai
                    RecentComplaintsCardG(visibleComplaints)
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

// ===================== TOP BAR =====================
@Composable
fun AllComplaintsTopBarG(onMenuClick: () -> Unit, onBellClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = NavyG)
        }
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text("Complaints", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavyG)
            Text("Manage and track all hostel complaints", fontSize = 12.sp, color = SubtleTextG)
        }
        IconButton(onClick = onBellClick) {
            Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = NavyG)
        }
    }
}

// ===================== SEARCH =====================
@Composable
fun AllComplaintsSearchBarG(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(50),
        leadingIcon = { Icon(Icons.Default.Search, null, tint = BlueG) },
        placeholder = { Text("Search by Complaint ID, Title or Room No.", fontSize = 14.sp, color = SubtleTextG) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BlueG,
            unfocusedBorderColor = CardBorderG,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color(0xFFF3F7FE)
        )
    )
}

// ===================== CATEGORY CHIPS =====================
// Status/priority backend se nahi aa raha, isliye chips category pe bane hai.
// Sirf wahi categories dikhti hai jo data mai present hai, count list se calculate hota hai.
@Composable
fun AllComplaintsChipsRowG(
    allComplaints: List<Complaint>,
    selected: ComplaintCategory?,
    onSelect: (ComplaintCategory?) -> Unit
) {
    val presentCategories = ComplaintCategory.values().filter { cat ->
        allComplaints.any { it.category == cat }
    }

    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        AllComplaintsChipG(
            text = "All (${allComplaints.size})",
            isSelected = selected == null,
            onClick = { onSelect(null) }
        )
        presentCategories.forEach { cat ->
            AllComplaintsChipG(
                text = "${cat.label} (${allComplaints.count { it.category == cat }})",
                isSelected = selected == cat,
                onClick = { onSelect(cat) }
            )
        }
    }
}

@Composable
fun AllComplaintsChipG(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = if (isSelected) Color.White else SubtleTextG,
        modifier = Modifier
            .background(if (isSelected) BlueG else Color(0xFFF3F7FE), RoundedCornerShape(50))
            .border(1.dp, if (isSelected) BlueG else CardBorderG, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 10.dp)
    )
}