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
 * Category list screen - shows fish categories for a water type (e.g., Trout, Bass, etc.)
 */
@Composable
fun CategoryListScreen(
    waterType: String,
    onNavigateBack: () -> Unit,
    onNavigateToSpecies: (String) -> Unit
) {
    val isSaltwater = waterType.lowercase() == "saltwater"
    val categories = if (isSaltwater) {
        FishCategoryData.saltwaterCategories
    } else {
        FishCategoryData.freshwaterCategories
    }
    
    val headerColor = if (isSaltwater) SaltwaterBlue else FreshwaterGreen
    val headerEmoji = if (isSaltwater) "🌊" else "🏞️"
    val title = if (isSaltwater) "Saltwater" else "Freshwater"
    
    var searchQuery by remember { mutableStateOf("") }
    
    val filteredCategories = if (searchQuery.isBlank()) {
        categories
    } else {
        categories.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }
    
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
                                    text = title,
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Fish Categories",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = "${categories.size} categories",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                            }
                            Text(
                                text = headerEmoji,
                                fontSize = 56.sp
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        // Search bar
                        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                            SearchField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                placeholder = "Search categories..."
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
            
            // Category cards
            items(filteredCategories) { category ->
                FishCategoryCard(
                    category = category,
                    onClick = { onNavigateToSpecies(category.id) },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
            }
            
            // Empty state
            if (filteredCategories.isEmpty()) {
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
                            text = "No categories found",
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
fun CategoryListScreenPreview() {
    CaliforniaFishCompendiumTheme {
        CategoryListScreen(
            waterType = "freshwater",
            onNavigateBack = {},
            onNavigateToSpecies = {}
        )
    }
}
