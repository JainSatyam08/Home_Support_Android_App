package com.example.homesupport.EMPLOYEE.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import com.example.homesupport.ui.theme.BluePf
import com.example.homesupport.ui.theme.BorderPf
import com.example.homesupport.ui.theme.NavyPf
import com.example.homesupport.ui.theme.RedPf
import com.example.homesupport.ui.theme.ScreenBgPf
import com.example.homesupport.ui.theme.SoftBluePf
import com.example.homesupport.ui.theme.SubtlePf


// ===================== MODELS =====================

data class ProfileInfo(
    val name: String,
    val role: String,
    val email: String,
    val phone: String,
    val hostel: String,
    val isActive: Boolean
)

data class ProfileMenuItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: String
)

// ===================== DUMMY DATA (hardcoded) =====================
// TODO: baad mai ye sab ViewModel / API se replace kar dena
private val dummyProfile = ProfileInfo(
    name = "Rohit Sharma",
    role = "Warden",
    email = "rohit.sharma@hostel.edu",
    phone = "+91 99876 54321",
    hostel = "Boys Hostel – Block C",
    isActive = true
)

// Menu ke 5 options -> list badal ke options add/remove kar sakta hai
private val dummyMenuItems = listOf(
    ProfileMenuItem("Personal Information", "View and update your personal details", Icons.Default.Person, "personal_info"),
    ProfileMenuItem("Security", "Change password and manage security", Icons.Default.Security, "security"),
    ProfileMenuItem("Notifications", "Manage notification preferences", Icons.Default.Notifications, "notification_settings"),
    ProfileMenuItem("App Settings", "Theme, language and other preferences", Icons.Default.Settings, "app_settings"),
    ProfileMenuItem("About", "App version and terms of use", Icons.Default.Info, "about")
)

// ===================== SCREEN =====================
@Composable
fun ProfileScreenG(navController: NavController) {
    val profile = dummyProfile // TODO: yaha real profile aayegi

    Scaffold(
        containerColor = ScreenBgPf,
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
            ProfileTopBarG(
                onMenuClick = { /* TODO: drawer open */ },
                onBellClick = { /* TODO: navController.navigate("notifications") */ }
            )
            ProfileHeaderCardG(profile)
            HostelManagedCardG(
                hostel = profile.hostel,
                onClick = { /* TODO: navController.navigate("hostel_details") */ }
            )
            ProfileMenuCardG(
                items = dummyMenuItems,
                onItemClick = { item -> /* TODO: navController.navigate(item.route) */ }
            )
            LogoutCardG(
                onClick = { /* TODO: session clear + navController.navigate("login") { popUpTo(0) } */ }
            )
        }
    }
}

// ===================== TOP BAR =====================
@Composable
fun ProfileTopBarG(onMenuClick: () -> Unit, onBellClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = NavyPf)
        }
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text("Profile", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavyPf)
            Text("Your account and settings", fontSize = 12.sp, color = SubtlePf)
        }
        // Bell + red dot
        Box {
            IconButton(onClick = onBellClick) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = NavyPf)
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

// ===================== PROFILE HEADER CARD =====================
@Composable
fun ProfileHeaderCardG(profile: ProfileInfo) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(SoftBluePf, RoundedCornerShape(20.dp))
            .border(1.dp, BorderPf, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            ProfileAvatarG()
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(profile.name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = NavyPf)
                Text(profile.role, fontSize = 15.sp, color = SubtlePf)
                ProfileInfoRowG(Icons.Default.Email, profile.email)
                ProfileInfoRowG(Icons.Default.Phone, profile.phone)
                ProfileInfoRowG(Icons.Default.Business, profile.hostel)
            }
        }
        // Active chip top-right mai
        ProfileStatusChipG(
            isActive = profile.isActive,
            modifier = Modifier.align(Alignment.TopEnd)
        )
    }
}

// Photo ki jagah Person icon wala circle
// TODO: photo URL aaye to yaha Coil ka AsyncImage laga dena
@Composable
fun ProfileAvatarG() {
    Box(
        Modifier
            .size(84.dp)
            .background(Color.White, CircleShape)
            .border(2.dp, Color(0xFFD6E4FA), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.Person, null, tint = BluePf, modifier = Modifier.size(48.dp))
    }
}

@Composable
fun ProfileInfoRowG(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = SubtlePf, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 13.sp, color = SubtlePf)
    }
}

@Composable
fun ProfileStatusChipG(isActive: Boolean, modifier: Modifier = Modifier) {
    val color = if (isActive) Color(0xFF1E8E3E) else SubtlePf
    val bg = if (isActive) Color(0xFFE3F7E8) else Color(0xFFEAEEF5)

    Row(
        modifier = modifier
            .background(bg, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(7.dp).background(color, CircleShape))
        Spacer(Modifier.width(6.dp))
        Text(if (isActive) "Active" else "Inactive", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = color)
    }
}

// ===================== HOSTEL MANAGED CARD =====================
@Composable
fun HostelManagedCardG(hostel: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SoftBluePf, RoundedCornerShape(16.dp))
            .border(1.dp, BorderPf, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileIconCircleG(Icons.Default.Business, BluePf, Color.White)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text("Hostel Managed", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = NavyPf)
            Text(hostel, fontSize = 13.sp, color = SubtlePf)
        }
        Icon(Icons.Default.ChevronRight, null, tint = NavyPf)
    }
}

// ===================== MENU CARD =====================
@Composable
fun ProfileMenuCardG(items: List<ProfileMenuItem>, onItemClick: (ProfileMenuItem) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, BorderPf, RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp)
    ) {
        items.forEachIndexed { index, item ->
            ProfileMenuRowG(item, onClick = { onItemClick(item) })
            // Last item ke baad divider nahi
            if (index != items.lastIndex) HorizontalDivider(color = BorderPf)
        }
    }
}

@Composable
fun ProfileMenuRowG(item: ProfileMenuItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileIconCircleG(item.icon, BluePf, SoftBluePf)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(item.title, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = NavyPf)
            Text(item.subtitle, fontSize = 12.sp, color = SubtlePf)
        }
        Icon(Icons.Default.ChevronRight, null, tint = NavyPf)
    }
}

// ===================== LOGOUT =====================
@Composable
fun LogoutCardG(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF0F0), RoundedCornerShape(16.dp))
            .border(1.dp, Color(0xFFFFD9D9), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileIconCircleG(Icons.Default.Logout, RedPf, Color.White)
        Spacer(Modifier.width(14.dp))
        Text("Logout", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = RedPf, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, null, tint = RedPf)
    }
}

// Menu / hostel / logout teeno ka same icon circle
@Composable
fun ProfileIconCircleG(icon: ImageVector, tint: Color, bg: Color) {
    Box(
        Modifier.size(46.dp).background(bg, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, null, tint = tint, modifier = Modifier.size(24.dp))
    }
}

// ===================== BOTTOM BAR =====================


// ===================== PREVIEW =====================
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    MaterialTheme {
        ProfileScreenG(navController = rememberNavController())
    }
}