package com.example.californiafishcompendium.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.californiafishcompendium.ui.theme.*

/**
 * Fish mascot character component - cute illustrated fish
 * Used throughout the app for branding and personality
 */
@Composable
fun FishMascot(
    modifier: Modifier = Modifier,
    size: Dp = 120.dp,
    emoji: String = "🐟",
    backgroundColor: Color = OceanTealLight,
    showBubbles: Boolean = true
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        // Background circle
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(backgroundColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = (size.value * 0.5).sp
            )
        }
        
        // Bubbles decoration
        if (showBubbles) {
            Box(
                modifier = Modifier
                    .size(size * 0.15f)
                    .offset(x = size * 0.35f, y = -size * 0.3f)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.6f))
            )
            Box(
                modifier = Modifier
                    .size(size * 0.1f)
                    .offset(x = size * 0.45f, y = -size * 0.15f)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.4f))
            )
        }
    }
}

/**
 * Animated mascot with expression
 */
@Composable
fun FishMascotWithExpression(
    modifier: Modifier = Modifier,
    size: Dp = 120.dp,
    expression: FishExpression = FishExpression.HAPPY
) {
    val emoji = when (expression) {
        FishExpression.HAPPY -> "🐟"
        FishExpression.EXCITED -> "🐠"
        FishExpression.TROPHY -> "🏆"
        FishExpression.SLEEPING -> "😴"
        FishExpression.WAVING -> "👋"
    }
    
    FishMascot(
        modifier = modifier,
        size = size,
        emoji = emoji,
        backgroundColor = when (expression) {
            FishExpression.TROPHY -> GoldenSunLight
            FishExpression.EXCITED -> CoralOrangeLight
            else -> OceanTealLight
        }
    )
}

enum class FishExpression {
    HAPPY, EXCITED, TROPHY, SLEEPING, WAVING
}

/**
 * User avatar with emoji
 */
@Composable
fun UserAvatar(
    emoji: String,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    backgroundColor: Color = OceanTealLight
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = emoji,
            fontSize = (size.value * 0.5).sp
        )
    }
}

/**
 * Rank badge for leaderboard
 */
@Composable
fun RankBadge(
    rank: Int,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp
) {
    val (backgroundColor, textColor, emoji) = when (rank) {
        1 -> Triple(GoldRank, TextPrimary, "🥇")
        2 -> Triple(SilverRank, TextPrimary, "🥈")
        3 -> Triple(BronzeRank, TextPrimary, "🥉")
        else -> Triple(OceanBlue, TextPrimary, null)
    }
    
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        if (emoji != null) {
            Text(
                text = emoji,
                fontSize = (size.value * 0.5).sp
            )
        } else {
            Text(
                text = "#$rank",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FishMascotPreview() {
    CaliforniaFishCompendiumTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FishMascot(size = 100.dp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RankBadge(rank = 1)
                RankBadge(rank = 2)
                RankBadge(rank = 3)
                RankBadge(rank = 4)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                UserAvatar(emoji = "🎣")
                UserAvatar(emoji = "🐠", backgroundColor = CoralOrangeLight)
                UserAvatar(emoji = "🦈", backgroundColor = SaltwaterBlue)
            }
        }
    }
}
