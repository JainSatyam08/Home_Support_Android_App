package com.example.homesupport.EMPLOYEE.components


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.homesupport.ui.theme.BlueG


private data class NavItemG(val label: String, val icon: ImageVector, val route: String)

@Composable
fun BottomBarG(navController: NavController) {
    val items = listOf(
        NavItemG("Dashboard", Icons.Default.Home, "employeeDashBoard"),
        NavItemG("Complaints", Icons.Default.Description, "emp_complaints"),
        NavItemG("Staff", Icons.Default.Groups, "emp_staff"),
        NavItemG("Reports", Icons.Default.BarChart, "reports"),
        NavItemG("Profile", Icons.Default.Person, "emp_profile")
    )
    // TODO: selected ko navController ke current route se derive kar (currentBackStackEntryAsState)
    var selected by remember { mutableIntStateOf(0) }
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    NavigationBar(containerColor = Color.White) {
        items.forEach{ item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {

                    navController.navigate(item.route){
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }

                },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BlueG,
                    selectedTextColor = BlueG,
                    unselectedIconColor = Color(0xFF8A9BBB),
                    unselectedTextColor = Color(0xFF8A9BBB),
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

