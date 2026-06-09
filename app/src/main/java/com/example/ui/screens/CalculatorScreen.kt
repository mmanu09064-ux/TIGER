package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.models.EventBooking
import com.example.ui.theme.*
import com.example.ui.utils.EventData
import com.example.ui.viewmodel.TigerEventsViewModel

// Send Booking to WhatsApp
fun sendWhatsAppBooking(context: Context, booking: EventBooking) {
    val message = """
🐅 *GOLDEN TIGER EVENTS BOOKING*
*CREATING UNFORGETTABLE EXPERIENCES*

*Customer ID:* TIGER-${booking.id}
*Name:* ${booking.customerName}
*Phone:* ${booking.customerPhone}

*📅 Event Details:*
• Type: ${booking.eventType}
• Date: ${booking.eventDate}
• Location: ${booking.location}
• Planned Duration: ${booking.durationHours} Hours

*🎨 Selected Decors:*
${if (booking.selectedDecors.isNotEmpty()) "• " + booking.selectedDecors.split(", ").joinToString("\n• ") else "• None Selected"}

*💄 Makeup & Styling Option:*
• ${booking.makeupOption}

*🚚 Freight & Vehicle transport:*
• ${if (booking.vehicleProvidedByCustomer) "Customer providing vehicle" else "Tiger Event Management freight dispatch"}
• Waiting hours: ${booking.vehicleWaitingHours} hrs

*💰 Quote Estimates:*
• Base Labor: Rs. ${booking.laborCharge.toInt()}
• Bridal/Styling Makeup: Rs. ${booking.makeupCharge.toInt()}
• Extension Fee (500/hr): Rs. ${booking.extensionCharge.toInt()}
• Vehicle Waiting (200/hr): Rs. ${booking.vehicleWaitingCharge.toInt()}
------------------------------
*⭐ TOTAL NET QUOTE AMOUNT:* *Rs. ${booking.totalQuoteAmount.toInt()}*

_Booked offline 24/7 via Tiger Event Management Application._
    """.trimIndent()
    try {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            val encodedMessage = java.net.URLEncoder.encode(message, "UTF-8")
            data = Uri.parse("https://api.whatsapp.com/send?phone=919538947177&text=$encodedMessage")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "WhatsApp not installed. Quote details copied to clipboard!", Toast.LENGTH_LONG).show()
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
        val clip = android.content.ClipData.newPlainText("Tiger Event Management Quote", message)
        clipboard.setPrimaryClip(clip)
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    viewModel: TigerEventsViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Gather StateFlows
    val name by viewModel.calcCustomerName.collectAsState()
    val phone by viewModel.calcCustomerPhone.collectAsState()
    val location by viewModel.calcLocation.collectAsState()
    val eventType by viewModel.calcEventType.collectAsState()
    val date by viewModel.calcEventDate.collectAsState()
    val selectedDecors by viewModel.calcSelectedDecors.collectAsState()
    val durationHours by viewModel.calcDurationHours.collectAsState()
    val extensionHours by viewModel.calcExtensionHours.collectAsState()
    val vehicleProvidedByCustomer by viewModel.calcVehicleProvidedByCustomer.collectAsState()
    val vehicleWaitingHours by viewModel.calcVehicleWaitingHours.collectAsState()
    val makeupOption by viewModel.calcMakeupOption.collectAsState()

    // Calculations
    val laborCost by viewModel.calculatedLabor.collectAsState()
    val extensionCost by viewModel.calculatedExtension.collectAsState()
    val waitingCost by viewModel.calculatedVehicleWaiting.collectAsState()
    val makeupCost by viewModel.calculatedMakeup.collectAsState()
    val totalCost by viewModel.calculatedTotal.collectAsState()

    var showSuccessDialog by remember { mutableStateOf(false) }
    var lastSubmittedBooking by remember { mutableStateOf<EventBooking?>(null) }
    var makeupExpanded by remember { mutableStateOf(false) }

    val eventTypes = listOf("Marriage", "Birthday", "Home Inauguration", "Party", "Kitty Party")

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
            // Before Call Screen Option
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("before_call_card"),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark),
                    border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Chat,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Want Custom Themes first?",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextIvory
                                )
                                Text(
                                    text = "Speak to our master coordinator directly",
                                    fontSize = 10.sp,
                                    color = TextAsh
                                )
                            }
                        }
                        Button(
                            onClick = {
                                val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:9538947177"))
                                context.startActivity(callIntent)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = null,
                                tint = VelvetBlack,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Call Coordinator",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = VelvetBlack
                            )
                        }
                    }
                }
            }

            // Customer Details Header
            item {
                Text(
                    text = "1. Customer & Event Scope",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary,
                    modifier = Modifier.padding(bottom = 2.dp)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { viewModel.calcCustomerName.value = it },
                            label = { Text("Customer Name") },
                            leadingIcon = { Icon(Icons.Default.Person, null, tint = GoldPrimary) },
                            modifier = Modifier.fillMaxWidth().testTag("input_cust_name"),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GoldPrimary,
                                focusedLabelColor = GoldPrimary,
                                unfocusedBorderColor = SlateMedium
                            )
                        )

                        OutlinedTextField(
                            value = phone,
                            onValueChange = { viewModel.calcCustomerPhone.value = it },
                            label = { Text("WhatsApp Contact Number") },
                            leadingIcon = { Icon(Icons.Default.Phone, null, tint = GoldPrimary) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            modifier = Modifier.fillMaxWidth().testTag("input_cust_phone"),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GoldPrimary,
                                focusedLabelColor = GoldPrimary,
                                unfocusedBorderColor = SlateMedium
                            )
                        )

                        OutlinedTextField(
                            value = location,
                            onValueChange = { viewModel.calcLocation.value = it },
                            label = { Text("Event Location (Hall / Address in Bangalore)") },
                            leadingIcon = { Icon(Icons.Default.LocationOn, null, tint = GoldPrimary) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GoldPrimary,
                                focusedLabelColor = GoldPrimary,
                                unfocusedBorderColor = SlateMedium
                            )
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = date,
                                onValueChange = { viewModel.calcEventDate.value = it },
                                label = { Text("Event Date") },
                                placeholder = { Text("e.g. 15 Oct 2025") },
                                leadingIcon = { Icon(Icons.Default.DateRange, null, tint = GoldPrimary) },
                                modifier = Modifier.weight(1f),
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = GoldPrimary,
                                    focusedLabelColor = GoldPrimary,
                                    unfocusedBorderColor = SlateMedium
                                )
                            )

                            // Event Type Picker Inline Flow
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Event Type",
                                    fontSize = 11.sp,
                                    color = GoldPrimary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(SlateMedium, RoundedCornerShape(8.dp))
                                        .border(1.dp, SlateMedium, RoundedCornerShape(8.dp))
                                        .height(56.dp)
                                        .clickable { },
                                    contentAlignment = Alignment.Center
                                ) {
                                    // Row Picker
                                    var showTypeMenu by remember { mutableStateOf(false) }
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .clickable { showTypeMenu = true }
                                            .padding(horizontal = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(text = eventType, fontSize = 14.sp, color = TextIvory)
                                        Icon(Icons.Default.ArrowDropDown, null, tint = GoldPrimary)
                                    }
                                    DropdownMenu(
                                        expanded = showTypeMenu,
                                        onDismissRequest = { showTypeMenu = false },
                                        modifier = Modifier.background(CharcoalDark)
                                    ) {
                                        eventTypes.forEach { type ->
                                            DropdownMenuItem(
                                                text = { Text(text = type, color = TextIvory) },
                                                onClick = {
                                                    viewModel.calcEventType.value = type
                                                    showTypeMenu = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Decorations Selector
            item {
                Text(
                    text = "2. Select Decoration Needs",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Choose event categories for decorations (Multiple options allowed):",
                            fontSize = 12.sp,
                            color = TextAsh,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            EventData.categories.filter { it != "Bridal Makeup & Styling" }.forEach { category ->
                                val selected = selectedDecors.contains(category)
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        val current = selectedDecors.toMutableSet()
                                        if (selected) current.remove(category) else current.add(category)
                                        viewModel.calcSelectedDecors.value = current
                                    },
                                    label = { Text(text = category, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = GoldPrimary,
                                        selectedLabelColor = VelvetBlack,
                                        containerColor = SlateMedium,
                                        labelColor = TextAsh
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selected,
                                        selectedBorderColor = GoldPrimary,
                                        borderColor = Color.Transparent
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Makeup Selector
            item {
                Text(
                    text = "3. Bridal Makeup & Hairstyling (Grooming)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Highly sought-after South Indian bridal braids styled with gold jewelry, fresh jasmine strings, and Kanjeevaram draping:",
                            fontSize = 12.sp,
                            color = TextAsh,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(SlateMedium, RoundedCornerShape(8.dp))
                                .border(1.dp, GoldPrimary.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                                .height(56.dp)
                                .clickable { makeupExpanded = true },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Face, null, tint = GoldPrimary, modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = if (makeupOption == "None") "Select Makeup Styling Service..." else makeupOption,
                                        fontSize = 13.sp,
                                        color = TextIvory,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Icon(Icons.Default.ArrowDropDown, null, tint = GoldPrimary)
                            }

                            DropdownMenu(
                                expanded = makeupExpanded,
                                onDismissRequest = { makeupExpanded = false },
                                modifier = Modifier
                                    .fillMaxWidth(0.9f)
                                    .background(CharcoalDark)
                            ) {
                                DropdownMenuItem(
                                    text = { Text("None (No grooming needed)", color = TextIvory) },
                                    onClick = {
                                        viewModel.calcMakeupOption.value = "None"
                                        makeupExpanded = false
                                    }
                                )
                                EventData.makeupServices.forEach { service ->
                                    DropdownMenuItem(
                                        text = {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(service.name, modifier = Modifier.weight(1f), color = TextIvory)
                                                Text("Rs. ${service.tigerPrice.toInt()}", fontWeight = FontWeight.Bold, color = GoldAccent)
                                            }
                                        },
                                        onClick = {
                                            viewModel.calcMakeupOption.value = service.name
                                            makeupExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        if (makeupOption != "None") {
                            val activeServ = EventData.makeupServices.firstOrNull { it.name == makeupOption }
                            if (activeServ != null) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 12.dp)
                                        .background(VelvetBlack, RoundedCornerShape(8.dp))
                                        .padding(12.dp)
                                ) {
                                    Column {
                                        Text(
                                            text = "Selected Package Info:",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = GoldPrimary
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = activeServ.description,
                                            fontSize = 11.sp,
                                            color = TextAsh
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bangalore Pricing Comparison Panel
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark),
                    border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Compare, null, tint = GoldPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Bangalore Price Comparison",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextIvory
                            )
                        }
                        Text(
                            text = "How Tiger Event Management guarantees cooperative and friendly local pricing vs standard market rates:",
                            fontSize = 11.sp,
                            color = TextAsh,
                            modifier = Modifier.padding(vertical = 6.dp)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // Rows of comparison
                        listOf(
                            Triple("Bridal HD Makeup & Saree Pleating", "Rs. 18,000", "Rs. 12,000 (Saves 33%)"),
                            Triple("Classic South Indian Temple Braid", "Rs. 5,000", "Rs. 3,000 (Saves Rs. 2000!)"),
                            Triple("Stage Setup Garlands Backdrop", "Rs. 15,000", "Rs. 9,000 (Saves Rs. 6000!)"),
                            Triple("Ganesha Flower Shrine (Home Puja)", "Rs. 6,500", "Rs. 4,500 (Saves 30%)")
                        ).forEach { row ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(row.first, fontSize = 11.sp, color = TextAsh, modifier = Modifier.weight(1.5f))
                                Text(row.second, fontSize = 11.sp, color = TextAsh, textDecoration = TextDecoration.LineThrough, modifier = Modifier.weight(0.7f), textAlign = TextAlign.End)
                                Text(row.third, fontSize = 11.sp, color = AccentGreen, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.3f), textAlign = TextAlign.End)
                            }
                        }
                    }
                }
            }

            // Event Hours & Extra fees
            item {
                Text(
                    text = "4. Setup Service Extensions & Vehicle Waiting Charge",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Slider for scheduled duration
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Scheduled Event Duration", fontSize = 12.sp, color = TextIvory)
                                Text("$durationHours Hours", fontSize = 12.sp, color = GoldPrimary, fontWeight = FontWeight.Bold)
                            }
                            Slider(
                                value = durationHours.toFloat(),
                                onValueChange = { viewModel.calcDurationHours.value = it.toInt() },
                                valueRange = 2f..72f,
                                steps = 70,
                                colors = SliderDefaults.colors(
                                    thumbColor = GoldPrimary,
                                    activeTrackColor = GoldPrimary,
                                    inactiveTrackColor = SlateMedium
                                )
                            )
                        }

                        // Slider for extra extensions
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text("Requested Extension (Over-schedule)", fontSize = 12.sp, color = TextIvory)
                                    Text("+ Rs. 500 extra per hour surcharge", fontSize = 9.sp, color = TextAsh)
                                }
                                Text("$extensionHours Hours", fontSize = 12.sp, color = TigerOrangeLight, fontWeight = FontWeight.Bold)
                            }
                            Slider(
                                value = extensionHours.toFloat(),
                                onValueChange = { viewModel.calcExtensionHours.value = it.toInt() },
                                valueRange = 0f..24f,
                                steps = 24,
                                colors = SliderDefaults.colors(
                                    thumbColor = TigerOrange,
                                    activeTrackColor = TigerOrange,
                                    inactiveTrackColor = SlateMedium
                                )
                            )
                        }

                        // Divider
                        Divider(color = SlateMedium)

                        // Vehicle Provided by customer toggle
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Vehicle / Item Loading Mode",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextIvory
                                )
                                Text(
                                    text = if (vehicleProvidedByCustomer) "Customer provides the loading vehicle" else "Tiger Event Management sends delivery vehicle (Freight applies)",
                                    fontSize = 10.sp,
                                    color = TextAsh
                                )
                            }
                            Switch(
                                checked = vehicleProvidedByCustomer,
                                onCheckedChange = { viewModel.calcVehicleProvidedByCustomer.value = it },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = GoldAccent,
                                    checkedTrackColor = GoldPrimary.copy(alpha = 0.5f),
                                    uncheckedThumbColor = TextAsh,
                                    uncheckedTrackColor = SlateMedium
                                )
                            )
                        }

                        // Vehicle waiting charges Rs 200/hr
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text("Vehicle On-Site Waiting / Loading Delay", fontSize = 12.sp, color = TextIvory)
                                    Text("+ Rs. 200 per hour waiting charge", fontSize = 9.sp, color = TextAsh)
                                }
                                Text("$vehicleWaitingHours Hours", fontSize = 12.sp, color = GoldPrimary, fontWeight = FontWeight.Bold)
                            }
                            Slider(
                                value = vehicleWaitingHours.toFloat(),
                                onValueChange = { viewModel.calcVehicleWaitingHours.value = it.toInt() },
                                valueRange = 0f..12f,
                                steps = 12,
                                colors = SliderDefaults.colors(
                                    thumbColor = GoldPrimary,
                                    activeTrackColor = GoldPrimary,
                                    inactiveTrackColor = SlateMedium
                                )
                            )
                        }
                    }
                }
            }

            // Summary Quotation Breakdown
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    border = BorderStroke(1.5.dp, GoldPrimary)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "✨ ESTIMATED QUOTATION BREAKDOWN",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldPrimary,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        val decorSelectedCount = selectedDecors.size
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Base Decoration Setup & Labor ($decorSelectedCount decors)", fontSize = 12.sp, color = TextIvory)
                            Text("Rs. ${laborCost.toInt()}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextIvory)
                        }

                        if (makeupOption != "None") {
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Grooming ($makeupOption)", fontSize = 12.sp, color = TextIvory)
                                Text("Rs. ${makeupCost.toInt()}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextIvory)
                            }
                        }

                        if (extensionHours > 0) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Extra time extension ($extensionHours hrs)", fontSize = 12.sp, color = TextIvory)
                                Text("Rs. ${extensionCost.toInt()}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TigerOrangeLight)
                            }
                        }

                        if (vehicleWaitingHours > 0) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Vehicle onsite waiting ($vehicleWaitingHours hrs)", fontSize = 12.sp, color = TextIvory)
                                Text("Rs. ${waitingCost.toInt()}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GoldPrimary)
                            }
                        }

                        if (!vehicleProvidedByCustomer) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Tiger Event Management Vehicle Base Freight", fontSize = 12.sp, color = TextIvory)
                                Text("Rs. 1500", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextIvory)
                            }
                        }

                        Divider(modifier = Modifier.padding(vertical = 12.dp), color = CharcoalDark)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("⭐ TOTAL ESTIMATE", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = GoldPrimary)
                            Text("Rs. ${totalCost.toInt()}", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = GoldAccent)
                        }
                    }
                }
            }

            // Share & Reserve Button
            item {
                Button(
                    onClick = {
                        viewModel.submitBooking(
                            onSuccess = { booking ->
                                lastSubmittedBooking = booking
                                showSuccessDialog = true
                                sendWhatsAppBooking(context, booking)
                            },
                            onError = { error ->
                                Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
                            }
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("btn_lock_quote"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary)
                ) {
                    Icon(Icons.Default.Share, null, tint = VelvetBlack)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "LOCK QUOTE & SHARE ON WHATSAPP",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = VelvetBlack
                    )
                }
            }
        }

        // Beautiful booking confirmation dialog
        if (showSuccessDialog) {
            val booking = lastSubmittedBooking
            if (booking != null) {
                AlertDialog(
                    onDismissRequest = { showSuccessDialog = false },
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .background(AccentGreen.copy(alpha = 0.15f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Check, null, tint = AccentGreen, modifier = Modifier.size(32.dp))
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Quote Locked Successfully!",
                                color = TextIvory,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    },
                    text = {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "We have generated a personalized booking under Reference ID: TIGER-${booking.id}",
                                fontSize = 12.sp,
                                color = TextAsh,
                                textAlign = TextAlign.Center
                            )

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(SlateMedium, RoundedCornerShape(8.dp))
                                    .padding(8.dp)
                            ) {
                                Column {
                                    Text("Customer Ref: ${booking.customerName}", fontSize = 11.sp, color = TextIvory, fontWeight = FontWeight.Bold)
                                    Text("Event: ${booking.eventType} on ${booking.eventDate}", fontSize = 11.sp, color = TextAsh)
                                    Text("Location: ${booking.location}", fontSize = 11.sp, color = TextAsh)
                                    Text("Locked Quote: Rs. ${booking.totalQuoteAmount.toInt()}", fontSize = 12.sp, color = GoldAccent, fontWeight = FontWeight.Bold)
                                }
                            }

                            Text(
                                "An automated WhatsApp booking receipt has been generated. Press of WhatsApp to finalize the arrangements with us directly!",
                                fontSize = 11.sp,
                                color = TextAsh,
                                textAlign = TextAlign.Center
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                showSuccessDialog = false
                                viewModel.clearForm()
                            },
                            colors = ButtonDefaults.textButtonColors(contentColor = GoldPrimary)
                        ) {
                            Text("Done (Reset Form)", fontWeight = FontWeight.Bold)
                        }
                    },
                    containerColor = CharcoalDark
                )
            }
        }
    }
}
