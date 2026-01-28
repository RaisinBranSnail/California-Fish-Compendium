package com.example.californiafishcompendium.ui.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.californiafishcompendium.data.model.*
import com.example.californiafishcompendium.ui.components.*
import com.example.californiafishcompendium.ui.theme.*

/**
 * Add friend screen - enter friend code or scan QR
 */
@Composable
fun AddFriendScreen(
    onNavigateBack: () -> Unit
) {
    var friendCode by remember { mutableStateOf("") }
    var searchResult by remember { mutableStateOf<Friend?>(null) }
    var isSearching by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }
    
    Scaffold(
        containerColor = SandyCreamLight
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 40.dp)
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
                        
                        // Title
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "👥",
                                fontSize = 56.sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Add a Friend",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Enter their friend code to connect",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(32.dp))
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
            
            // Friend code input
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Enter Friend Code")
                    
                    FishTextField(
                        value = friendCode,
                        onValueChange = { 
                            friendCode = it.uppercase()
                            showError = false
                            searchResult = null
                        },
                        label = "Friend Code",
                        placeholder = "e.g., FISH-2024",
                        isError = showError,
                        errorMessage = if (showError) "Friend not found. Check the code and try again." else null
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    PrimaryButton(
                        text = if (isSearching) "Searching..." else "Find Friend",
                        onClick = {
                            isSearching = true
                            // Simulate search
                            if (friendCode.isNotBlank()) {
                                // Check if code matches any sample user
                                val found = SampleUsers.sampleFriends.find { 
                                    // Simulate finding a friend
                                    friendCode.contains("BASS") || friendCode.contains("FISH")
                                }
                                searchResult = found ?: SampleUsers.sampleFriends.firstOrNull()
                                showError = searchResult == null
                            }
                            isSearching = false
                        },
                        enabled = friendCode.isNotBlank() && !isSearching,
                        icon = Icons.Default.Search,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            
            // Search result
            if (searchResult != null) {
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                        SectionHeader(title = "Friend Found!")
                        
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = SuccessGreenLight.copy(alpha = 0.2f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                UserAvatar(
                                    emoji = searchResult!!.avatarEmoji,
                                    size = 80.dp,
                                    backgroundColor = OceanTealLight
                                )
                                
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                Text(
                                    text = searchResult!!.username,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                
                                Text(
                                    text = "${searchResult!!.totalCatches} catches • Best: ${searchResult!!.largestCatch}\"",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextSecondary
                                )
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                AccentButton(
                                    text = "Add Friend",
                                    onClick = { onNavigateBack() },
                                    icon = Icons.Default.PersonAdd,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }
            
            // Alternative: QR Code
            item {
                Spacer(modifier = Modifier.height(32.dp))
                
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Or Scan QR Code")
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.QrCode,
                                contentDescription = "QR Code",
                                modifier = Modifier.size(64.dp),
                                tint = OceanTeal
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Text(
                                text = "Scan Friend's QR Code",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            
                            Text(
                                text = "Quick way to add friends in person",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            SecondaryButton(
                                text = "Open Scanner",
                                onClick = { /* Open camera */ },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
            
            // Share your code
            item {
                Spacer(modifier = Modifier.height(24.dp))
                
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Share Your Code")
                    
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = GoldenSunLight.copy(alpha = 0.3f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Your Friend Code",
                                style = MaterialTheme.typography.labelLarge,
                                color = TextSecondary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = SampleUsers.currentUser.friendCode,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { /* Copy */ },
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Copy")
                                }
                                OutlinedButton(
                                    onClick = { /* Share */ },
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Share")
                                }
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
fun AddFriendScreenPreview() {
    CaliforniaFishCompendiumTheme {
        AddFriendScreen(
            onNavigateBack = {}
        )
    }
}
