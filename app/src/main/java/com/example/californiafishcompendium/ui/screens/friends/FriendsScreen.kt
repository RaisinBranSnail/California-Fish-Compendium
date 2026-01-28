package com.example.californiafishcompendium.ui.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PersonAdd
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
 * Friends screen - view and manage friends
 */
@Composable
fun FriendsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToCompendium: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToAddFriend: () -> Unit
) {
    val friends = SampleUsers.sampleFriends
    var searchQuery by remember { mutableStateOf("") }
    
    val filteredFriends = if (searchQuery.isBlank()) {
        friends
    } else {
        friends.filter { it.username.contains(searchQuery, ignoreCase = true) }
    }
    
    Scaffold(
        containerColor = SandyCreamLight,
        bottomBar = {
            FishBottomNavigation(
                currentRoute = "friends",
                onNavigate = { route ->
                    when (route) {
                        "home" -> onNavigateToHome()
                        "compendium" -> onNavigateToCompendium()
                        "rankings" -> onNavigateToRankings()
                        "friends" -> {}
                        "profile" -> onNavigateToProfile()
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddFriend,
                containerColor = OceanTeal,
                contentColor = Color.White,
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.PersonAdd,
                    contentDescription = "Add Friend"
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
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
                        // Title row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Friends",
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "${friends.size} fishing buddies",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            }
                            Text(
                                text = "👥",
                                fontSize = 56.sp
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        // Search bar
                        SearchField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = "Search friends..."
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
            
            // Your friend code
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Your Friend Code")
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = OceanTealLight.copy(alpha = 0.2f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Share this code with friends",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                                Text(
                                    text = SampleUsers.currentUser.friendCode,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = OceanTeal,
                                    letterSpacing = 2.sp
                                )
                            }
                            Surface(
                                onClick = { /* Copy to clipboard */ },
                                shape = RoundedCornerShape(12.dp),
                                color = OceanTeal
                            ) {
                                Text(
                                    text = "Copy",
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
            
            // Friend leaderboard
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                SectionHeader(
                    title = "Friend Leaderboard",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
            
            // Sort friends by largest catch
            val sortedFriends = filteredFriends.sortedByDescending { it.largestCatch }
            
            items(sortedFriends.mapIndexed { index, friend -> index + 1 to friend }) { (rank, friend) ->
                FriendRankCard(
                    friend = friend,
                    rank = rank,
                    onClick = { /* View friend profile */ },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }
            
            // Friends list header
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                SectionHeader(
                    title = "All Friends",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
            
            // Friends list
            items(filteredFriends) { friend ->
                FriendCard(
                    friend = friend,
                    onClick = { /* View friend profile */ },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }
            
            // Empty state
            if (filteredFriends.isEmpty()) {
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
                            text = "No friends found",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondary
                        )
                        Text(
                            text = "Try a different search or add new friends",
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
private fun FriendRankCard(
    friend: Friend,
    rank: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RankBadge(rank = rank, size = 40.dp)
            
            UserAvatar(
                emoji = friend.avatarEmoji,
                size = 44.dp,
                backgroundColor = OceanTealLight
            )
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = friend.username,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Text(
                    text = "${friend.totalCatches} catches",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${friend.largestCatch}\"",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = OceanTeal
                )
                Text(
                    text = "Best catch",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FriendsScreenPreview() {
    CaliforniaFishCompendiumTheme {
        FriendsScreen(
            onNavigateBack = {},
            onNavigateToHome = {},
            onNavigateToCompendium = {},
            onNavigateToRankings = {},
            onNavigateToProfile = {},
            onNavigateToAddFriend = {}
        )
    }
}
