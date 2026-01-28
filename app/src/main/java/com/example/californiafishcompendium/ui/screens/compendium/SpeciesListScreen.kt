package com.example.californiafishcompendium.ui.screens.compendium

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
 * Species list screen - shows subspecies for a category (e.g., Rainbow Trout, Brown Trout)
 */
@Composable
fun SpeciesListScreen(
    categoryId: String,
    onNavigateBack: () -> Unit,
    onNavigateToFishDetail: (String) -> Unit
) {
    val category = FishCategoryData.allCategories.find { it.id == categoryId }
    val species = FishData.getFishByCategory(categoryId)
    
    var searchQuery by remember { mutableStateOf("") }
    
    val filteredSpecies = if (searchQuery.isBlank()) {
        species
    } else {
        species.filter { 
            it.name.contains(searchQuery, ignoreCase = true) ||
            it.scientificName.contains(searchQuery, ignoreCase = true)
        }
    }
    
    val headerColor = if (category?.waterType == WaterType.SALTWATER) SaltwaterBlue else FreshwaterGreen
    
    Scaffold(
        containerColor = SandyCreamLight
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
                                colors = listOf(headerColor, headerColor.copy(alpha = 0.7f))
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 40.dp)
                    ) {
                        // Back button
                        IconButton(
                            onClick = onNavigateBack,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                        
                        // Title row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = category?.name ?: "Fish",
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Species",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = "${species.size} varieties",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                            }
                            Text(
                                text = category?.iconEmoji ?: "🐟",
                                fontSize = 56.sp
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Category description
                        if (category != null) {
                            Text(
                                text = category.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.8f),
                                modifier = Modifier.padding(horizontal = 20.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        // Search bar
                        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                            SearchField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                placeholder = "Search species..."
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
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
            
            // Species cards
            items(filteredSpecies) { fish ->
                FishSpeciesCard(
                    fish = fish,
                    onClick = { onNavigateToFishDetail(fish.id) },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
            }
            
            // Empty state
            if (filteredSpecies.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "🔍", fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No species found",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondary
                        )
                        Text(
                            text = "Try a different search term",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SpeciesListScreenPreview() {
    CaliforniaFishCompendiumTheme {
        SpeciesListScreen(
            categoryId = "trout",
            onNavigateBack = {},
            onNavigateToFishDetail = {}
        )
    }
}
