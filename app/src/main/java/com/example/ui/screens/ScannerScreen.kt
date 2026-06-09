package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.ui.viewmodel.TigerEventsViewModel
import kotlinx.coroutines.delay

@Composable
fun ScannerScreen(
    viewModel: TigerEventsViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val searchQuery by viewModel.searchQuoteQuery.collectAsState()
    val matchedQuote by viewModel.scannedCodeResult.collectAsState()
    val allBookings by viewModel.allBookings.collectAsState()

    var isScanning by remember { mutableStateOf(false) }
    var scanProgress by remember { mutableStateOf(0f) }

    // Floating laser line animation
    val infiniteTransition = rememberInfiniteTransition(label = "laser_anim")
    val laserYOffset by infiniteTransition.animateFloat(
        initialValue = 0.1f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOutQuad),
            repeatMode = RepeatMode.Reverse
        ),
        label = "laser_y"
    )

    // Trigger dummy scanner delay
    LaunchedEffect(isScanning) {
        if (isScanning) {
            delay(2200) // Simulated camera scan
            isScanning = false
            // Grab any booking or show toast
            if (allBookings.isNotEmpty()) {
                val luckyBooking = allBookings.first()
                viewModel.scannedCodeResult.value = luckyBooking
                Toast.makeText(context, "Scanned TIGER-${luckyBooking.id} successfully!", Toast.LENGTH_SHORT).show()
                // Update search bar state too
                viewModel.searchQuoteQuery.value = "TIGER-${luckyBooking.id}"
            } else {
                Toast.makeText(context, "Scanner initialized. No local customer bookings found to load.", Toast.LENGTH_LONG).show()
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Title
            item {
                Text(
                    text = "Customer Identification Scanner",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary
                )
                Text(
                    text = "Search quotations instantly, display customer digital QR-cards, or scan physical bookings.",
                    fontSize = 11.sp,
                    color = TextAsh
                )
            }

            // Search Bar Input
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = {
                                viewModel.searchQuoteQuery.value = it
                                viewModel.searchAndUpdateScannedQuote(it)
                            },
                            label = { Text("Search by ID / Phone / Name") },
                            placeholder = { Text("e.g. Rajesh or 9538947177") },
                            leadingIcon = { Icon(Icons.Default.Search, null, tint = GoldPrimary) },
                            modifier = Modifier.fillMaxWidth().testTag("scanner_search"),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GoldPrimary,
                                focusedLabelColor = GoldPrimary,
                                unfocusedBorderColor = SlateMedium
                            )
                        )

                        // Launch Simulated Scanner button
                        Button(
                            onClick = { isScanning = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("btn_trigger_scanner"),
                            colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.QrCodeScanner, null, tint = VelvetBlack)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("LAUNCH TIGER QR/BARCODE SCANNER", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = VelvetBlack)
                        }
                    }
                }
            }

            // Simulated Viewfinder
            if (isScanning) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.Black),
                        border = BorderStroke(1.5.dp, GoldPrimary)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            // Target Box frame
                            Canvas(modifier = Modifier.size(160.dp)) {
                                val sizePx = size.width
                                val length = 32.dp.toPx()
                                val thickness = 4.dp.toPx()

                                // Draw Corner brackets
                                // Top Left
                                drawRect(color = GoldPrimary, topLeft = Offset(0f, 0f), size = Size(length, thickness))
                                drawRect(color = GoldPrimary, topLeft = Offset(0f, 0f), size = Size(thickness, length))
                                // Top Right
                                drawRect(color = GoldPrimary, topLeft = Offset(sizePx - length, 0f), size = Size(length, thickness))
                                drawRect(color = GoldPrimary, topLeft = Offset(sizePx - thickness, 0f), size = Size(thickness, length))
                                // Bottom Left
                                drawRect(color = GoldPrimary, topLeft = Offset(0f, sizePx - thickness), size = Size(length, thickness))
                                drawRect(color = GoldPrimary, topLeft = Offset(0f, sizePx - length), size = Size(thickness, length))
                                // Bottom Right
                                drawRect(color = GoldPrimary, topLeft = Offset(sizePx - length, sizePx - thickness), size = Size(length, thickness))
                                drawRect(color = GoldPrimary, topLeft = Offset(sizePx - thickness, sizePx - length), size = Size(thickness, length))

                                // Draw laser scanning sweep line
                                val laserY = sizePx * laserYOffset
                                drawLine(
                                    color = TigerOrangeLight,
                                    start = Offset(6f, laserY),
                                    end = Offset(sizePx - 6f, laserY),
                                    strokeWidth = 3.dp.toPx()
                                )
                            }

                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                CircularProgressIndicator(color = GoldPrimary, modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    "Simulating Camera & Laser alignment...",
                                    color = TextIvory,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Retrieval details result Card
            item {
                AnimatedContent(
                    targetState = matchedQuote,
                    transitionSpec = {
                        slideInVertically { h -> h } + fadeIn() togetherWith slideOutVertically { h -> -h } + fadeOut()
                    },
                    label = "quote_retrieval"
                ) { quote ->
                    if (quote != null) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_search_result"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark),
                            border = BorderStroke(1.dp, GoldPrimary)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Tiger Estimate Found",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldPrimary,
                                        modifier = Modifier
                                            .background(GoldPrimary.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                    IconButton(onClick = { viewModel.scannedCodeResult.value = null }) {
                                        Icon(Icons.Default.Close, null, tint = TextAsh)
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(text = quote.customerName, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextIvory)
                                        Text(text = "Phone: ${quote.customerPhone}", fontSize = 11.sp, color = TextAsh)
                                    }

                                    // Display Custom Simulated QR Block
                                    Box(
                                        modifier = Modifier
                                            .size(60.dp)
                                            .background(Color.White, RoundedCornerShape(6.dp))
                                            .padding(4.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        // Draw a simple procedural QR pattern using lines or Canvas!
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            drawRect(color = Color.Black, topLeft = Offset(0f, 0f), size = Size(16f, 16f))
                                            drawRect(color = Color.Black, topLeft = Offset(size.width - 16f, 0f), size = Size(16f, 16f))
                                            drawRect(color = Color.Black, topLeft = Offset(0f, size.height - 16f), size = Size(16f, 16f))
                                            drawRect(color = Color.Black, topLeft = Offset(size.width / 2f - 6f, size.height / 2f - 6f), size = Size(12f, 12f))

                                            // Random dots for code
                                            drawRect(color = Color.Black, topLeft = Offset(4f, 22f), size = Size(8f, 8f))
                                            drawRect(color = Color.Black, topLeft = Offset(24f, 12f), size = Size(6f, 12f))
                                            drawRect(color = Color.Black, topLeft = Offset(18f, 32f), size = Size(14f, 8f))
                                            drawRect(color = Color.Black, topLeft = Offset(36f, 24f), size = Size(10f, 14f))
                                        }
                                    }
                                }

                                Divider(modifier = Modifier.padding(vertical = 12.dp), color = SlateMedium)

                                // Location Details
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LocationOn, null, tint = GoldPrimary, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = "Hall: ${quote.location}", fontSize = 11.sp, color = TextIvory)
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.DateRange, null, tint = GoldPrimary, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = "Scheduled: ${quote.eventDate} (${quote.eventType})", fontSize = 11.sp, color = TextIvory)
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                val itemsList = quote.selectedDecors
                                val makeup = quote.makeupOption
                                if (itemsList.isNotEmpty() || makeup != "None") {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(VelvetBlack, RoundedCornerShape(8.dp))
                                            .padding(10.dp)
                                    ) {
                                        Column {
                                            Text("Setup Checklist:", fontSize = 9.sp, color = GoldPrimary, fontWeight = FontWeight.Bold)
                                            if (itemsList.isNotEmpty()) {
                                                Text("• Decors: $itemsList", fontSize = 10.sp, color = TextIvory)
                                            }
                                            if (makeup != "None") {
                                                Text("• Styling: $makeup", fontSize = 10.sp, color = TextIvory)
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("Net Payable Quote", fontSize = 9.sp, color = TextAsh)
                                        Text("Rs. ${quote.totalQuoteAmount.toInt()}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = GoldAccent)
                                    }

                                    // Retrigger WhatsApp button
                                    IconButton(
                                        onClick = { sendWhatsAppBooking(context, quote) },
                                        modifier = Modifier
                                            .size(44.dp)
                                            .background(AccentGreen, CircleShape)
                                    ) {
                                        Icon(Icons.Default.Share, "WhatsApp share", tint = VelvetBlack)
                                    }
                                }
                            }
                        }
                    } else if (searchQuery.trim().isNotEmpty()) {
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                        ) {
                            Text(
                                "No active bookings match \"$searchQuery\". Fill in the booking form to create one!",
                                fontSize = 11.sp,
                                color = TextAsh,
                                modifier = Modifier.padding(16.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        // Empty tracker guidelines
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.5f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(Icons.Default.QrCode, null, tint = TextAsh.copy(alpha = 0.6f), modifier = Modifier.size(40.dp))
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "Your Active Estimates list is empty or search is clear. Build a quote first, then lookup or scan customer receipts immediately here.",
                                    fontSize = 11.sp,
                                    color = TextAsh,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
