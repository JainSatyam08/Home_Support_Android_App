package com.example.homesupport.EMPLOYEE.components.loginscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.homesupport.ui.theme.ButtonBottom
import com.example.homesupport.ui.theme.ButtonTop
import com.example.homesupport.ui.theme.FieldBorder
import com.example.homesupport.ui.theme.LoginBlue
import com.example.homesupport.ui.theme.LoginGray
import com.example.homesupport.ui.theme.LoginNavy
import com.example.homesupport.ui.theme.PlaceholderGray

@Composable
fun LoginFormCardG( navController: NavController,
                    employeeId: String,
                    password: String,
                    loading: Boolean,
                    error: String,
                    onEmployeeIdChange: (String) -> Unit,
                    onPasswordChange: (String) -> Unit,
                    onLoginClick: () -> Unit) {


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = Color(0x1A2F80D8),
                spotColor = Color(0x1A2F80D8)
            )
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(20.dp)
    ) {
        // Employee ID field
        InputFieldG(
            label = "Employee ID",
            placeholder = "Enter your employee ID",
            leadingIcon = Icons.Outlined.Person,
            value = employeeId,
            onValueChange = onEmployeeIdChange
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Password field (has the eye toggle)
        InputFieldG(
            label = "Password",
            placeholder = "Enter your password",
            leadingIcon = Icons.Outlined.Lock,
            value = password,
            onValueChange = onPasswordChange,
            isPassword = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Forgot password - right aligned
        Text(
            text = "Forgot password?",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = LoginBlue,
            modifier = Modifier
                .align(Alignment.End)
                .clickable { navController.navigate("forgot_password") }
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Gradient Sign In button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Brush.verticalGradient(listOf(ButtonTop, ButtonBottom)))
                .clickable(enabled = !loading) {
                    onLoginClick()
                },//to be changed
            contentAlignment = Alignment.Center
        ) {
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = Color.White,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Sign In",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        if (error.isNotBlank()) {
            Text(
                text = error,
                color = Color.Red,
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Small note under the button
        Text(
            text = "Authorized employees only",
            fontSize = 12.sp,
            color = LoginGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// ---------- Reusable labelled input field (used for ID and Password) ----------
@Composable
fun InputFieldG(
    label: String,
    placeholder: String,
    leadingIcon: ImageVector,
    value: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false
) {
    // Eye toggle state lives here, only relevant for the password field
    var passwordVisible by remember { mutableStateOf(false) }

    Column {
        // Field label
        Text(
            text = label,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = LoginNavy
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp, color = LoginNavy),
            placeholder = {
                Text(text = placeholder, fontSize = 14.sp, color = PlaceholderGray)
            },
            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = PlaceholderGray
                )
            },
            // Eye icon only for the password field
            trailingIcon = if (isPassword) {
                {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Outlined.VisibilityOff
                        else Icons.Outlined.Visibility,
                        contentDescription = "Toggle password visibility",
                        tint = PlaceholderGray,
                        modifier = Modifier.clickable { passwordVisible = !passwordVisible }
                    )
                }
            } else null,
            visualTransformation = if (isPassword && !passwordVisible)
                PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(
                keyboardType = if (isPassword) KeyboardType.Password else KeyboardType.Text
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = LoginBlue,
                unfocusedBorderColor = FieldBorder,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
    }
}