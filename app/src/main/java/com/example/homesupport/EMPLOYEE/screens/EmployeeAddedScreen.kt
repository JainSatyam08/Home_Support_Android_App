package com.example.homesupport.EMPLOYEE.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.homesupport.EMPLOYEE.viewmodel.AddEmployeeViewModel
import com.example.homesupport.ui.theme.BlueG
import com.example.homesupport.ui.theme.CardBorderG
import com.example.homesupport.ui.theme.NavyG
import com.example.homesupport.ui.theme.ScreenBgG
import com.example.homesupport.ui.theme.SubtleTextG
import kotlin.math.cos
import kotlin.math.sin

// ===================== LOCAL COLORS =====================
private val GreenOk = Color(0xFF1E9E5A)
private val GreenSoft = Color(0xFFDDF6E8)
private val WarnOrange = Color(0xFFF57C00)
private val PurpleLock = Color(0xFF7C4DDD)

// ===================== STATEFUL SCREEN =====================
// NavHost route: "emp_employee_added"
// IMPORTANT: ViewModel Add Employee screen ka hi instance chahiye (neeche reply mai NavHost snippet hai)
@Composable
fun EmployeeAddedScreenG(
    navController: NavController,
    viewModel: AddEmployeeViewModel
) {
    // Ek baar capture kar liya: clearState() ke baad bhi exit animation mai data dikhta rahega
    val response = remember { viewModel.signUpResponse }

    // Process death ya kisi wajah se data nahi hai to wapas bhej do
    if (response == null) {
        LaunchedEffect(Unit) { navController.popBackStack() }
        return
    }

    // Done aur back (system + top bar) teeno yahi karte hai:
    // password memory se saaf karo, phir Staff list pe wapas
    val onDone = {
        viewModel.clearState()
        // TODO: "emp_staff" apna staff list route hai
        navController.popBackStack("emp_staff", inclusive = false)
        Unit
    }

    BackHandler(onBack = onDone)

    EmployeeAddedContentG(
        empId = response.emp_id.orEmpty(),
        password = response.password.orEmpty(),
        onBack = onDone,
        onDone = onDone
    )
}

// ===================== STATELESS CONTENT =====================
@Composable
fun EmployeeAddedContentG(
    empId: String,
    password: String,
    onBack: () -> Unit,
    onDone: () -> Unit
) {
    val copyToClipboard = rememberCopyToClipboardG()

    Scaffold(containerColor = ScreenBgG) { padding ->
        // Poori screen scrollable
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            EmployeeAddedTopBarG(
                onBack = onBack,
                onBellClick = { /* TODO: navController.navigate("notifications") */ }
            )

            SuccessIllustrationG()

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "Employee Added Successfully!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = GreenOk,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Here are the login credentials for the new employee.",
                    fontSize = 14.sp,
                    color = SubtleTextG,
                    textAlign = TextAlign.Center
                )
            }

            CredentialsCardG(
                empId = empId,
                password = password,
                onCopyEmpId = { copyToClipboard("Employee ID", empId) },
                onCopyPassword = { copyToClipboard("Password", password) }
            )

            NoticeCardG(
                icon = Icons.Default.Warning,
                iconTint = WarnOrange,
                iconBg = Color(0xFFFFE8CC),
                title = "Important: Save These Credentials!",
                titleColor = WarnOrange,
                body = "The password is generated by the server and will not be visible again. Please note it down or save it securely for future sign in.",
                bodyColor = NavyG,
                containerColor = Color(0xFFFFF4E8),
                borderColor = Color(0xFFFFE0BD)
            )

            NoticeCardG(
                icon = Icons.Default.Lock,
                iconTint = BlueG,
                iconBg = Color(0xFFE3F0FF),
                title = "Security Notice",
                titleColor = BlueG,
                body = "If you do not save the password now, it cannot be retrieved later. The system does not store or display the password again for security reasons.",
                bodyColor = SubtleTextG,
                containerColor = Color(0xFFF0F5FF),
                borderColor = CardBorderG
            )

            Spacer(Modifier.height(4.dp))

            // Dono ID + password ek saath copy
            Button(
                onClick = {
                    copyToClipboard("Credentials", "Employee ID: $empId\nPassword: $password")
                },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BlueG, contentColor = Color.White)
            ) {
                Icon(Icons.Default.ContentCopy, null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(10.dp))
                Text("Copy Credentials", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }

            OutlinedButton(
                onClick = onDone,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, BlueG),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = BlueG)
            ) {
                Text("Done", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}

// ===================== CLIPBOARD HELPER =====================
// Clipboard mai copy + chhota Toast (Android 13+ pe system bhi khud confirm dikhata hai)
// Note: newer Compose versions mai LocalClipboardManager deprecated warning dega, par chalega
@Composable
private fun rememberCopyToClipboardG(): (String, String) -> Unit {
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    return remember(clipboard, context) {
        { label: String, text: String ->
            clipboard.setText(AnnotatedString(text))
            Toast.makeText(context, "$label copied", Toast.LENGTH_SHORT).show()
        }
    }
}

// ===================== TOP BAR =====================
@Composable
fun EmployeeAddedTopBarG(onBack: () -> Unit, onBellClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(44.dp)
                .background(Color(0xFFE3F0FF), CircleShape)
                .clickable { onBack() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = BlueG)
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text("Employee Added", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavyG)
            Text("The employee has been added successfully to the system.", fontSize = 12.sp, color = SubtleTextG)
        }
        Box {
            IconButton(onClick = onBellClick) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = NavyG)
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

// ===================== ILLUSTRATION =====================
// Confetti dash ka config: angle (circle ke around), dist (center se kitni door), tilt, color
private data class ConfettiDashG(val angle: Float, val dist: Float, val tilt: Float, val color: Color)

private val confettiDashes = listOf(
    ConfettiDashG(-125f, 0.92f, 40f, Color(0xFF3DBE9A)),
    ConfettiDashG(-155f, 0.80f, 80f, Color(0xFFFFC857)),
    ConfettiDashG(-55f, 0.90f, 20f, Color(0xFF3DBE9A)),
    ConfettiDashG(-25f, 0.88f, 60f, Color(0xFF3DBE9A)),
    ConfettiDashG(15f, 0.82f, 90f, Color(0xFF3DBE9A)),
    ConfettiDashG(120f, 0.85f, 30f, Color(0xFF3DBE9A)),
    ConfettiDashG(-100f, 0.99f, 70f, Color(0xFFB0E6D4))
)

@Composable
fun SuccessIllustrationG() {
    Box(Modifier.size(200.dp), contentAlignment = Alignment.Center) {
        // Confetti (chhoti rounded lines)
        Canvas(Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val half = size.minDimension / 2f
            val halfLen = 5.dp.toPx()

            confettiDashes.forEach { dash ->
                val posRad = Math.toRadians(dash.angle.toDouble())
                val pos = center + Offset(cos(posRad).toFloat(), sin(posRad).toFloat()) * (half * dash.dist)

                val tiltRad = Math.toRadians((dash.angle + dash.tilt).toDouble())
                val dir = Offset(cos(tiltRad).toFloat(), sin(tiltRad).toFloat()) * halfLen

                drawLine(
                    color = dash.color,
                    start = pos - dir,
                    end = pos + dir,
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }

        // Green circle
        Box(
            Modifier
                .size(150.dp)
                .background(GreenSoft, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            // ID card jaisa white doc
            Box(contentAlignment = Alignment.Center) {
                Column(
                    modifier = Modifier
                        .size(width = 78.dp, height = 92.dp)
                        .shadow(4.dp, RoundedCornerShape(10.dp))
                        .background(Color.White, RoundedCornerShape(10.dp))
                        .padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        Modifier.size(38.dp).background(Color(0xFFE3F0FF), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, null, tint = BlueG, modifier = Modifier.size(24.dp))
                    }
                    Spacer(Modifier.height(8.dp))
                    Box(Modifier.fillMaxWidth(0.8f).height(4.dp).background(Color(0xFFD6E4FA), CircleShape))
                    Spacer(Modifier.height(5.dp))
                    Box(Modifier.fillMaxWidth(0.55f).height(4.dp).background(Color(0xFFD6E4FA), CircleShape))
                }

                // Green check badge
                Box(
                    Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = 16.dp, y = 12.dp)
                        .size(40.dp)
                        .background(GreenOk, CircleShape)
                        .border(3.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(24.dp))
                }
            }
        }
    }
}

// ===================== CREDENTIALS =====================
@Composable
fun CredentialsCardG(
    empId: String,
    password: String,
    onCopyEmpId: () -> Unit,
    onCopyPassword: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, CardBorderG, RoundedCornerShape(16.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CredentialRowG(
            icon = Icons.Default.Person,
            iconTint = BlueG,
            iconBg = Color(0xFFE3F0FF),
            label = "Employee ID",
            value = empId,
            onCopy = onCopyEmpId
        )
        CredentialRowG(
            icon = Icons.Default.Lock,
            iconTint = PurpleLock,
            iconBg = Color(0xFFF1EAFF),
            label = "Password",
            value = password,
            onCopy = onCopyPassword
        )
    }
}

@Composable
fun CredentialRowG(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    label: String,
    value: String,
    onCopy: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(52.dp).background(iconBg, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = iconTint, modifier = Modifier.size(26.dp))
        }
        Spacer(Modifier.width(12.dp))

        // Value box + copy button
        Row(
            modifier = Modifier
                .weight(1f)
                .background(Color(0xFFF3F7FE), RoundedCornerShape(14.dp))
                .padding(start = 14.dp, top = 10.dp, bottom = 10.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(label, fontSize = 13.sp, color = NavyG)
                Spacer(Modifier.height(2.dp))
                Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = NavyG)
            }
            Box(
                Modifier
                    .size(40.dp)
                    .background(Color(0xFFE3F0FF), RoundedCornerShape(12.dp))
                    .clickable { onCopy() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.ContentCopy, contentDescription = "Copy $label", tint = BlueG, modifier = Modifier.size(20.dp))
            }
        }
    }
}

// ===================== NOTICE CARDS (warning + security dono yahi) =====================
@Composable
fun NoticeCardG(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    title: String,
    titleColor: Color,
    body: String,
    bodyColor: Color,
    containerColor: Color,
    borderColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(containerColor, RoundedCornerShape(16.dp))
            .border(1.dp, borderColor, RoundedCornerShape(16.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            Modifier.size(44.dp).background(iconBg, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = iconTint, modifier = Modifier.size(24.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = titleColor)
            Spacer(Modifier.height(4.dp))
            Text(body, fontSize = 13.sp, color = bodyColor, lineHeight = 19.sp)
        }
    }
}

// ===================== PREVIEW =====================
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EmployeeAddedScreenPreview() {
    MaterialTheme {
        EmployeeAddedContentG(
            empId = "EMP-008",
            password = "7f3K!m9Q@4z",
            onBack = {},
            onDone = {}
        )
    }
}