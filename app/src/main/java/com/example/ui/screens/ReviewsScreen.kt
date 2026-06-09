package com.example.ui.screens

import android.widget.Toast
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.models.CustomerReview
import com.example.ui.theme.*
import com.example.ui.utils.EventData
import com.example.ui.viewmodel.TigerEventsViewModel

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ReviewsScreen(
    viewModel: TigerEventsViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val reviews by viewModel.allReviews.collectAsState()

    // Form inputs states
    var showFormDialog by remember { mutableStateOf(false) }
    var inputName by remember { mutableStateOf("") }
    var inputCategory by remember { mutableStateOf("Floral Decorations") }
    var inputRating by remember { mutableStateOf(5) }
    var inputReviewText by remember { mutableStateOf("") }
    var categoryMenuExpanded by remember { mutableStateOf(false) }

    // Math for average ratings
    val totalReviewsCount = reviews.size
    val averageRating = if (reviews.isEmpty()) 4.9 else reviews.map { it.rating }.average()
    
    // Distribution counts
    val distribution = remember(reviews) {
        val counts = IntArray(6) // index 1..5
        for (rev in reviews) {
            val r = rev.rating.coerceIn(1..5)
            counts[r]++
        }
        counts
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
            // Aggregate Ratings Header Panel
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("reviews_header_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Average Big Score
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = String.format("%.1f", averageRating),
                                    fontSize = 44.sp,
                                    fontWeight = FontWeight.Black,
                                    color = GoldPrimary
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Row {
                                    repeat(5) { index ->
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = null,
                                            tint = if (index < averageRating.toInt()) GoldAccent else SlateMedium,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "$totalReviewsCount Reviews",
                                    fontSize = 11.sp,
                                    color = TextAsh
                                )
                            }

                            // Progress bars for 5 to 1星
                            Column(
                                modifier = Modifier.weight(1.5f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                (5 downTo 1).forEach { star ->
                                    val count = distribution[star]
                                    val pct = if (totalReviewsCount == 0) {
                                        // Default template distribution looks beautiful
                                        when (star) {
                                            5 -> 0.8f
                                            4 -> 0.15f
                                            else -> 0.05f
                                        }
                                    } else {
                                        count.toFloat() / totalReviewsCount
                                    }

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "$star ★",
                                            fontSize = 9.sp,
                                            color = TextAsh,
                                            modifier = Modifier.width(30.dp)
                                        )
                                        LinearProgressIndicator(
                                            progress = { pct },
                                            modifier = Modifier
                                                .weight(1.2f)
                                                .height(5.dp)
                                                .clip(CircleShape),
                                            color = GoldPrimary,
                                            trackColor = SlateMedium
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Trust info & write review button
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Authentic Customer Reviews",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = GoldPrimary
                    )

                    Button(
                        onClick = { showFormDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = CharcoalDark),
                        border = BorderStroke(1.dp, GoldPrimary),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp)
                    ) {
                        Icon(Icons.Default.Add, "write review", tint = GoldAccent, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Write Review", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GoldAccent)
                    }
                }
            }

            // Reviews List View
            if (reviews.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No reviews yet. Be the first to share your feedback!", color = TextAsh, fontSize = 12.sp)
                    }
                }
            } else {
                items(reviews, key = { it.id }) { review ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("review_card_${review.id}"),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    // Circular Initial Avatar
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(
                                                Brush.sweepGradient(
                                                    listOf(GoldPrimary, TigerOrange, GoldSecondary)
                                                )
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = review.customerName.take(1).uppercase(),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = VelvetBlack
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Column {
                                        Text(
                                            text = review.customerName,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextIvory
                                        )
                                        Text(
                                            text = review.eventCategory,
                                            fontSize = 9.sp,
                                            color = TextAsh
                                        )
                                    }
                                }

                                Row {
                                    repeat(5) { index ->
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = null,
                                            tint = if (index < review.rating) GoldAccent else SlateMedium,
                                            modifier = Modifier.size(11.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = review.reviewText,
                                fontSize = 12.sp,
                                color = TextIvory,
                                lineHeight = 16.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (review.isFeatured) {
                                    Text(
                                        text = "🏆 Featured Quote",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldPrimary,
                                        modifier = Modifier
                                            .background(GoldPrimary.copy(alpha = 0.1f), RoundedCornerShape(4.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                } else {
                                    Spacer(modifier = Modifier.width(1.dp))
                                }

                                Text(
                                    text = review.reviewDate,
                                    fontSize = 9.sp,
                                    color = TextAsh
                                )
                            }
                        }
                    }
                }
            }
        }

        // Submitting Review Dialog Form
        if (showFormDialog) {
            AlertDialog(
                onDismissRequest = { showFormDialog = false },
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Add Your Review", color = TextIvory, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        IconButton(onClick = { showFormDialog = false }) {
                            Icon(Icons.Default.Close, null, tint = TextAsh)
                        }
                    }
                },
                text = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = inputName,
                            onValueChange = { inputName = it },
                            label = { Text("Your Name (City Area)") },
                            modifier = Modifier.fillMaxWidth().testTag("review_input_name"),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GoldPrimary,
                                focusedLabelColor = GoldPrimary,
                                unfocusedBorderColor = SlateMedium
                            )
                        )

                        // Rating choose
                        Column {
                            Text("Select Star Rating", fontSize = 12.sp, color = TextAsh, modifier = Modifier.padding(bottom = 4.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                (1..5).forEach { star ->
                                    val isFilled = star <= inputRating
                                    Icon(
                                        imageVector = if (isFilled) Icons.Default.Star else Icons.Outlined.StarBorder,
                                        contentDescription = "$star stars",
                                        tint = if (isFilled) GoldAccent else TextAsh,
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clickable { inputRating = star }
                                    )
                                }
                            }
                        }

                        // Category Dropdown
                        Column {
                            Text("Service Category", fontSize = 12.sp, color = TextAsh, modifier = Modifier.padding(bottom = 4.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(SlateMedium, RoundedCornerShape(8.dp))
                                    .border(1.dp, SlateMedium, RoundedCornerShape(8.dp))
                                    .height(50.dp)
                                    .clickable { categoryMenuExpanded = true },
                                contentAlignment = Alignment.Center
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clickable { categoryMenuExpanded = true }
                                        .padding(horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = inputCategory, fontSize = 13.sp, color = TextIvory)
                                    Icon(Icons.Default.Star, null, tint = GoldPrimary, modifier = Modifier.size(14.dp))
                                }

                                DropdownMenu(
                                    expanded = categoryMenuExpanded,
                                    onDismissRequest = { categoryMenuExpanded = false },
                                    modifier = Modifier.background(CharcoalDark)
                                ) {
                                    EventData.categories.forEach { cat ->
                                        DropdownMenuItem(
                                            text = { Text(cat, color = TextIvory) },
                                            onClick = {
                                                inputCategory = cat
                                                categoryMenuExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = inputReviewText,
                            onValueChange = { inputReviewText = it },
                            label = { Text("Your Experience / Feedback") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(94.dp)
                                .testTag("review_input_text"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GoldPrimary,
                                focusedLabelColor = GoldPrimary,
                                unfocusedBorderColor = SlateMedium
                            )
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.submitReview(
                                customerName = inputName,
                                category = inputCategory,
                                rating = inputRating,
                                text = inputReviewText,
                                onSuccess = {
                                    showFormDialog = false
                                    // Reset fields
                                    inputName = ""
                                    inputReviewText = ""
                                    inputRating = 5
                                    Toast.makeText(context, "Review added reactively to local database!", Toast.LENGTH_SHORT).show()
                                },
                                onError = { e ->
                                    Toast.makeText(context, e, Toast.LENGTH_SHORT).show()
                                }
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary)
                    ) {
                        Text("Submit Review", fontWeight = FontWeight.Bold, color = VelvetBlack)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showFormDialog = false }) {
                        Text("Cancel", color = TextAsh)
                    }
                },
                containerColor = CharcoalDark
            )
        }
    }
}
