package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.PhotoAlbum
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui.theme.*
import com.example.ui.utils.EventPhoto
import com.example.ui.utils.EventData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(
    selectedCategory: String,
    onCategoryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var activeLightboxPhoto by remember { mutableStateOf<EventPhoto?>(null) }
    var realSitesOnly by remember { mutableStateOf(false) }

    // Tab Filters
    val tabs = listOf("All") + EventData.categories

    // Filtered Photos List
    val filteredPhotos = EventData.photos.filter { photo ->
        val categoryMatch = selectedCategory == "All" || photo.category == selectedCategory
        val siteMatch = !realSitesOnly || photo.isRealSite
        categoryMatch && siteMatch
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Horizontal scrollable Categories bar
            ScrollableTabRow(
                selectedTabIndex = tabs.indexOf(selectedCategory).coerceAtLeast(0),
                edgePadding = 16.dp,
                containerColor = CharcoalDark.copy(alpha = 0.82f),
                contentColor = GoldPrimary,
                indicator = { tabPositions ->
                    if (tabPositions.isNotEmpty()) {
                        val index = tabs.indexOf(selectedCategory).coerceAtLeast(0)
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[index]),
                            color = GoldPrimary
                        )
                    }
                }
            ) {
                tabs.forEach { tab ->
                    Tab(
                        selected = selectedCategory == tab,
                        onClick = { onCategoryChange(tab) },
                        text = {
                            Text(
                                text = tab,
                                fontSize = 12.sp,
                                fontWeight = if (selectedCategory == tab) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        selectedContentColor = GoldPrimary,
                        unselectedContentColor = TextAsh
                    )
                }
            }

            // Real Site filter and Quick Help
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Trust builder filter toggle
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(SlateMedium, RoundedCornerShape(12.dp))
                        .clickable { realSitesOnly = !realSitesOnly }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = "Verified Icon",
                        tint = if (realSitesOnly) GoldPrimary else TextAsh,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Real Customer Sites",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (realSitesOnly) GoldPrimary else TextAsh
                    )
                }

                Text(
                    text = "${filteredPhotos.size} Designs Found",
                    fontSize = 11.sp,
                    color = TextAsh
                )
            }

            if (filteredPhotos.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.PhotoAlbum,
                            contentDescription = null,
                            tint = TextAsh,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "No matching designs in this category.",
                            color = TextAsh,
                            fontSize = 13.sp
                        )
                    }
                }
            } else {
                // Photo Grid
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 12.dp),
                    contentPadding = PaddingValues(bottom = 90.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredPhotos, key = { it.id }) { photo ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(230.dp)
                                .clickable { activeLightboxPhoto = photo }
                                .testTag("photo_card_${photo.id}"),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                // High quality Unsplash Image loaded via Coil
                                AsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(photo.imageUrl)
                                        .crossfade(true)
                                        .build(),
                                    contentDescription = photo.title,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(150.dp)
                                )

                                // Real Event / Site Badges
                                if (photo.isRealSite) {
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(6.dp)
                                            .background(VelvetBlack.copy(alpha = 0.85f), RoundedCornerShape(6.dp))
                                            .border(0.5.dp, GoldPrimary, RoundedCornerShape(6.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Verified,
                                            contentDescription = "Real",
                                            tint = GoldAccent,
                                            modifier = Modifier.size(10.dp)
                                        )
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text(
                                            text = "On-Site",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextIvory
                                        )
                                    }
                                }

                                // Popular Design badge
                                if (photo.isPopular) {
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(6.dp)
                                            .background(TigerOrange.copy(alpha = 0.9f), RoundedCornerShape(6.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ElectricBolt,
                                            contentDescription = "Popular",
                                            tint = TextIvory,
                                            modifier = Modifier.size(9.dp)
                                        )
                                        Spacer(modifier = Modifier.width(2.dp))
                                        Text(
                                            text = "POPULAR",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = TextIvory
                                        )
                                    }
                                }

                                // Text block
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .fillMaxWidth()
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(Color.Transparent, CharcoalDark.copy(alpha = 0.4f), CharcoalDark)
                                            )
                                        )
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = photo.title,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextIvory,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(1.dp))
                                    Text(
                                        text = if (photo.isRealSite) "@ ${photo.siteName}" else photo.category,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (photo.isRealSite) GoldPrimary else TextAsh,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Beautiful Full-Screen Lightbox View with animations!
        AnimatedVisibility(
            visible = activeLightboxPhoto != null,
            enter = fadeIn() + expandIn(expandFrom = Alignment.Center),
            exit = fadeOut() + shrinkOut(shrinkTowards = Alignment.Center)
        ) {
            val photo = activeLightboxPhoto
            if (photo != null) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.95f))
                        .testTag("lightbox_overlay"),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Close floating button
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            IconButton(
                                onClick = { activeLightboxPhoto = null },
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(CharcoalDark, CircleShape)
                                    .testTag("btn_close_lightbox")
                            ) {
                                Icon(Icons.Default.Close, "Close Preview", tint = TextIvory)
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Large Image
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.5f))
                        ) {
                            AsyncImage(
                                model = ImageRequest.Builder(context)
                                    .data(photo.imageUrl)
                                    .crossfade(true)
                                    .build(),
                                contentDescription = photo.title,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 400.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Bottom Text Card Info
                        Card(
                            modifier = Modifier.fillMaxWidth(0.95f),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.85f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = photo.title,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldAccent
                                    )
                                    if (photo.isRealSite) {
                                        Text(
                                            text = "AUTHENTIC SITE",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = AccentGreen,
                                            modifier = Modifier
                                                .background(AccentGreen.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = photo.description,
                                    fontSize = 12.sp,
                                    color = TextIvory
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = null,
                                        tint = GoldPrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (photo.isRealSite) "Captured: ${photo.siteName}" else "Category: ${photo.category}",
                                        fontSize = 10.sp,
                                        color = TextAsh
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
