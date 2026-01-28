package com.example.californiafishcompendium.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.californiafishcompendium.data.model.*
import com.example.californiafishcompendium.ui.components.*
import com.example.californiafishcompendium.ui.theme.*

/**
 * Profile screen - user profile and settings
 */
@Composable
fun ProfileScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToCompendium: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToFriends: () -> Unit
) {
    val user = SampleUsers.currentUser
    
    Scaffold(
        containerColor = SandyCreamLight,
        bottomBar = {
            FishBottomNavigation(
                currentRoute = "profile",
                onNavigate = { route ->
                    when (route) {
                        "home" -> onNavigateToHome()
                        "compendium" -> onNavigateToCompendium()
                        "rankings" -> onNavigateToRankings()
                        "friends" -> onNavigateToFriends()
                        "profile" -> {}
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
            // Profile header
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
                            .padding(top = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Settings icon
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            IconButton(onClick = { /* Settings */ }) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Settings",
                                    tint = Color.White
                                )
                            }
                        }
                        
                        // Avatar
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = user.avatarEmoji,
                                fontSize = 56.sp
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Username
                        Text(
                            text = user.username,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        
                        // Bio
                        if (user.bio.isNotBlank()) {
                            Text(
                                text = user.bio,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Friend code badge
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.QrCode,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = user.friendCode,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    letterSpacing = 1.sp
                                )
                            }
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
            
            // Stats
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Your Stats")
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatsCard(
                            icon = "🐟",
                            value = "${user.totalCatches}",
                            label = "Total Catches",
                            backgroundColor = OceanTealLight.copy(alpha = 0.3f),
                            modifier = Modifier.weight(1f)
                        )
                        StatsCard(
                            icon = "📏",
                            value = "${user.largestCatch}\"",
                            label = "Largest Catch",
                            backgroundColor = GoldenSunLight.copy(alpha = 0.3f),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatsCard(
                            icon = "👥",
                            value = "${SampleUsers.sampleFriends.size}",
                            label = "Friends",
                            backgroundColor = CoralOrangeLight.copy(alpha = 0.3f),
                            modifier = Modifier.weight(1f)
                        )
                        StatsCard(
                            icon = "🏆",
                            value = "#3",
                            label = "Ranking",
                            backgroundColor = SaltwaterBlue.copy(alpha = 0.2f),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            
            // Achievements
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Achievements")
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            AchievementRow(
                                emoji = "🎣",
                                title = "First Catch",
                                description = "Log your first fish",
                                completed = true
                            )
                            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                            AchievementRow(
                                emoji = "🔟",
                                title = "Tenacious Angler",
                                description = "Catch 10 fish",
                                completed = true
                            )
                            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                            AchievementRow(
                                emoji = "📏",
                                title = "Big Catch",
                                description = "Catch a fish over 24 inches",
                                completed = true
                            )
                            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                            AchievementRow(
                                emoji = "🌊",
                                title = "Ocean Explorer",
                                description = "Catch 5 different saltwater species",
                                completed = false
                            )
                            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                            AchievementRow(
                                emoji = "💯",
                                title = "Century Club",
                                description = "Catch 100 fish",
                                completed = false
                            )
                        }
                    }
                }
            }
            
            // Settings menu
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Settings")
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite)
                    ) {
                        Column {
                            SettingsItem(
                                icon = Icons.Default.Person,
                                title = "Edit Profile",
                                onClick = { }
                            )
                            HorizontalDivider()
                            SettingsItem(
                                icon = Icons.Default.Notifications,
                                title = "Notifications",
                                onClick = { }
                            )
                            HorizontalDivider()
                            SettingsItem(
                                icon = Icons.Default.Lock,
                                title = "Privacy",
                                onClick = { }
                            )
                            HorizontalDivider()
                            SettingsItem(
                                icon = Icons.Default.Help,
                                title = "Help & Support",
                                onClick = { }
                            )
                            HorizontalDivider()
                            SettingsItem(
                                icon = Icons.Default.Info,
                                title = "About",
                                onClick = { }
                            )
                        }
                    }
                }
            }
            
            // Logout
            item {
                Spacer(modifier = Modifier.height(24.dp))
                
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    OutlinedButton(
                        onClick = { /* Logout */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(2.dp, ErrorRed),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Sign Out",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // App version
                Text(
                    text = "California Fish Compendium v1.0.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun AchievementRow(
    emoji: String,
    title: String,
    description: String,
    completed: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    if (completed) GoldenSunLight.copy(alpha = 0.3f)
                    else SandyCream
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 24.sp,
                modifier = Modifier.then(
                    if (!completed) Modifier else Modifier
                )
            )
        }
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = if (completed) TextPrimary else TextSecondary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
        
        if (completed) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Completed",
                tint = SuccessGreen,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = OceanTeal,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = TextPrimary,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = TextSecondary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    CaliforniaFishCompendiumTheme {
        ProfileScreen(
            onNavigateBack = {},
            onNavigateToHome = {},
            onNavigateToCompendium = {},
            onNavigateToRankings = {},
            onNavigateToFriends = {}
        )
    }
}
