package com.example.homesupport.EMPLOYEE.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.homesupport.EMPLOYEE.components.BottomBarG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.CategoryCardG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.OverviewHeaderG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.OverviewRowG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.RecentComplaintsCardG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.RecentHeaderG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.TopBarG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.WelcomeCardG
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.CategorySlice
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.Complaint
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.ComplaintCategory
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.OverviewStat
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.StatType
import com.example.homesupport.EMPLOYEE.components.dashboardscreen.data.TimeRange
import com.example.homesupport.EMPLOYEE.viewmodel.DashBoardViewModel
import com.example.homesupport.ui.theme.ScreenBgG
import com.example.homesupport.ui.theme.SubtleTextG






// Category -> donut ka color + complaint list ka icon, dono yahi se


// Donut chart ye list se draw hota hai -> list change hui to chart apne aap change






// Poori screen ki state ek hi jagah
data class DashboardUiState(
    val wardenName: String = "",
    val wardenRole: String = "",
    val hostelName: String = "",
    val hasUnreadNotifications: Boolean = false,
    val selectedRange: TimeRange = TimeRange.LAST_7_DAYS,
    val overview: List<OverviewStat> = emptyList(),
    val categories: List<CategorySlice> = emptyList(),
    val recentComplaints: List<Complaint> = emptyList()
)

// ===================== VIEWMODEL =====================


// ===================== SCREEN =====================
@Composable
fun DashboardScreenG(
    navController: NavController,

    viewModel: DashBoardViewModel = hiltViewModel()
) {
    //val state by viewModel.uiState.collectAsState()

    val isLoadingStats = viewModel.isLoadingStats
    val isLoadingCategories = viewModel.isLoadingServiceType
    val isLoadingComplaints = viewModel.isLoadingRecentService

    val errorStats = viewModel.errorMessageStats
    val errorCategories = viewModel.errorMessageServiceType
    val errorComplaints = viewModel.errorMessageRecentService

    var selectedRange by remember {
        mutableStateOf(TimeRange.LAST_7_DAYS)
    }


    LaunchedEffect(viewModel) {
        viewModel.loadCountStats(selectedRange.days)
        viewModel.loadServiceType()
        viewModel.loadRecentService()
    }

    val stats = viewModel.serviceStats;
    val categories = viewModel.serviceType;
    val complaints = viewModel.recentService





    val overviewStats = stats?.let {
        listOf(
            OverviewStat(StatType.TOTAL, it.total?:0L),
            OverviewStat(StatType.NEW, it.newcount?:0L),
            OverviewStat(StatType.REVIEWED, stats.reviewed?:0L),
            OverviewStat(StatType.COMPLETED, it.completed?:0L),
            OverviewStat(StatType.CANCELLED, it.cancelled?:0L)
        )
    } ?: emptyList()

    val categorySlices = categories?.let {
        listOf(
            CategorySlice(ComplaintCategory.ELECTRICAL, it.electrician?:0L),
            CategorySlice(ComplaintCategory.PLUMBING, it.plumbing?:0L),
            CategorySlice(ComplaintCategory.CLEANING, it.cleaning?:0L),
            CategorySlice(ComplaintCategory.APPLIANCE, it.appliance?:0L)
        )
    } ?: emptyList()

    val recentComplaints = complaints.take(5).map { item ->

        val category = when (item.serviceType.lowercase()) {
            "plumbing" -> ComplaintCategory.PLUMBING
            "electrician", "electrical" -> ComplaintCategory.ELECTRICAL
            "cleaning" -> ComplaintCategory.CLEANING
            "appliance" -> ComplaintCategory.APPLIANCE
            else -> ComplaintCategory.APPLIANCE
        }

        Complaint(
            id = item.bookingId,
            title = item.problemDesc?.takeIf { it.isNotBlank() }
                ?: "No description provided",
            location = listOfNotNull(
                item.location,
                item.roomNo
            ).joinToString(" • ").ifBlank {
                "Location unavailable"
            },
            category = category,
            timeAgo = item.timeCalculated
        )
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
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            TopBarG(
                hasUnread = false,
                onMenuClick = { /* TODO: drawer open */ },
                onBellClick = { /* TODO: navController.navigate("notifications") */ }
            )
            WelcomeCardG("Sir/Ma'am", "Employee", "Hostel")
            OverviewHeaderG(selected = selectedRange,
                onSelect = {range ->
                    selectedRange = range
                    viewModel.loadCountStats(range.days)})

             when {
                 isLoadingStats -> {
                     Box(
                         modifier = Modifier
                             .fillMaxWidth()
                             .height(120.dp),
                         contentAlignment = Alignment.Center
                     ) {
                         CircularProgressIndicator()
                     }
                 }

                 errorStats != null -> {
                     Text(
                         text = errorStats,
                         color = Color.Red,
                         modifier = Modifier.padding(horizontal = 16.dp)

                     )

                     TextButton(
                         onClick = { viewModel.loadCountStats(selectedRange.days) }
                     ) {
                         Text("Retry")
                     }
                 }

                 else -> {
                     OverviewRowG(overviewStats)
                 }
             }
            //OverviewRowG(overviewStats)

             when {
                 isLoadingCategories -> {
                     CircularProgressIndicator(
                         modifier = Modifier.padding(16.dp)

                     )
                 }

                 errorCategories != null -> {
                     Text(
                         text = errorCategories,
                         color = Color.Red
                     )

                     TextButton(onClick = { viewModel.loadServiceType() }) {
                         Text("Retry")
                     }
                 }

                 else -> {
                     CategoryCardG(categorySlices)
                 }
             }
            RecentHeaderG(onViewAll = { navController.navigate("allRecentComplaint") })
             when {
                 isLoadingComplaints -> {
                     CircularProgressIndicator(
                         modifier = Modifier.padding(16.dp)
                     )
                 }

                 errorComplaints != null -> {
                     Text(
                         text = errorComplaints,
                         color = Color.Red
                     )

                     TextButton(onClick = { viewModel.loadRecentService() }) {
                         Text("Retry")
                     }
                 }

                 recentComplaints.isEmpty() -> {
                     Text(
                         text = "No recent complaints found",
                         color = SubtleTextG,
                         modifier = Modifier.padding(16.dp)
                     )
                 }

                 else -> {
                     RecentComplaintsCardG(recentComplaints)
                 }
             }

        }
    }
}



