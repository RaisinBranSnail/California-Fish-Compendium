package com.example.californiafishcompendium.ui.screens.rankings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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

enum class RankingFilter {
    ALL_TIME, PAST_6_MONTHS
}

/**
 * Rankings screen - leaderboard for fish catches
 */
@Composable
fun RankingsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToCompendium: () -> Unit,
    onNavigateToFriends: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToEntryDetail: (String) -> Unit
) {
    var selectedFilter by remember { mutableStateOf(RankingFilter.ALL_TIME) }
    
    val entries = when (selectedFilter) {
        RankingFilter.ALL_TIME -> SampleFishEntries.getAllTimeBySizeDesc()
        RankingFilter.PAST_6_MONTHS -> SampleFishEntries.getRecentBySizeDesc()
    }
    
    Scaffold(
        containerColor = SandyCreamLight,
        bottomBar = {
            FishBottomNavigation(
                currentRoute = "rankings",
                onNavigate = { route ->
                    when (route) {
                        "home" -> onNavigateToHome()
                        "compendium" -> onNavigateToCompendium()
                        "rankings" -> {}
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
                                colors = listOf(GoldenSun, GoldenSunLight)
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                            .padding(top = 40.dp)
                    ) {
                        // Title row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Leaderboard",
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Top catches ranked by size",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextPrimary.copy(alpha = 0.7f)
                                )
                            }
                            Text(
                                text = "🏆",
                                fontSize = 56.sp
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        // Filter tabs
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FilterTab(
                                text = "All Time",
                                selected = selectedFilter == RankingFilter.ALL_TIME,
                                onClick = { selectedFilter = RankingFilter.ALL_TIME },
                                modifier = Modifier.weight(1f)
                            )
                            FilterTab(
                                text = "Past 6 Months",
                                selected = selectedFilter == RankingFilter.PAST_6_MONTHS,
                                onClick = { selectedFilter = RankingFilter.PAST_6_MONTHS },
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
            
            // Top 3 podium
            if (entries.size >= 3) {
                item {
                    TopThreePodium(
                        first = entries[0],
                        second = entries[1],
                        third = entries[2],
                        onEntryClick = onNavigateToEntryDetail,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }
            }
            
            // Rest of rankings
            item {
                SectionHeader(
                    title = "Full Rankings",
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
            }
            
            itemsIndexed(entries) { index, entry ->
                FishEntryCard(
                    entry = entry,
                    rank = index + 1,
                    onClick = { onNavigateToEntryDetail(entry.id) },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }
            
            // Empty state
            if (entries.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "🎣", fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No catches yet!",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondary
                        )
                        Text(
                            text = "Start fishing and log your catches",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterTab(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(44.dp),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) TextPrimary else Color.White.copy(alpha = 0.5f)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) Color.White else TextPrimary
            )
        }
    }
}

@Composable
private fun TopThreePodium(
    first: FishEntry,
    second: FishEntry,
    third: FishEntry,
    onEntryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            // 2nd place
            PodiumEntry(
                entry = second,
                rank = 2,
                height = 100,
                onClick = { onEntryClick(second.id) }
            )
            
            // 1st place
            PodiumEntry(
                entry = first,
                rank = 1,
                height = 130,
                onClick = { onEntryClick(first.id) }
            )
            
            // 3rd place
            PodiumEntry(
                entry = third,
                rank = 3,
                height = 80,
                onClick = { onEntryClick(third.id) }
            )
        }
    }
}

@Composable
private fun PodiumEntry(
    entry: FishEntry,
    rank: Int,
    height: Int,
    onClick: () -> Unit
) {
    val (bgColor, emoji) = when (rank) {
        1 -> Pair(GoldRank.copy(alpha = 0.3f), "🥇")
        2 -> Pair(SilverRank.copy(alpha = 0.3f), "🥈")
        else -> Pair(BronzeRank.copy(alpha = 0.3f), "🥉")
    }
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(90.dp)
    ) {
        Text(text = emoji, fontSize = 32.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = entry.userName,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = TextPrimary,
            maxLines = 1
        )
        Text(
            text = entry.getFormattedSize(),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = OceanTeal
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .width(80.dp)
                .height(height.dp)
                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .background(bgColor)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RankingsScreenPreview() {
    CaliforniaFishCompendiumTheme {
        RankingsScreen(
            onNavigateBack = {},
            onNavigateToHome = {},
            onNavigateToCompendium = {},
            onNavigateToFriends = {},
            onNavigateToProfile = {},
            onNavigateToEntryDetail = {}
        )
    }
}
