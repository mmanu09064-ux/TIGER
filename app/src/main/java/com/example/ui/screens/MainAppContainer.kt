package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.ui.viewmodel.TigerEventsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContainer(
    viewModel: TigerEventsViewModel,
    modifier: Modifier = Modifier
) {
    var selectedTabIndex by remember { mutableStateOf(0) }
    var galleryCategory by remember { mutableStateOf("All") }

    val navigationItems = listOf(
        Triple("Home", Icons.Default.Home, "home_tab"),
        Triple("Book Quote", Icons.Default.Calculate, "quote_tab"),
        Triple("Gallery", Icons.Default.Collections, "gallery_tab"),
        Triple("Reviews", Icons.Default.RateReview, "reviews_tab"),
        Triple("Site QR", Icons.Default.QrCodeScanner, "scanner_tab")
    )

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .luxuryBackground()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        val isExpanded = maxWidth > 600.dp

        Row(modifier = Modifier.fillMaxSize()) {
            // Adaptive Navigation Rail for foldables / tablets (Canonical Supporting Pane/Expanded Layout)
            if (isExpanded) {
                NavigationRail(
                    containerColor = CharcoalDark.copy(alpha = 0.85f),
                    contentColor = GoldPrimary,
                    modifier = Modifier
                        .fillMaxHeight()
                        .testTag("nav_rail")
                ) {
                    Spacer(modifier = Modifier.height(24.dp))
                    IconButton(onClick = {}) {
                        Text("🐅", fontSize = 28.sp)
                    }
                    Spacer(modifier = Modifier.weight(1f))

                    navigationItems.forEachIndexed { index, item ->
                        NavigationRailItem(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            icon = { Icon(item.second, contentDescription = item.first) },
                            label = { Text(item.first, fontSize = 10.sp) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = VelvetBlack,
                                selectedTextColor = GoldPrimary,
                                indicatorColor = GoldPrimary,
                                unselectedIconColor = TextAsh,
                                unselectedTextColor = TextAsh
                            ),
                            modifier = Modifier.testTag(item.third)
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                }
            }

            // Main display screen frame with responsive width constraint
            Scaffold(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                containerColor = Color.Transparent,
                bottomBar = {
                    // Modern Bottom Navigation bar for mobile (Compact Screen Canonical layout)
                    if (!isExpanded) {
                        NavigationBar(
                            containerColor = CharcoalDark.copy(alpha = 0.92f),
                            tonalElevation = 8.dp,
                            modifier = Modifier
                                .navigationBarsPadding() // Safely offsets physical phone gesture pillows
                                .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                                .testTag("bottom_nav_bar")
                        ) {
                            navigationItems.forEachIndexed { index, item ->
                                NavigationBarItem(
                                    selected = selectedTabIndex == index,
                                    onClick = { selectedTabIndex = index },
                                    icon = { Icon(item.second, contentDescription = item.first) },
                                    label = { Text(item.first, fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = VelvetBlack,
                                        selectedTextColor = GoldPrimary,
                                        indicatorColor = GoldPrimary,
                                        unselectedIconColor = TextAsh,
                                        unselectedTextColor = TextAsh
                                    ),
                                    modifier = Modifier.testTag(item.third)
                                )
                            }
                        }
                    }
                }
            ) { paddingValues ->
                // Smooth transition reveals between core screen tabs
                AnimatedContent(
                    targetState = selectedTabIndex,
                    transitionSpec = {
                        (fadeIn(animationSpec = tween(220)) + scaleIn(initialScale = 0.94f, animationSpec = tween(220))) togetherWith
                        fadeOut(animationSpec = tween(220))
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    label = "tab_transitions"
                ) { targetIndex ->
                    when (targetIndex) {
                        0 -> DashboardScreen(
                            onNavigateToTab = { index ->
                                selectedTabIndex = index
                            }
                        )
                        1 -> CalculatorScreen(viewModel = viewModel)
                        2 -> GalleryScreen(
                            selectedCategory = galleryCategory,
                            onCategoryChange = { galleryCategory = it }
                        )
                        3 -> ReviewsScreen(viewModel = viewModel)
                        4 -> ScannerScreen(viewModel = viewModel)
                        else -> DashboardScreen(onNavigateToTab = {})
                    }
                }
            }
        }
    }
}
