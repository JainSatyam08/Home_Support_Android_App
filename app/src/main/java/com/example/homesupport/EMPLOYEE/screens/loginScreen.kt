package com.example.homesupport.EMPLOYEE.screens



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.homesupport.EMPLOYEE.components.loginscreen.LoginFormCardG
import com.example.homesupport.EMPLOYEE.viewmodel.EmployeeLoginViewModel
import com.example.homesupport.screens.FooterG
import com.example.homesupport.screens.HeaderG
import com.example.homesupport.ui.theme.LoginGray
import com.example.homesupport.ui.theme.LoginNavy
import com.example.homesupport.ui.theme.LoginScreenBg


@Composable
fun EmployeeLoginScreenG(navController: NavController) {
    val viewModel: EmployeeLoginViewModel = hiltViewModel()
    val employeeId = viewModel.employeeId
    val password = viewModel.password
    val error = viewModel.error
    val loading = viewModel.loading
    val loginSuccess = viewModel.loginSuccess
    LaunchedEffect(loginSuccess, viewModel.role) {
        if (loginSuccess) {
            val destination = when (viewModel.role) {
                "Warden" -> "employeeDashBoard"
                else -> null
            }

            viewModel.resetLoginState()

            destination?.let {
                navController.navigate(it) {
                    launchSingleTop = true
                }
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LoginScreenBg)
    ) {
        // Footer drawn first so the form sits on top of it (reused from the previous screen)
        FooterG(modifier = Modifier.align(Alignment.BottomCenter))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState()) // keeps the form reachable when keyboard opens
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Logo + app name + tagline (reused)
            HeaderG()

            Spacer(modifier = Modifier.height(32.dp))

            // Screen title
            Text(
                text = "Employee Login",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = LoginNavy
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Subtitle
            Text(
                text = "Sign in to access your workspace",
                fontSize = 15.sp,
                color = LoginGray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // White card with both fields + button
            LoginFormCardG(navController = navController,
                employeeId = employeeId,
                password = password,
                loading = loading,
                error = error,
                onEmployeeIdChange = viewModel::updateEmployeeId,
                onPasswordChange = viewModel::updatePassword,
                onLoginClick = viewModel::login
            )
        }
    }
}

