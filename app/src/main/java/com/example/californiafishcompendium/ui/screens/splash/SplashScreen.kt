package com.example.californiafishcompendium.ui.screens.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.californiafishcompendium.ui.components.FishMascot
import com.example.californiafishcompendium.ui.components.PrimaryButton
import com.example.californiafishcompendium.ui.components.SecondaryButton
import com.example.californiafishcompendium.ui.theme.*
import kotlinx.coroutines.delay

/**
 * Splash/Welcome screen with beautiful ocean-themed design
 */
@Composable
fun SplashScreen(
    onNavigateToHome: () -> Unit
) {
    // Animation for the mascot
    val infiniteTransition = rememberInfiniteTransition(label = "splash")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )
    
    val bubbleOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -20f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bubbles"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        OceanTeal,
                        OceanTealLight,
                        SandyCream
                    )
                )
            )
    ) {
        // Decorative bubbles
        Box(
            modifier = Modifier
                .size(40.dp)
                .offset(x = 60.dp, y = (200 + bubbleOffset).dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.3f))
        )
        Box(
            modifier = Modifier
                .size(24.dp)
                .offset(x = 300.dp, y = (280 + bubbleOffset * 0.7f).dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.2f))
        )
        Box(
            modifier = Modifier
                .size(32.dp)
                .offset(x = 100.dp, y = (350 + bubbleOffset * 1.2f).dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.25f))
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            
            // Logo and mascot area
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Animated fish mascot
                Box(
                    modifier = Modifier.scale(scale)
                ) {
                    FishMascot(
                        size = 150.dp,
                        emoji = "🐠",
                        backgroundColor = Color.White.copy(alpha = 0.9f),
                        showBubbles = true
                    )
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // App title
                Text(
                    text = "California",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "FISH",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    letterSpacing = 8.sp
                )
                Text(
                    text = "Compendium",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.9f)
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Tagline
                Text(
                    text = "Track your catches, compete with friends,\nand become a fishing legend! 🎣",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
            }
            
            // Bottom buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Sign in button (styled white)
                androidx.compose.material3.Button(
                    onClick = onNavigateToHome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = OceanTeal
                    ),
                    elevation = androidx.compose.material3.ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp
                    )
                ) {
                    Text(
                        text = "Get Started",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                // Sign up button (outlined white)
                androidx.compose.material3.OutlinedButton(
                    onClick = onNavigateToHome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                    colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "I Already Have an Account",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
        
        // Wave decoration at bottom
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            SandyCream.copy(alpha = 0.3f)
                        )
                    )
                )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    CaliforniaFishCompendiumTheme {
        SplashScreen(onNavigateToHome = {})
    }
}
