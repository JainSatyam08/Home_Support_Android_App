package com.example.homesupport.nav




import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import com.example.homeservices.ui.cancelrequest.CancelRequestScreen
import com.example.homesupport.EMPLOYEE.screens.AddEmployeeScreenG
import com.example.homesupport.EMPLOYEE.screens.AllRecentComplaintScreenG
import com.example.homesupport.EMPLOYEE.screens.ComplaintsScreenG
import com.example.homesupport.EMPLOYEE.screens.DashboardScreenG
import com.example.homesupport.EMPLOYEE.screens.EmployeeAddedScreenG
import com.example.homesupport.EMPLOYEE.screens.EmployeeLoginScreenG
import com.example.homesupport.EMPLOYEE.screens.ProfileScreenG
import com.example.homesupport.EMPLOYEE.screens.StaffScreenG
import com.example.homesupport.location.LocationData
import com.example.homesupport.screens.BookingConfirmedScreen
import com.example.homesupport.screens.BookingRequestScreen
import com.example.homesupport.screens.BookingSuccessScreen
import com.example.homesupport.screens.CancellationConfirmedScreen
import com.example.homesupport.screens.ContinueAsScreenG


import com.example.homesupport.screens.HelpSupportScreen
import com.example.homesupport.screens.MyRequestDetailScreen

import com.example.homesupport.screens.MyRequests
import com.example.homesupport.screens.NewRequestScreen
import com.example.homesupport.screens.ProfileScreen
import com.example.homesupport.screens.ScheduleServiceScreen
import com.example.homesupport.screens.SignInScreen
import com.example.homesupport.screens.SignUpScreen

import com.example.homesupport.screens.SplashScreen
import com.example.homesupport.screens.TrackRequestScreen
import com.example.homesupport.screens.UserDashboard
import com.example.homesupport.viewmodel.BookingViewModel

@Composable
fun AppNavGraph(navController: NavHostController,
                bookingViewModel: BookingViewModel,
                locationData: LocationData
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ){
        composable("splash"){
            SplashScreen(navController)
        }

        composable(route="continue") {
            ContinueAsScreenG(navController)
        }
        composable("login"){
            SignInScreen(navController)
        }
        composable("emp_login") {
            EmployeeLoginScreenG(navController)
        }
        composable("signup"){
            SignUpScreen(navController)
        }
        composable("user_dashboard") {
            UserDashboard(navController)
        }
        composable("requests") {
             MyRequests(navController)

        }
        composable("profile") {
            ProfileScreen(navController)

        }
        composable("support") {
            HelpSupportScreen(navController)

        }
        composable(
            route="new_request/{servicetype}",
            arguments = listOf(navArgument("servicetype"){
                type= NavType.StringType
            })
        ){ backStackEntry ->
            val servicetype = backStackEntry.arguments?.getString("servicetype")
            NewRequestScreen(navController,servicetype,bookingViewModel,locationData)

        }

        composable ("schedulescreen"){
            ScheduleServiceScreen(navController,bookingViewModel)
        }

        composable ("confirmbooking"){
            BookingConfirmedScreen(navController,bookingViewModel)
        }

        // NEW REQUEST ROUTE
        composable("detailScreen/{bookingId}") {
            backStackEntry ->
            val bookingId = backStackEntry.arguments?.getString("bookingId")!!
            MyRequestDetailScreen(navController,bookingViewModel,bookingId)
        }

        // TRACK REQUEST ROUTE
        composable("track_request") {
            TrackRequestScreen(navController)
        }

        composable("cancel_request"){
            CancelRequestScreen(navController)
        }
        composable("cancel_confirm") {
            CancellationConfirmedScreen(navController)
        }
        composable("employeeDashBoard") {
            DashboardScreenG(navController)
        }

        composable ("emp_staff"){
            StaffScreenG(navController)
        }
        composable("emp_profile") {
            ProfileScreenG(navController)
        }
        composable("emp_complaints") {
            ComplaintsScreenG(navController)
        }
        composable("allRecentComplaint"){
            AllRecentComplaintScreenG(navController)
        }

        composable("emp_add_employee") { AddEmployeeScreenG(navController) }
        composable("emp_employee_added") { entry ->
            // Add screen wala hi ViewModel chahiye, warna response null milega
            val parentEntry = remember(entry) { navController.getBackStackEntry("emp_add_employee") }
            EmployeeAddedScreenG(navController, hiltViewModel(parentEntry))
        }

        navigation(startDestination = "booking_form", route = "booking_graph") {

            composable("booking_form") { entry ->
                val parent = remember(entry) { navController.getBackStackEntry("booking_graph") }
                val vm: BookingViewModel = hiltViewModel(parent)

                BookingRequestScreen(
                    viewModel = vm,
                    onBack = { navController.popBackStack() },
                    onBookingSuccess = {
                        navController.navigate("booking_success") {
                            popUpTo("booking_form") { inclusive = true }  // back won't return to the form
                        }
                    }
                )
            }

            composable("booking_success") { entry ->
                val parent = remember(entry) { navController.getBackStackEntry("booking_graph") }
                val vm: BookingViewModel = hiltViewModel(parent)

                BookingSuccessScreen(
                    viewModel = vm,
                    onTrackRequest = { ui ->
                        navController.navigate("track_request/${ui.trackId}") {
                            popUpTo("booking_graph") { inclusive = true }
                        }
                    },
                    onBackToHome = {
                        navController.navigate("home") {
                            popUpTo("booking_graph") { inclusive = true }
                        }
                    }
                )
            }
        }



    }
}


