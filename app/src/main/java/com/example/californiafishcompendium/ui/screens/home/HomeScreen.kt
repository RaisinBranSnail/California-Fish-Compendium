package com.example.californiafishcompendium.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.californiafishcompendium.data.model.*
import com.example.californiafishcompendium.ui.components.*
import com.example.californiafishcompendium.ui.theme.*

/**
 * Home/Dashboard screen - main hub of the app
 */
@Composable
fun HomeScreen(
    onNavigateToCompendium: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToFriends: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToAddEntry: () -> Unit,
    onNavigateToEntryDetail: (String) -> Unit
) {
    val currentUser = SampleUsers.currentUser
    val recentEntries = SampleFishEntries.sampleEntries.take(3)
    
    Scaffold(
        containerColor = SandyCreamLight,
        bottomBar = {
            FishBottomNavigation(
                currentRoute = "home",
                onNavigate = { route ->
                    when (route) {
                        "home" -> {}
                        "compendium" -> onNavigateToCompendium()
                        "rankings" -> onNavigateToRankings()
                        "friends" -> onNavigateToFriends()
                        "profile" -> onNavigateToProfile()
                    }
                }
            )
        },
        floatingActionButton = {
            AddFishFAB(onClick = onNavigateToAddEntry)
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Header with gradient
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(OceanTeal, OceanTealLight)
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                            .padding(top = 40.dp)
                    ) {
                        // Welcome row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Welcome back,",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                                Text(
                                    text = "${currentUser.avatarEmoji} ${currentUser.username}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            IconButton(onClick = onNavigateToProfile) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Settings",
                                    tint = Color.White
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Stats cards row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatMiniCard(
                                icon = "🐟",
                                value = "${currentUser.totalCatches}",
                                label = "Catches",
                                modifier = Modifier.weight(1f)
                            )
                            StatMiniCard(
                                icon = "📏",
                                value = "${currentUser.largestCatch}\"",
                                label = "Biggest",
                                modifier = Modifier.weight(1f)
                            )
                            StatMiniCard(
                                icon = "👥",
                                value = "4",
                                label = "Friends",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    
                    // Curved bottom
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(24.dp)
                            .align(Alignment.BottomCenter)
                            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                            .background(SandyCreamLight)
                    )
                }
            }
            
            // Quick Actions
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Explore")
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    WaterTypeCategoryCard(
                        waterType = WaterType.SALTWATER,
                        fishCount = FishCategoryData.saltwaterCategories.size,
                        onClick = onNavigateToCompendium
                    )
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    WaterTypeCategoryCard(
                        waterType = WaterType.FRESHWATER,
                        fishCount = FishCategoryData.freshwaterCategories.size,
                        onClick = onNavigateToCompendium
                    )
                }
            }
            
            // Recent Catches
            item {
                SectionHeader(
                    title = "Recent Catches",
                    action = "See All",
                    onActionClick = onNavigateToRankings,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
                )
            }
            
            items(recentEntries) { entry ->
                FishEntryCard(
                    entry = entry,
                    onClick = { onNavigateToEntryDetail(entry.id) },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }
            
            // Top Ranked section
            item {
                SectionHeader(
                    title = "Top Ranked This Month",
                    action = "Rankings",
                    onActionClick = onNavigateToRankings,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
                )
            }
            
            items(SampleFishEntries.getRecentBySizeDesc().take(3).mapIndexed { index, entry -> 
                index + 1 to entry 
            }) { (rank, entry) ->
                FishEntryCard(
                    entry = entry,
                    rank = rank,
                    onClick = { onNavigateToEntryDetail(entry.id) },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    icon: String,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = icon, style = MaterialTheme.typography.titleLarge)
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    CaliforniaFishCompendiumTheme {
        HomeScreen(
            onNavigateToCompendium = {},
            onNavigateToRankings = {},
            onNavigateToFriends = {},
            onNavigateToProfile = {},
            onNavigateToAddEntry = {},
            onNavigateToEntryDetail = {}
        )
    }
}
