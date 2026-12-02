package com.example.homesupport.screens


import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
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
import com.example.homesupport.dto.BookingResponse
import com.example.homesupport.viewmodel.BookingViewModel

private val Purple = Color(0xFF5B45E0)
private val Blue = Color(0xFF3F8CFF)
private val Ink = Color(0xFF1F2147)
private val Muted = Color(0xFF7A7D9C)
private val Green = Color(0xFF2EB67D)
private val Pink = Color(0xFFE0457B)
private val ScreenBrush = Brush.verticalGradient(listOf(Color(0xFFE3EAFF), Color(0xFFF7F9FF)))

/** What the screen displays. Only [toSuccessUi] knows about BookingResponse. */
data class BookingSuccessUi(
    val message: String,
    val bookingId: String,
    val trackId: String,
    val status: String,
    val serviceType: String,
)

/**
 * !!! EDIT HERE ONLY: map your real BookingResponse fields.
 * Field names below (message, bookingId, trackId, status, serviceType) are ASSUMED,
 * because BookingResponse was not shared.
 */
private fun BookingResponse.toSuccessUi(fallbackServiceType: String) = BookingSuccessUi(
    message = message?.toString().orEmpty(),
    bookingId = bookingId?.toString().orEmpty(),
    trackId = trackId?.toString().orEmpty(),
    status = status?.toString().orEmpty(),
    serviceType = serviceType?.toString().orEmpty().ifBlank { fallbackServiceType },
)

/* ===================== Stateful entry point ===================== */
@Composable
fun BookingSuccessScreen(
    onTrackRequest: (BookingSuccessUi) -> Unit,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: BookingViewModel = hiltViewModel(),
) {
    // Snapshot once, so clearBookingState() below doesn't blank the screen mid-navigation
    val ui = remember { viewModel.bookingResponse?.toSuccessUi(viewModel.serviceType) }

    // Nothing to show (e.g. process death): leave instead of showing an empty screen
    LaunchedEffect(ui) { if (ui == null) onBackToHome() }

    // Reset the form state so the next booking starts clean (and the form won't re-navigate here)
    BackHandler {
        viewModel.clearBookingState()
        onBackToHome()
    }

    if (ui != null) {
        BookingSuccessContent(
            ui = ui,
            modifier = modifier,
            onTrackRequest = {
                viewModel.clearBookingState()
                onTrackRequest(ui)
            },
            onBackToHome = {
                viewModel.clearBookingState()
                onBackToHome()
            },
        )
    }
}

/* ===================== Stateless content ===================== */
@Composable
fun BookingSuccessContent(
    ui: BookingSuccessUi,
    onTrackRequest: () -> Unit,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBrush)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        SuccessHeader()
        RequestDetailsCard(ui)
        TrackRequestButton(onClick = onTrackRequest)
        BackToHomeButton(onClick = onBackToHome)
    }
}

/* ===================== Small composables ===================== */
@Composable
private fun SuccessHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            Modifier.size(110.dp).clip(CircleShape)
                .background(Brush.linearGradient(listOf(Color(0xFFDCD6FF), Color(0xFFCDE6FF)))),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                Modifier.size(64.dp).clip(CircleShape).background(Green),
                contentAlignment = Alignment.Center,
            ) { Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(40.dp)) }
        }
        Text(
            "Request Submitted\nSuccessfully!",
            fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Ink,
            textAlign = TextAlign.Center, lineHeight = 32.sp,
        )
        Text(
            "Your booking request has been received.\nWe'll keep you updated on the status.",
            fontSize = 13.sp, color = Muted, textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun RequestDetailsCard(ui: BookingSuccessUi) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Purple.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center,
                ) { Icon(Icons.Default.Description, null, tint = Purple) }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Request Details", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Ink)
                    Text("Here are the details of your submitted request:", fontSize = 11.sp, color = Muted)
                }
            }
            DetailRow(Icons.Default.Email, Purple, "Message", ui.message)
            DetailRow(Icons.Default.DateRange, Green, "Booking ID", ui.bookingId)
            DetailRow(Icons.Default.Info, Blue, "Track ID", ui.trackId)
            DetailRow(Icons.Default.Notifications, Pink, "Status", ui.status)
            DetailRow(Icons.Default.Build, Purple, "Service Type", ui.serviceType)
        }
    }
}

@Composable
private fun DetailRow(icon: ImageVector, tint: Color, label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFF8F9FF),
        border = BorderStroke(1.dp, Color(0xFFE6E9F8)),
    ) {
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(38.dp).clip(RoundedCornerShape(12.dp)).background(tint.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) { Icon(icon, null, tint = tint, modifier = Modifier.size(20.dp)) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(label, fontSize = 11.sp, color = Muted)
                Box(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
                        .background(tint.copy(alpha = 0.10f)).padding(horizontal = 10.dp, vertical = 6.dp),
                ) {
                    Text(
                        value.ifBlank { "—" },
                        fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Ink,
                    )
                }
            }
        }
    }
}

@Composable
private fun TrackRequestButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(28.dp),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        modifier = Modifier.fillMaxWidth().height(54.dp),
    ) {
        Box(
            Modifier.fillMaxSize().background(Brush.horizontalGradient(listOf(Purple, Blue))),
            contentAlignment = Alignment.Center,
        ) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = Color.White)
                Spacer(Modifier.weight(1f))
                Text("Track Your Request", color = Color.White, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Color.White)
            }
        }
    }
}

@Composable
private fun BackToHomeButton(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, Color(0xFFCBD3F2)),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = Ink),
    ) {
        Icon(Icons.Default.Home, null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text("Back to Home", fontSize = 13.sp)
    }
}