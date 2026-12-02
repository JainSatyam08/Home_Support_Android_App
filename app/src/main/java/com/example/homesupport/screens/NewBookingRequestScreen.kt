package com.example.homesupport.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.homesupport.components.newrequest.schedulerequest.TimeSlot
import com.example.homesupport.dto.BookingResponse
import com.example.homesupport.viewmodel.BookingViewModel
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

/* ---------- Theme tokens (adjust to your app theme if you have one) ---------- */
private val Purple = Color(0xFF5B45E0)
private val PurpleLight = Color(0xFFE8E4FF)
private val Ink = Color(0xFF1F2147)
private val Muted = Color(0xFF7A7D9C)
private val CardBg = Color(0xFFFFFFFF)
private val FieldBg = Color(0xFFF4F6FF)
private val FieldBorder = Color(0xFFD9DEF5)
private val ScreenBrush = Brush.verticalGradient(listOf(Color(0xFFE3EAFF), Color(0xFFF3F6FF)))

/* ---------- Static option lists: REPLACE with the lists your old screens used ---------- */
private val DEFAULT_SERVICE_TYPES = listOf("Electrician", "Plumbing", "Carpenter", "Cleaning","Appliance Repair")
private val DEFAULT_PROBLEM_TYPES = listOf("Fan,Light,Switch/Socket Issue", "Water/Sanitaion Problem in Bathrooms", "Broken Chair/Hanger/Curtain", "Others")

/* =====================================================================
 * 1. STATEFUL ENTRY POINT  (only place that touches the ViewModel)
 * ===================================================================== */
@Composable
fun BookingRequestScreen(
    onBack: () -> Unit,
    onBookingSuccess: (BookingResponse) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: BookingViewModel = hiltViewModel(),
    serviceTypes: List<String> = DEFAULT_SERVICE_TYPES,
    problemTypes: List<String> = DEFAULT_PROBLEM_TYPES,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    var localError by remember { mutableStateOf<String?>(null) }

    // Success -> navigate
    LaunchedEffect(viewModel.bookingResponse) {
        viewModel.bookingResponse?.let(onBookingSuccess)
    }
    // Backend / location errors
    LaunchedEffect(viewModel.errorMessage) {
        viewModel.errorMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }
    // Validation errors
    LaunchedEffect(localError) {
        localError?.let {
            snackbarHostState.showSnackbar(it)
            localError = null
        }
    }

    BookingRequestContent(
        modifier = modifier,
        snackbarHostState = snackbarHostState,
        serviceTypes = serviceTypes,
        problemTypes = problemTypes,
        serviceType = viewModel.serviceType,
        problemType = viewModel.problemType,
        description = viewModel.problemDescription,
        selectedDate = viewModel.selectDate,
        selectedSlot = viewModel.selectSlot,
        hostel = viewModel.hostel,
        block = viewModel.block,
        room = viewModel.room,
        isLoading = viewModel.isLoading,
        onBack = onBack,
        onServiceTypeChange = viewModel::updateServiceType,
        onProblemTypeChange = viewModel::updateProblemType,
        onDescriptionChange = viewModel::updateProblemDescription,
        onDateChange = viewModel::updateSelectDate,
        onSlotChange = viewModel::updateSelectSlot,
        onHostelChange = viewModel::updateHostel,
        onBlockChange = viewModel::updateBlock,
        onRoomChange = viewModel::updateRoom,
        onSubmit = {
            localError = when {
                viewModel.serviceType.isBlank() -> "Please select a service type"
                viewModel.problemType.isBlank() -> "Please select a problem type"
                viewModel.problemDescription.isBlank() -> "Please describe the problem"
                viewModel.selectSlot == null -> "Please select a time slot"
                viewModel.hostel.isBlank() || viewModel.block.isBlank() || viewModel.room.isBlank() ->
                    "Please fill in your hostel details"
                else -> null
            }
            if (localError == null) viewModel.bookingRequest()
        },
    )
}

/* =====================================================================
 * 2. STATELESS CONTENT
 * ===================================================================== */
@Composable
fun BookingRequestContent(
    snackbarHostState: SnackbarHostState,
    serviceTypes: List<String>,
    problemTypes: List<String>,
    serviceType: String,
    problemType: String,
    description: String,
    selectedDate: LocalDate,
    selectedSlot: TimeSlot?,
    hostel: String,
    block: String,
    room: String,
    isLoading: Boolean,
    onBack: () -> Unit,
    onServiceTypeChange: (String) -> Unit,
    onProblemTypeChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onDateChange: (LocalDate) -> Unit,
    onSlotChange: (TimeSlot) -> Unit,
    onHostelChange: (String) -> Unit,
    onBlockChange: (String) -> Unit,
    onRoomChange: (String) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ScreenBrush)
                .padding(padding)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            BookingTopBar(onBack = onBack)

            ServiceDetailsSection(
                serviceTypes = serviceTypes,
                problemTypes = problemTypes,
                serviceType = serviceType,
                problemType = problemType,
                description = description,
                onServiceTypeChange = onServiceTypeChange,
                onProblemTypeChange = onProblemTypeChange,
                onDescriptionChange = onDescriptionChange,
            )

            DateTimeSection(
                selectedDate = selectedDate,
                selectedSlot = selectedSlot,
                onDateChange = onDateChange,
                onSlotChange = onSlotChange,
            )

            HostelDetailsSection(
                hostel = hostel,
                block = block,
                room = room,
                onHostelChange = onHostelChange,
                onBlockChange = onBlockChange,
                onRoomChange = onRoomChange,
            )

            SubmitButton(isLoading = isLoading, onClick = onSubmit)
            Spacer(Modifier.height(8.dp))
        }
    }
}

/* =====================================================================
 * 3. SMALL COMPOSABLES
 * ===================================================================== */
@Composable
private fun BookingTopBar(onBack: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            onClick = onBack,
            shape = CircleShape,
            color = CardBg,
            shadowElevation = 2.dp,
            modifier = Modifier.size(40.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Ink)
            }
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text("New Booking Request", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Purple)
            Text("Tell us what needs to be fixed", fontSize = 12.sp, color = Muted)
        }
    }
}

@Composable
private fun SectionCard(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    title: String,
    subtitle: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(2.dp),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(36.dp).clip(CircleShape).background(iconBg),
                    contentAlignment = Alignment.Center,
                ) { Icon(icon, null, tint = iconTint, modifier = Modifier.size(20.dp)) }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Ink)
                    Text(subtitle, fontSize = 11.sp, color = Muted)
                }
            }
            content()
        }
    }
}

@Composable
private fun FieldLabel(text: String) =
    Text(text, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Ink)

/** Generic dropdown used for service type, problem type and time slot. */
@Composable
private fun <T> SelectField(
    placeholder: String,
    options: List<T>,
    selected: T?,
    optionLabel: (T) -> String,
    leadingIcon: ImageVector,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier) {
        Surface(
            onClick = { expanded = true },
            shape = RoundedCornerShape(12.dp),
            color = FieldBg,
            border = BorderStroke(1.dp, FieldBorder),
            modifier = Modifier.fillMaxWidth().height(48.dp),
        ) {
            Row(Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(leadingIcon, null, tint = Purple, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(10.dp))
                Text(
                    text = selected?.let(optionLabel) ?: placeholder,
                    color = if (selected == null) Muted else Ink,
                    fontSize = 13.sp,
                    modifier = Modifier.weight(1f),
                )
                Icon(Icons.Default.KeyboardArrowDown, null, tint = Muted)
            }
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(optionLabel(option)) },
                    onClick = { onSelect(option); expanded = false },
                )
            }
        }
    }
}

@Composable
private fun ServiceDetailsSection(
    serviceTypes: List<String>,
    problemTypes: List<String>,
    serviceType: String,
    problemType: String,
    description: String,
    onServiceTypeChange: (String) -> Unit,
    onProblemTypeChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
) {
    SectionCard(
        icon = Icons.Default.Settings, iconTint = Purple, iconBg = PurpleLight,
        title = "Service Details", subtitle = "Select the service and describe the issue",
    ) {
        FieldLabel("Service Type")
        SelectField(
            placeholder = "Select Service Type",
            options = serviceTypes,
            selected = serviceType.ifBlank { null },
            optionLabel = { it },
            leadingIcon = Icons.Default.Build,
            onSelect = onServiceTypeChange,
        )
        FieldLabel("Problem Type")
        SelectField(
            placeholder = "Select Problem Type",
            options = problemTypes,
            selected = problemType.ifBlank { null },
            optionLabel = { it },
            leadingIcon = Icons.Default.List,
            onSelect = onProblemTypeChange,
        )
        FieldLabel("Problem Description")
        ProblemDescriptionField(description, onDescriptionChange)
    }
}

@Composable
private fun ProblemDescriptionField(
    value: String,
    onValueChange: (String) -> Unit,
    maxChars: Int = 500,
) {
    Column {
        OutlinedTextField(
            value = value,
            onValueChange = { if (it.length <= maxChars) onValueChange(it) },
            placeholder = { Text("Describe the problem in detail...", fontSize = 13.sp, color = Muted) },
            shape = RoundedCornerShape(12.dp),
            colors = fieldColors(),
            minLines = 3,
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            "${value.length}/$maxChars",
            fontSize = 10.sp, color = Muted,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
        )
    }
}

@Composable
private fun DateTimeSection(
    selectedDate: LocalDate,
    selectedSlot: TimeSlot?,
    onDateChange: (LocalDate) -> Unit,
    onSlotChange: (TimeSlot) -> Unit,
) {
    var calendarOpen by remember { mutableStateOf(false) }

    SectionCard(
        icon = Icons.Default.DateRange, iconTint = Color(0xFFE0457B), iconBg = Color(0xFFFFE3EE),
        title = "Preferred Date & Time", subtitle = "When would you like the service?",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                FieldLabel("Preferred Date")
                DateField(
                    date = selectedDate,
                    expanded = calendarOpen,
                    onClick = { calendarOpen = !calendarOpen },
                )
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                FieldLabel("Preferred Slot")
                SelectField(
                    placeholder = "Select Time Slot",
                    options = TimeSlot.entries, // see notes if TimeSlot isn't an enum
                    selected = selectedSlot,
                    optionLabel = { it.timeRange },
                    leadingIcon = Icons.Default.Info,
                    onSelect = onSlotChange,
                )
            }
        }
        AnimatedVisibility(visible = calendarOpen) {
            MonthCalendar(
                selected = selectedDate,
                onSelect = { onDateChange(it); calendarOpen = false },
            )
        }
    }
}

@Composable
private fun DateField(date: LocalDate, expanded: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = FieldBg,
        border = BorderStroke(1.dp, if (expanded) Purple else FieldBorder),
        modifier = Modifier.fillMaxWidth().height(48.dp),
    ) {
        Row(Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.DateRange, null, tint = Purple, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                date.format(DateTimeFormatter.ofPattern("dd MMM yyyy")),
                fontSize = 13.sp, color = Ink, modifier = Modifier.weight(1f),
            )
            Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = Muted)
        }
    }
}

@Composable
private fun MonthCalendar(selected: LocalDate, onSelect: (LocalDate) -> Unit) {
    var month by remember { mutableStateOf(YearMonth.from(selected)) }
    val today = LocalDate.now()
    val canGoBack = month.isAfter(YearMonth.from(today))

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = CardBg,
        border = BorderStroke(1.dp, FieldBorder),
    ) {
        Column(Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { month = month.minusMonths(1) }, enabled = canGoBack) {
                    Icon(Icons.Default.KeyboardArrowLeft, "Previous month")
                }
                Text(
                    "${month.month.getDisplayName(TextStyle.FULL, Locale.getDefault())} ${month.year}",
                    modifier = Modifier.weight(1f), textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Ink,
                )
                IconButton(onClick = { month = month.plusMonths(1) }) {
                    Icon(Icons.Default.KeyboardArrowRight, "Next month")
                }
            }
            Row(Modifier.fillMaxWidth()) {
                listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach {
                    Text(it, Modifier.weight(1f), textAlign = TextAlign.Center, fontSize = 10.sp, color = Muted)
                }
            }
            Spacer(Modifier.height(6.dp))

            val leadingBlanks = month.atDay(1).dayOfWeek.value % 7 // Sunday = 0
            val cells: List<LocalDate?> =
                List(leadingBlanks) { null } + (1..month.lengthOfMonth()).map { month.atDay(it) }
            cells.chunked(7).forEach { week ->
                Row(Modifier.fillMaxWidth()) {
                    week.forEach { day -> DayCell(day, selected, today, onSelect, Modifier.weight(1f)) }
                    repeat(7 - week.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun DayCell(
    day: LocalDate?,
    selected: LocalDate,
    today: LocalDate,
    onSelect: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier.height(36.dp), contentAlignment = Alignment.Center) {
        if (day == null) return@Box
        val isSelected = day == selected
        val isPast = day.isBefore(today)
        Box(
            Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(if (isSelected) Purple else Color.Transparent)
                .clickable(enabled = !isPast) { onSelect(day) },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                day.dayOfMonth.toString(),
                fontSize = 12.sp,
                color = when {
                    isSelected -> Color.White
                    isPast -> Muted.copy(alpha = 0.4f)
                    else -> Ink
                },
            )
        }
    }
}

@Composable
private fun HostelDetailsSection(
    hostel: String,
    block: String,
    room: String,
    onHostelChange: (String) -> Unit,
    onBlockChange: (String) -> Unit,
    onRoomChange: (String) -> Unit,
) {
    SectionCard(
        icon = Icons.Default.Home, iconTint = Color(0xFF2F6FED), iconBg = Color(0xFFDDE9FF),
        title = "Hostel Details", subtitle = "Provide your hostel and room information",
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LabeledTextField("Hostel", "Enter Hostel Name", hostel, onHostelChange, Modifier.weight(1.3f))
            LabeledTextField("Block", "Enter Block", block, onBlockChange, Modifier.weight(1f))
            LabeledTextField("Room Number", "Enter Room No.", room, onRoomChange, Modifier.weight(1f))
        }
    }
}

@Composable
private fun LabeledTextField(
    label: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        FieldLabel(label)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, fontSize = 11.sp, color = Muted, maxLines = 1) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = fieldColors(),
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun SubmitButton(isLoading: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = !isLoading,
        shape = RoundedCornerShape(28.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Purple),
        modifier = Modifier.fillMaxWidth().height(52.dp),
    ) {
        if (isLoading) {
            CircularProgressIndicator(Modifier.size(22.dp), color = Color.White, strokeWidth = 2.dp)
        } else {
            Icon(Icons.AutoMirrored.Filled.Send, null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Submit Request", fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = FieldBg,
    unfocusedContainerColor = FieldBg,
    focusedBorderColor = Purple,
    unfocusedBorderColor = FieldBorder,
    focusedTextColor = Ink,
    unfocusedTextColor = Ink,
)