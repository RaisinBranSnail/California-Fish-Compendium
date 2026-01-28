package com.example.californiafishcompendium.ui.screens.compendium

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.sp
import com.example.californiafishcompendium.data.model.*
import com.example.californiafishcompendium.ui.components.*
import com.example.californiafishcompendium.ui.theme.*

/**
 * Main compendium screen - choose between Saltwater and Freshwater
 */
@Composable
fun CompendiumScreen(
    onNavigateBack: () -> Unit,
    onNavigateToCategory: (String) -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToFriends: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    
    Scaffold(
        containerColor = SandyCreamLight,
        bottomBar = {
            FishBottomNavigation(
                currentRoute = "compendium",
                onNavigate = { route ->
                    when (route) {
                        "home" -> onNavigateToHome()
                        "compendium" -> {}
                        "rankings" -> onNavigateToRankings()
                        "friends" -> onNavigateToFriends()
                        "profile" -> onNavigateToProfile()
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            // Header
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
                        // Title row with mascot
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Fish",
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Compendium",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = "Explore California's fish species",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                            }
                            Text(
                                text = "🐟",
                                fontSize = 64.sp
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        // Search bar
                        SearchField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = "Search fish species..."
                        )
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
            
            // Categories
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    SectionHeader(title = "Choose Water Type")
                    
                    WaterTypeCategoryCard(
                        waterType = WaterType.SALTWATER,
                        fishCount = FishCategoryData.saltwaterCategories.sumOf { it.subspeciesCount },
                        onClick = { onNavigateToCategory("saltwater") }
                    )
                    
                    WaterTypeCategoryCard(
                        waterType = WaterType.FRESHWATER,
                        fishCount = FishCategoryData.freshwaterCategories.sumOf { it.subspeciesCount },
                        onClick = { onNavigateToCategory("freshwater") }
                    )
                }
            }
            
            // Quick stats
            item {
                Spacer(modifier = Modifier.height(24.dp))
                
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Compendium Stats")
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatsCard(
                            icon = "🌊",
                            value = "${FishCategoryData.saltwaterCategories.size}",
                            label = "Saltwater Types",
                            backgroundColor = SaltwaterBlue.copy(alpha = 0.15f),
                            modifier = Modifier.weight(1f)
                        )
                        StatsCard(
                            icon = "🏞️",
                            value = "${FishCategoryData.freshwaterCategories.size}",
                            label = "Freshwater Types",
                            backgroundColor = FreshwaterGreen.copy(alpha = 0.15f),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = GoldenSunLight.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "🐠", fontSize = 28.sp)
                                Text(
                                    text = "${FishData.allFish.size}+",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Total Species",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(60.dp)
                                    .background(DividerColor)
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "📍", fontSize = 28.sp)
                                Text(
                                    text = "CA",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Native Species",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CompendiumScreenPreview() {
    CaliforniaFishCompendiumTheme {
        CompendiumScreen(
            onNavigateBack = {},
            onNavigateToCategory = {},
            onNavigateToHome = {},
            onNavigateToRankings = {},
            onNavigateToFriends = {},
            onNavigateToProfile = {}
        )
    }
}
