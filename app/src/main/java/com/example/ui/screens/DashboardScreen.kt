package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.TigerLogo
import com.example.ui.theme.*
import com.example.ui.utils.EventData

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardScreen(
    onNavigateToTab: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 24.dp, bottom = 48.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Luxury Logo Header Block
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("logo_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.82f)),
                border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.25f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TigerLogo(showSubtitle = true)

                    Spacer(modifier = Modifier.height(16.dp))

                    // 24 Hours Availability Badge
                    Row(
                        modifier = Modifier
                            .background(
                                Brush.horizontalGradient(listOf(TigerOrange.copy(alpha = 0.25f), GoldPrimary.copy(alpha = 0.1f))),
                                RoundedCornerShape(12.dp)
                            )
                            .border(1.dp, GoldPrimary.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                            .padding(vertical = 6.dp, horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(8.dp),
                            shape = CircleShape,
                            color = AccentGreen
                        ) {}
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "24-HOUR BESPOKE SERVICE ONLINE",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = GoldAccent,
                            letterSpacing = 1.sp
                        )
                    }
                }
            }
        }

        // Quick Quote Action Row
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateToTab(1) } // Navigate to Quote Calculator Tab
                    .testTag("quick_quote_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Generate Booking Quote",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Interactive labor, vehicle waiting, extension & bridal makeup price comparison.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    IconButton(
                        onClick = { onNavigateToTab(1) },
                        modifier = Modifier
                            .size(44.dp)
                            .background(GoldAccent, CircleShape)
                            .testTag("quick_quote_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Calculate,
                            contentDescription = "Quotation Engine",
                            tint = VelvetBlack
                        )
                    }
                }
            }
        }

        // Active Worksite Tracker (Addresses knowing if we are went to other events to prevent schedule conflicts)
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Active Worksite Calendar",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GoldPrimary,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "Avoiding Overlap",
                        fontSize = 11.sp,
                        color = TextAsh
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "See where our decoration crew is working currently in Bangalore. Plan your bookings accordingly to secure your date!",
                    fontSize = 12.sp,
                    color = TextAsh,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                EventData.activeSchedules.forEach { schedule ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.75f)),
                        border = BorderStroke(
                            0.5.dp,
                            if (schedule.status == "In Progress") GoldPrimary.copy(alpha = 0.75f) else GoldSecondary.copy(alpha = 0.15f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .background(
                                        when (schedule.status) {
                                            "Completed" -> AccentGreen.copy(alpha = 0.15f)
                                            "In Progress" -> TigerOrange.copy(alpha = 0.15f)
                                            else -> GoldPrimary.copy(alpha = 0.1f)
                                        },
                                        RoundedCornerShape(8.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = when (schedule.status) {
                                        "Completed" -> Icons.Default.CheckCircle
                                        "In Progress" -> Icons.Default.HourglassBottom
                                        else -> Icons.Default.CalendarMonth
                                    },
                                    contentDescription = null,
                                    tint = when (schedule.status) {
                                        "Completed" -> AccentGreen
                                        "In Progress" -> TigerOrange
                                        else -> GoldPrimary
                                    },
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = schedule.hallName,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextIvory,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${schedule.eventType} • ${schedule.location}",
                                    fontSize = 11.sp,
                                    color = TextAsh,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = schedule.status,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = when (schedule.status) {
                                        "Completed" -> AccentGreen
                                        "In Progress" -> TigerOrange
                                        else -> GoldPrimary
                                    },
                                    modifier = Modifier
                                        .background(
                                            when (schedule.status) {
                                                "Completed" -> AccentGreen.copy(alpha = 0.15f)
                                                "In Progress" -> TigerOrange.copy(alpha = 0.15f)
                                                else -> GoldPrimary.copy(alpha = 0.08f)
                                            },
                                            RoundedCornerShape(4.dp)
                                        )
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = schedule.dates,
                                    fontSize = 9.sp,
                                    color = TextAsh
                                )
                            }
                        }
                    }
                }
            }
        }

        // Contact Information Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("contact_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.75f)),
                border = BorderStroke(0.5.dp, GoldSecondary.copy(alpha = 0.15f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Contact Tiger Event Management",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = GoldPrimary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Contact Phone
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:9538947177"))
                                context.startActivity(callIntent)
                            }
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = "Phone icon",
                            tint = GoldPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "+91 9538947177",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextIvory
                            )
                            Text(
                                text = "Tap to call directly (24/7 Lines)",
                                fontSize = 10.sp,
                                color = TextAsh
                            )
                        }
                    }

                    Divider(modifier = Modifier.padding(vertical = 8.dp), color = SlateMedium)

                    // Contact Gmail
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val emailIntent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:manasmanas3236@gmail.com")).apply {
                                    putExtra(Intent.EXTRA_SUBJECT, "Tiger Event Management Inquiry")
                                    putExtra(Intent.EXTRA_TEXT, "Hi Tiger Event Management Team,\n\nI want to inquire about custom corporate/marriage decoration requirements...")
                                }
                                context.startActivity(Intent.createChooser(emailIntent, "Send Email"))
                            }
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Gmail icon",
                            tint = GoldPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "manasmanas3236@gmail.com",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextIvory
                            )
                            Text(
                                text = "Tap to send instant e-mail proposal",
                                fontSize = 10.sp,
                                color = TextAsh
                            )
                        }
                    }
                }
            }
        }

        // Trust Features Grid (Pre-made Customer Trust Badges)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "⭐ 4.9", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = GoldAccent)
                        Text(text = "Average Rating", fontSize = 10.sp, color = TextAsh)
                    }
                    Divider(modifier = Modifier.height(24.dp).width(1.dp), color = SlateMedium)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "250+", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = GoldPrimary)
                        Text(text = "Events Done", fontSize = 10.sp, color = TextAsh)
                    }
                    Divider(modifier = Modifier.height(24.dp).width(1.dp), color = SlateMedium)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Bangalore", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TigerOrangeLight)
                        Text(text = "Local pricing", fontSize = 10.sp, color = TextAsh)
                    }
                }
            }
        }
    }
}
