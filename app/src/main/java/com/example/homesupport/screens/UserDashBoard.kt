package com.example.homesupport.screens

//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxHeight
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.offset
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
//import androidx.compose.material.icons.filled.Build
//import androidx.compose.material.icons.filled.LocationOn
//import androidx.compose.material.icons.outlined.Notifications
//import androidx.compose.material3.Icon
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Surface
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.vector.ImageVector
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavHostController
//import com.example.homesupport.components.UserDashBoard.BottomBar
//import com.example.homesupport.components.UserDashBoard.DashboardHeader
//
//import com.example.homesupport.components.UserDashBoard.LocationBar
//import com.example.homesupport.components.UserDashBoard.ServiceGrid
//import com.example.homesupport.components.UserDashBoard.ServiceSearchBar
//import com.example.homesupport.components.UserDashBoard.SpecialFeatureCard
//import com.example.homesupport.components.myrequestdetail.RequestDetailsBottomBar
//import com.example.homesupport.components.myrequestdetail.RequestDetailsTopBar
//import com.example.homesupport.location.LocationData
//import com.example.homesupport.location.LocationManager
//import com.example.homesupport.location.getAddressFromLocation
//import com.example.homesupport.location.getCurrentLocation
//import com.example.homesupport.permission.LocationPermissionHandler
//import com.example.homesupport.ui.theme.BackgroundCream
//import com.example.homesupport.ui.theme.BlueDeep
//import com.example.homesupport.ui.theme.BlueTop
//
//@Composable
//fun UserDashboard(nav: NavHostController,
//                  locationData: LocationData) {
//    DashboardContent(nav = nav, modifier = Modifier,locationData=locationData)
//}
//
//@Composable
//fun DashboardContent(
//    nav: NavHostController,
//    modifier: Modifier,
//    locationData: LocationData
//) {
//
//
//
//
//        Box(modifier = modifier.fillMaxSize()) {
//            // 1. Dashboard Header at the top layer background
//            DashboardHeader()
//
//
//
//            // 2. Main content Column
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(top = 70.dp) // Adjust based on header height
//            ) {
//
//
//
//                // Location Bar - Spans full width
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//
//                ) {
//                    LocationBar(locationData.address)
//                }
//
//                Spacer(modifier = Modifier.height(10.dp)) // Added space after LocationBar
//
//                // The rest of the content with white background starting here
//                LazyColumn(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .weight(1f)
//                        .offset(y = (-29).dp) // Reduced negative offset to move section down
//                        .background(
//                            Color.White,
//                            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
//                        )
//                        .padding(top = 25.dp) // Increased top padding to move search bar down
//                ) {
//                    item {
//                        ServiceSearchBar()
//                        Spacer(modifier = Modifier.height(12.dp))
//
//                    }
//
//
//                    item {
//                        ServiceGrid(navController = nav)
//                        //Spacer(modifier = Modifier.height(12.dp))
//                    }
//
//                    item {
//                        SpecialFeatureCard(
//                            title = "Quick Electrician",
//                            description = "Get electrician within 30 minutes",
//                            icon = Icons.Default.Build,
//                            onClick = {
//                                // Navigate or open screen
//                            }
//                        )
//                    }
//
//                }
//
//                    //Spacer(modifier = Modifier.height(12.dp))
//                BottomBar(nav)
//
//            }
//        //}
//    }
//}
//
//
//// ---------------------------------------------------------------------------
//// COLORS
//// ---------------------------------------------------------------------------
//
//
//
//
//// ---------------------------------------------------------------------------
//// MAIN SCREEN - only NavHostController is passed in
//// ---------------------------------------------------------------------------



import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Canvas
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.homesupport.components.UserDashBoard.BottomBar

// ---------------------------------------------------------------------------
// COLORS (is file ke andar hi, chaho toh ui/theme mein shift kar lena)
// ---------------------------------------------------------------------------
private val ScreenBg = Color(0xFFF7F9FF)
private val BrandBlue = Color(0xFF3D3BF3)
private val TextDark = Color(0xFF14142B)
private val TextGrey = Color(0xFF6E7191)

// ---------------------------------------------------------------------------
// STATS ka data model (abhi hardcoded, baad mein API se aa sakta hai)
// ---------------------------------------------------------------------------
private data class StatItemG(
    val value: String,
    val label: String,
    val delta: String,          // e.g. "+33%"
    val isPositive: Boolean?,   // true = up, false = down, null = neutral
    val bg: Color,              // card ka pastel background
    val accent: Color,          // icon circle + sparkline colour
    val icon: ImageVector,
    val trend: List<Float>      // sparkline ke points (0f..1f)
)

// ---------------------------------------------------------------------------
// MAIN SCREEN - sirf NavHostController chahiye (location hata di)
// ---------------------------------------------------------------------------
@Composable
fun UserDashboard(nav: NavHostController) {

    // "Last 7 Days" dropdown ki selected value
    var range by remember { mutableStateOf("Last 7 Days") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        // Scrollable content, BottomBar isse bahar hai
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Header() }
            item { HeroBannerG() }
            item { StatsHeaderG(selected = range, onSelect = { range = it }) }
            item { StatsGridG() }
            item { NewRequestCardG(nav) }
        }

        BottomBar(nav)
    }
}

// ---------------------------------------------------------------------------
// 1. HEADER: logo + title + subtitle + bell
// ---------------------------------------------------------------------------
@Composable
private fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo box
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF4FA3FF), BrandBlue))),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Home, contentDescription = null, tint = Color.White)
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            // Do colours ke liye AnnotatedString
            Text(
                text = buildAnnotatedString {
                    append("Home ")
                    withStyle(SpanStyle(color = BrandBlue)) { append("Support") }
                },
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
            Text("Hostel complaints, simplified", fontSize = 12.sp, color = TextGrey)
        }

        // Notification bell
        Icon(
            Icons.Outlined.Notifications,
            contentDescription = "Notifications",
            tint = TextDark,
            modifier = Modifier
                .size(26.dp)
                .clickable { /* TODO: notifications screen */ }
        )
    }
}

// ---------------------------------------------------------------------------
// 2. HERO BANNER (illustration ki jagah abhi icon, baad mein painterResource)
// ---------------------------------------------------------------------------
@Composable
private fun HeroBannerG() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.horizontalGradient(listOf(Color(0xFFDDEBFF), Color(0xFFF1F7FF)))
            )
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text("Hello,", fontSize = 16.sp, color = TextDark)
            Text("Hostel Support 👋", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Spacer(Modifier.height(6.dp))
            Text("Your comfort matters!\nWe're here to help, always.", fontSize = 13.sp, color = TextGrey)
            Spacer(Modifier.height(10.dp))
            // Chhoti underline bar
            Box(
                Modifier
                    .width(36.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(BrandBlue)
            )
        }
        // TODO: yahan building illustration: Image(painterResource(R.drawable.xxx), ...)
        Icon(
            Icons.Default.Home,
            contentDescription = null,
            tint = BrandBlue.copy(alpha = 0.35f),
            modifier = Modifier.size(90.dp)
        )
    }
}

// ---------------------------------------------------------------------------
// 3. "Quick Stats" header + "Last 7 Days" dropdown
// ---------------------------------------------------------------------------
@Composable
private fun StatsHeaderG(selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Info, contentDescription = null, tint = BrandBlue, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("Quick Stats", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Text("Here's what's happening in your hostel", fontSize = 12.sp, color = TextGrey)
        }

        // Dropdown
        Box {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color.White)
                    .clickable { expanded = true }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(selected, fontSize = 12.sp, color = TextDark)
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, modifier = Modifier.size(18.dp))
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                listOf("Last 7 Days", "Last 30 Days", "This Year").forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = { onSelect(option); expanded = false }
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// 4. STATS GRID (2x2, Row + weight, LazyGrid nahi kyunki parent already lazy hai)
// ---------------------------------------------------------------------------
@Composable
private fun StatsGridG() {
    // Hardcoded abhi, baad mein API se
    val stats = listOf(
        StatItemG("12", "Total Requests", "+33%", true, Color(0xFFE6F8EC), Color(0xFF2EB872), Icons.Default.Menu, listOf(0.2f, 0.4f, 0.3f, 0.6f, 0.8f)),
        StatItemG("5", "Pending", "+25%", true, Color(0xFFFFF3DD), Color(0xFFFF9F1C), Icons.Default.DateRange, listOf(0.3f, 0.5f, 0.4f, 0.7f, 0.9f)),
        StatItemG("6", "Completed", "+50%", true, Color(0xFFE5EEFF), Color(0xFF3D7BFF), Icons.Default.CheckCircle, listOf(0.1f, 0.3f, 0.5f, 0.6f, 0.9f)),
        StatItemG("1", "Cancelled", "+0%", null, Color(0xFFFFE6EA), Color(0xFFEF476F), Icons.Default.Close, listOf(0.6f, 0.4f, 0.5f, 0.3f, 0.4f))
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        stats.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { StatCardG(it, Modifier.weight(1f)) }
            }
        }
    }
}

// Ek reusable stat card
@Composable
private fun StatCardG(item: StatItemG, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(item.bg)
            .padding(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Icon circle
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(item.accent),
                contentAlignment = Alignment.Center
            ) {
                Icon(item.icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
            }

            Spacer(Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(item.value, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = TextDark)
                Text(item.label, fontSize = 12.sp, color = TextDark)
            }

            SparklineG(points = item.trend, color = item.accent, modifier = Modifier.size(width = 44.dp, height = 24.dp))
        }

        Spacer(Modifier.height(10.dp))

        // Delta text
        val arrow = when (item.isPositive) { true -> "↑ "; false -> "↓ "; null -> "– " }
        val deltaColor = when (item.isPositive) { true -> Color(0xFF2EB872); false -> Color(0xFFEF476F); null -> TextGrey }
        Row {
            Text(arrow + item.delta, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = deltaColor)
            Text("  vs last week", fontSize = 10.sp, color = TextGrey)
        }
    }
}

// Sparkline: Canvas + Path, cubicTo se smooth curve
@Composable
private fun SparklineG(points: List<Float>, color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas
        val stepX = size.width / (points.size - 1)
        // y flip: value zyada = upar
        val pts = points.mapIndexed { i, v -> Offset(i * stepX, size.height * (1f - v)) }

        val path = Path().apply {
            moveTo(pts.first().x, pts.first().y)
            for (i in 1 until pts.size) {
                val prev = pts[i - 1]
                val cur = pts[i]
                val midX = (prev.x + cur.x) / 2f
                cubicTo(midX, prev.y, midX, cur.y, cur.x, cur.y)
            }
        }
        drawPath(path, color, style = Stroke(width = 3f, cap = StrokeCap.Round))
    }
}

// ---------------------------------------------------------------------------
// 5. NEW REQUEST CTA CARD
// ---------------------------------------------------------------------------
@Composable
private fun NewRequestCardG(nav: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.horizontalGradient(listOf(Color(0xFFE3E4FF), Color(0xFFF3EEFF))))
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left icon circle
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(BrandBlue),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text("RAISE A COMPLAINT", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = BrandBlue)
            Text("New Request", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Text("Report your issue and we'll take care of it.", fontSize = 12.sp, color = TextGrey)
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { nav.navigate("booking_graph") },
                colors = ButtonDefaults.buttonColors(containerColor = BrandBlue),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text("Create Request", fontSize = 13.sp)
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
            }
        }

        // TODO: yahan megaphone illustration
        Icon(
            Icons.Default.Notifications,
            contentDescription = null,
            tint = BrandBlue.copy(alpha = 0.4f),
            modifier = Modifier.size(56.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun UserDashboardPreview() {
    // Preview mein real NavHost nahi hota, isliye dummy controller
    val nav = rememberNavController()
    UserDashboard(nav = nav)
}
