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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.homesupport.EMPLOYEE.components.BottomBarG
import com.example.homesupport.EMPLOYEE.dto.AllEmployeeDTO
import com.example.homesupport.EMPLOYEE.viewmodel.AllEmployeeViewModel
import com.example.homesupport.ui.theme.BlueSt
import com.example.homesupport.ui.theme.BorderSt
import com.example.homesupport.ui.theme.NavySt
import com.example.homesupport.ui.theme.ScreenBgSt
import com.example.homesupport.ui.theme.SubtleSt

/* ------------------------------------------------------------------ */
/*  Dependencies chahiye:                                              */
/*  - androidx.compose.material:material-icons-extended                */
/*  - androidx.navigation:navigation-compose                           */
/*  - androidx.compose.ui:ui-tooling-preview (preview ke liye)         */
/*  Note: naam "St" suffix se alag rakhe hai taaki baaki screens ke    */
/*  saath same package mai clash na ho.                                */
/* ------------------------------------------------------------------ */

// ===================== COLORS =====================


// ===================== MODELS =====================

enum class StaffRole(val label: String) {
    WARDEN("Warden"),
    MAINTENANCE("Maintenance Staff"),
    HELPER("Helper"),
    CLEANER("Cleaner")
}

enum class StaffStatus(val label: String, val textColor: Color, val bg: Color) {
    ACTIVE("Active", Color(0xFF1E8E3E), Color(0xFFE3F7E8)),
    ON_LEAVE("On Leave", Color(0xFF2F80ED), Color(0xFFE3F0FF)),
    INACTIVE("Inactive", Color(0xFF5B6B8C), Color(0xFFEAEEF5))
}

// Filter chips -> roles null hai to sab dikhega.
// Helpers chip mai Helper + Cleaner dono count hote hai (image ke hisaab se)
enum class StaffFilter(val label: String, val roles: Set<StaffRole>?) {
    ALL("All", null),
    WARDENS("Wardens", setOf(StaffRole.WARDEN)),
    HELPERS("Helpers", setOf(StaffRole.HELPER, StaffRole.CLEANER)),
    MAINTENANCE("Maintenance", setOf(StaffRole.MAINTENANCE))
}

data class StaffMember(
    val empId: String,
    val name: String,
    val role: StaffRole,
    val email: String,
    val phone: String,
    val status: StaffStatus
)

// ===================== DUMMY DATA (hardcoded) =====================
// TODO: baad mai ye list ViewModel / API se replace kar dena
private val dummyStaff = listOf(
    StaffMember("EMP-001", "Rahul Verma", StaffRole.WARDEN, "rahul.verma@hostel.edu", "+91 98765 43210", StaffStatus.ACTIVE),
    StaffMember("EMP-002", "Priya Singh", StaffRole.WARDEN, "priya.singh@hostel.edu", "+91 87654 32109", StaffStatus.ACTIVE),
    StaffMember("EMP-003", "Amit Kumar", StaffRole.MAINTENANCE, "amit.kumar@hostel.edu", "+91 91234 56789", StaffStatus.ACTIVE),
    StaffMember("EMP-004", "Suresh Yadav", StaffRole.HELPER, "suresh.yadav@hostel.edu", "+91 99887 66543", StaffStatus.ON_LEAVE),
    StaffMember("EMP-005", "Neha Gupta", StaffRole.CLEANER, "neha.gupta@hostel.edu", "+91 94567 81234", StaffStatus.ACTIVE),
    StaffMember("EMP-006", "Rohit Sharma", StaffRole.MAINTENANCE, "rohit.sharma@hostel.edu", "+91 99876 54321", StaffStatus.INACTIVE)
)

// ===================== SCREEN =====================
@Composable
fun StaffScreenG(navController: NavController,
                 viewModel: AllEmployeeViewModel = hiltViewModel()) {
    // Local state: search text + selected chip
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(StaffFilter.ALL) }

    LaunchedEffect(Unit) { viewModel.getAllEmployee() }

    val allStaff = remember(viewModel.allEmployee) {
        viewModel.allEmployee.map { it.toStaffMember() }
    }
    // Search + chip dono ke hisaab se list filter hoti hai
    val visibleStaff = allStaff.filter { s ->
        val roleOk = selectedFilter.roles == null || s.role in selectedFilter.roles!!
        val queryOk = query.isBlank() ||
                s.name.contains(query, ignoreCase = true) ||
                s.email.contains(query, ignoreCase = true) ||
                s.role.label.contains(query, ignoreCase = true) ||
                s.empId.contains(query, ignoreCase = true)
        roleOk && queryOk
    }

    Scaffold(
        containerColor = ScreenBgSt,
        bottomBar = { BottomBarG(navController) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {  navController.navigate("emp_add_employee")  },
                containerColor = BlueSt,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add staff")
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
            StaffTopBarG(
                onMenuClick = { /* TODO: drawer open */ },
                onBellClick = { /* TODO: navController.navigate("notifications") */ },
                onProfileClick = { /* TODO: navController.navigate("profile") */ }
            )
            StaffSearchBarG(query) { query = it }
            StaffFilterChipsRowG(
                allStaff = allStaff,
                selected = selectedFilter,
                onSelect = { selectedFilter = it }
            )

            when {
                viewModel.isLoading -> Box(Modifier.fillMaxWidth().padding(vertical = 48.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = BlueSt)
                }
                viewModel.errorMessage != null -> Box(Modifier.fillMaxWidth().padding(vertical = 48.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(viewModel.errorMessage!!, color = Color.Red, fontSize = 14.sp)
                        TextButton(onClick = { viewModel.getAllEmployee() }) { Text("Retry") }
                    }
                }
                visibleStaff.isEmpty() -> StaffEmptyStateG()
                else -> visibleStaff.forEach { member ->
                    StaffCardG(member = member, onClick = { })
                }
            }

            // FAB ke neeche last card chhup na jaye
            Spacer(Modifier.height(72.dp))
        }
    }
}
private fun AllEmployeeDTO.toStaffMember() = StaffMember(
    empId = emp_id,
    name = emp_name,
    role = StaffRole.values().firstOrNull {
        it.name.equals(role.trim().replace(" ", "_"), ignoreCase = true) ||
                it.label.equals(role.trim(), ignoreCase = true)
    } ?: StaffRole.HELPER,
    email = email,
    phone = phone,
    status = StaffStatus.ACTIVE
)
// ===================== TOP BAR =====================
@Composable
fun StaffTopBarG(onMenuClick: () -> Unit, onBellClick: () -> Unit, onProfileClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = NavySt)
        }
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text("Staff", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavySt)
            Text("Manage and monitor hostel staff", fontSize = 12.sp, color = SubtleSt)
        }
        // Bell + red dot
        Box {
            IconButton(onClick = onBellClick) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = NavySt)
            }
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 10.dp, end = 10.dp)
                    .size(9.dp)
                    .background(Color.Red, CircleShape)
            )
        }
        // Profile avatar
        Box(
            Modifier
                .size(44.dp)
                .background(Color(0xFFE3F0FF), CircleShape)
                .clickable { onProfileClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, null, tint = Color(0xFF1E4DB7), modifier = Modifier.size(26.dp))
        }
    }
}

// ===================== SEARCH =====================
@Composable
fun StaffSearchBarG(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(50),
        leadingIcon = { Icon(Icons.Default.Search, null, tint = BlueSt) },
        placeholder = { Text("Search by Name, Email, Role or ID...", fontSize = 14.sp, color = SubtleSt) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BlueSt,
            unfocusedBorderColor = BorderSt,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color(0xFFF3F7FE)
        )
    )
}

// ===================== FILTER CHIPS =====================
@Composable
fun StaffFilterChipsRowG(
    allStaff: List<StaffMember>,
    selected: StaffFilter,
    onSelect: (StaffFilter) -> Unit
) {
    // Chips ke count list se calculate hote hai (real data aaya to apne aap sahi honge)
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StaffFilter.values().forEach { filter ->
            val count = if (filter.roles == null) allStaff.size
            else allStaff.count { it.role in filter.roles }

            StaffFilterChipG(
                text = "${filter.label} ($count)",
                isSelected = filter == selected,
                onClick = { onSelect(filter) }
            )
        }
    }
}

@Composable
fun StaffFilterChipG(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = if (isSelected) Color.White else SubtleSt,
        modifier = Modifier
            .background(if (isSelected) BlueSt else Color(0xFFF3F7FE), RoundedCornerShape(50))
            .border(1.dp, if (isSelected) BlueSt else BorderSt, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 10.dp)
    )
}

// ===================== STAFF CARD =====================
@Composable
fun StaffCardG(member: StaffMember, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, BorderSt, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StaffAvatarG()
        Spacer(Modifier.width(12.dp))

        // Middle: name, role, email, phone
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(member.name, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = NavySt)
            Text(member.role.label, fontSize = 13.sp, color = SubtleSt)
            StaffInfoRowG(Icons.Default.Email, member.email)
            StaffInfoRowG(Icons.Default.Phone, member.phone)
        }

        Spacer(Modifier.width(8.dp))

        // Right: status chip + emp id
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            StaffTagChipG(member.status.label, member.status.textColor, member.status.bg)
            Text(member.empId, fontSize = 12.sp, color = SubtleSt)
        }
        Icon(Icons.Default.ChevronRight, null, tint = NavySt)
    }
}

// Photo ki jagah Person icon wala circle
// TODO: photo URL aaye to yaha Coil ka AsyncImage laga dena
@Composable
fun StaffAvatarG() {
    Box(
        Modifier
            .size(60.dp)
            .background(Color(0xFFE3F0FF), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.Person, null, tint = BlueSt, modifier = Modifier.size(34.dp))
    }
}

// Icon + chhota text (email / phone wali rows)
@Composable
fun StaffInfoRowG(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = SubtleSt, modifier = Modifier.size(14.dp))
        Spacer(Modifier.width(6.dp))
        Text(text, fontSize = 12.sp, color = SubtleSt)
    }
}

@Composable
fun StaffTagChipG(text: String, textColor: Color, bgColor: Color) {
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
fun StaffEmptyStateG() {
    Box(Modifier.fillMaxWidth().padding(vertical = 48.dp), contentAlignment = Alignment.Center) {
        Text("No staff found", fontSize = 14.sp, color = SubtleSt)
    }
}

// ===================== BOTTOM BAR =====================

// ===================== PREVIEW =====================
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StaffScreenPreview() {
    MaterialTheme {
        StaffScreenG(navController = rememberNavController())
    }
}