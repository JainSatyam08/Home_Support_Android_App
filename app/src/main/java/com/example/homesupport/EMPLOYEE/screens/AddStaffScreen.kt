package com.example.homesupport.EMPLOYEE.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.homesupport.EMPLOYEE.components.BottomBarG
import com.example.homesupport.EMPLOYEE.viewmodel.AddEmployeeFormErrors
import com.example.homesupport.EMPLOYEE.viewmodel.AddEmployeeViewModel
import com.example.homesupport.ui.theme.BlueG
import com.example.homesupport.ui.theme.CardBorderG
import com.example.homesupport.ui.theme.NavyG
import com.example.homesupport.ui.theme.ScreenBgG
import com.example.homesupport.ui.theme.SubtleTextG

// ===================== LOCAL COLORS =====================
private val SoftBlueEm = Color(0xFFE8F1FD)
private val FieldBgEm = Color(0xFFF7FAFF)
private val ErrorRedEm = Color(0xFFD32F2F)

// Preview aur content ke liye form values ek jagah (ViewModel ke vars se banti hai)
data class AddEmployeeFormUi(
    val phoneNumber: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "",
    val aadhaarNumber: String = "",
    val address: String = "",
    val accountType: String = ""
)

// ===================== STATEFUL SCREEN (ViewModel yaha connect hota hai) =====================
// NavHost route: "emp_add_employee"
@Composable
fun AddEmployeeScreenG(
    navController: NavController,
    viewModel: AddEmployeeViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }

    // API error aaya to snackbar dikhao, phir clear (taaki dobara na dikhe)
    LaunchedEffect(viewModel.errorMessage) {
        viewModel.errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.clearError()
        }
    }

    // API success -> credentials wali screen pe jao (flag turant consume ho jata hai)
    LaunchedEffect(viewModel.navigateToSuccess) {
        if (viewModel.navigateToSuccess) {
            viewModel.onSuccessNavigated()
            navController.navigate("emp_employee_added")
        }
    }

    AddEmployeeContentG(
        navController = navController,
        form = AddEmployeeFormUi(
            phoneNumber = viewModel.phoneNumber,
            name = viewModel.name,
            email = viewModel.email,
            role = viewModel.role,
            aadhaarNumber = viewModel.aadhaarNumber,
            address = viewModel.address,
            accountType = viewModel.accountType
        ),
        errors = viewModel.formErrors,
        isLoading = viewModel.isLoading,
        roleOptions = viewModel.roleOptions,
        accountTypeOptions = viewModel.accountTypeOptions,
        snackbarHostState = snackbarHostState,
        onPhoneChange = viewModel::updatePhoneNumber,
        onNameChange = viewModel::updateName,
        onEmailChange = viewModel::updateEmail,
        onRoleChange = viewModel::updateRole,
        onAadhaarChange = viewModel::updateAadhaarNumber,
        onAddressChange = viewModel::updateAddress,
        onAccountTypeChange = viewModel::updateAccountType,
        onSubmit = viewModel::addEmployee,
        onBack = { navController.popBackStack() }
    )
}

// ===================== STATELESS CONTENT (preview isi pe lagta hai) =====================
@Composable
fun AddEmployeeContentG(
    navController: NavController,
    form: AddEmployeeFormUi,
    errors: AddEmployeeFormErrors,
    isLoading: Boolean,
    roleOptions: List<String>,
    accountTypeOptions: List<String>,
    snackbarHostState: SnackbarHostState,
    onPhoneChange: (String) -> Unit,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onRoleChange: (String) -> Unit,
    onAadhaarChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onAccountTypeChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        containerColor = ScreenBgG,
        snackbarHost = { SnackbarHost(snackbarHostState) },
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
            AddEmployeeTopBarG(
                onBack = onBack,
                onBellClick = { /* TODO: navController.navigate("notifications") */ },
                onProfileClick = { /* TODO: navController.navigate("emp_profile") */ }
            )
            TeamBannerCardG()
            AddEmployeeFormCardG(
                form = form,
                errors = errors,
                isLoading = isLoading,
                roleOptions = roleOptions,
                accountTypeOptions = accountTypeOptions,
                onPhoneChange = onPhoneChange,
                onNameChange = onNameChange,
                onEmailChange = onEmailChange,
                onRoleChange = onRoleChange,
                onAadhaarChange = onAadhaarChange,
                onAddressChange = onAddressChange,
                onAccountTypeChange = onAccountTypeChange,
                onSubmit = onSubmit
            )
            Spacer(Modifier.height(8.dp))
        }
    }
}

// ===================== TOP BAR =====================
@Composable
fun AddEmployeeTopBarG(onBack: () -> Unit, onBellClick: () -> Unit, onProfileClick: () -> Unit) {
    Row(verticalAlignment = Alignment.Top) {
        // Back button (round)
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
            Text("Add Employee", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = NavyG)
            Text(
                "Fill in the details to add a new employee to the hostel system.",
                fontSize = 12.sp,
                color = SubtleTextG,
                lineHeight = 17.sp
            )
        }
        // Bell + red dot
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

// ===================== BANNER =====================
@Composable
fun TeamBannerCardG() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SoftBlueEm, RoundedCornerShape(20.dp))
            .border(1.dp, CardBorderG, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Illustration ki jagah: circle + person icon + chhota plus badge
        Box(Modifier.size(100.dp)) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color(0xFFD6E4FA), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, null, tint = BlueG, modifier = Modifier.size(64.dp))
            }
            Box(
                Modifier
                    .align(Alignment.BottomEnd)
                    .size(30.dp)
                    .background(BlueG, CircleShape)
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Add, null, tint = Color.White, modifier = Modifier.size(18.dp))
            }
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text("Build a stronger team", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = NavyG)
            Spacer(Modifier.height(6.dp))
            Text(
                "Add new staff members and manage your hostel workforce efficiently.",
                fontSize = 13.sp,
                color = SubtleTextG,
                lineHeight = 19.sp
            )
        }
    }
}

// ===================== FORM CARD =====================
@Composable
fun AddEmployeeFormCardG(
    form: AddEmployeeFormUi,
    errors: AddEmployeeFormErrors,
    isLoading: Boolean,
    roleOptions: List<String>,
    accountTypeOptions: List<String>,
    onPhoneChange: (String) -> Unit,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onRoleChange: (String) -> Unit,
    onAadhaarChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onAccountTypeChange: (String) -> Unit,
    onSubmit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(20.dp))
            .border(1.dp, CardBorderG, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        FormRowG(Icons.Default.Phone, "Phone Number", errors.phone) {
            EmployeeTextFieldG(
                value = form.phoneNumber,
                onValueChange = onPhoneChange,
                placeholder = "Enter phone number",
                isError = errors.phone != null,
                keyboardType = KeyboardType.Phone
            )
        }
        FormRowG(Icons.Default.Person, "Name", errors.name) {
            EmployeeTextFieldG(
                value = form.name,
                onValueChange = onNameChange,
                placeholder = "Enter employee name",
                isError = errors.name != null
            )
        }
        FormRowG(Icons.Default.Email, "Email", errors.email) {
            EmployeeTextFieldG(
                value = form.email,
                onValueChange = onEmailChange,
                placeholder = "Enter email address",
                isError = errors.email != null,
                keyboardType = KeyboardType.Email
            )
        }
        FormRowG(Icons.Default.Work, "Role", errors.role) {
            EmployeeDropdownG(
                selected = form.role,
                placeholder = "Select role",
                options = roleOptions,
                isError = errors.role != null,
                onSelect = onRoleChange
            )
        }
        FormRowG(Icons.Default.Badge, "Aadhaar Number", errors.aadhaar) {
            EmployeeTextFieldG(
                value = form.aadhaarNumber,
                onValueChange = onAadhaarChange,
                placeholder = "Enter Aadhaar number",
                isError = errors.aadhaar != null,
                keyboardType = KeyboardType.Number
            )
        }
        FormRowG(Icons.Default.LocationOn, "Address", errors.address) {
            EmployeeTextFieldG(
                value = form.address,
                onValueChange = onAddressChange,
                placeholder = "Enter complete address",
                isError = errors.address != null,
                minLines = 3,
                imeAction = ImeAction.Default
            )
        }
        FormRowG(Icons.Default.Business, "Account Type", errors.accountType) {
            EmployeeDropdownG(
                selected = form.accountType,
                placeholder = "Select account type",
                options = accountTypeOptions,
                isError = errors.accountType != null,
                onSelect = onAccountTypeChange
            )
        }

        AddEmployeeButtonG(isLoading = isLoading, onClick = onSubmit)
    }
}

// Ek form row: left mai icon circle, right mai label + field + (optional) error
@Composable
fun FormRowG(
    icon: ImageVector,
    label: String,
    error: String?,
    content: @Composable () -> Unit
) {
    Row(verticalAlignment = Alignment.Top) {
        Box(
            Modifier.size(48.dp).background(SoftBlueEm, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = BlueG, modifier = Modifier.size(24.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            RequiredLabelG(label)
            Spacer(Modifier.height(6.dp))
            content()
            if (error != null) {
                Text(
                    text = error,
                    fontSize = 12.sp,
                    color = ErrorRedEm,
                    modifier = Modifier.padding(top = 4.dp, start = 4.dp)
                )
            }
        }
    }
}

// "Phone Number *" -> star red color mai
@Composable
fun RequiredLabelG(label: String) {
    Text(
        text = buildAnnotatedString {
            append(label)
            withStyle(SpanStyle(color = ErrorRedEm)) { append(" *") }
        },
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = NavyG
    )
}

@Composable
fun EmployeeTextFieldG(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isError: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
    minLines: Int = 1,
    imeAction: ImeAction = ImeAction.Next
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(placeholder, fontSize = 14.sp, color = SubtleTextG.copy(alpha = 0.7f)) },
        isError = isError,
        singleLine = minLines == 1,
        minLines = minLines,
        shape = RoundedCornerShape(14.dp),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BlueG,
            unfocusedBorderColor = CardBorderG,
            errorBorderColor = ErrorRedEm,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = FieldBgEm,
            errorContainerColor = FieldBgEm
        )
    )
}

// Custom dropdown (Box + DropdownMenu) -> material3 version ke API changes se bacha rehta hai
@Composable
fun EmployeeDropdownG(
    selected: String,
    placeholder: String,
    options: List<String>,
    isError: Boolean,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(FieldBgEm, RoundedCornerShape(14.dp))
                .border(1.dp, if (isError) ErrorRedEm else CardBorderG, RoundedCornerShape(14.dp))
                .clickable { expanded = true }
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selected.ifEmpty { placeholder },
                fontSize = 14.sp,
                color = if (selected.isEmpty()) SubtleTextG.copy(alpha = 0.7f) else NavyG,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Default.KeyboardArrowDown, null, tint = NavyG)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option, color = NavyG) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun AddEmployeeButtonG(isLoading: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = !isLoading, // loading ke time double tap block
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = BlueG,
            contentColor = Color.White,
            disabledContainerColor = BlueG.copy(alpha = 0.7f),
            disabledContentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(22.dp),
                color = Color.White,
                strokeWidth = 2.dp
            )
        } else {
            // Icon + text center mai, arrow right end pe
            Box(Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.align(Alignment.Center),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.PersonAdd, null, modifier = Modifier.size(22.dp))
                    Spacer(Modifier.width(10.dp))
                    Text("Add Employee", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
                Icon(
                    Icons.Default.ArrowForward,
                    null,
                    modifier = Modifier.align(Alignment.CenterEnd).size(22.dp)
                )
            }
        }
    }
}

// ===================== PREVIEW =====================
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AddEmployeeScreenPreview() {
    MaterialTheme {
        AddEmployeeContentG(
            navController = rememberNavController(),
            form = AddEmployeeFormUi(),
            errors = AddEmployeeFormErrors(),
            isLoading = false,
            roleOptions = listOf("Warden", "Maintenance Staff", "Helper", "Cleaner"),
            accountTypeOptions = listOf("Authority", "Partner"),
            snackbarHostState = remember { SnackbarHostState() },
            onPhoneChange = {},
            onNameChange = {},
            onEmailChange = {},
            onRoleChange = {},
            onAadhaarChange = {},
            onAddressChange = {},
            onAccountTypeChange = {},
            onSubmit = {},
            onBack = {}
        )
    }
}