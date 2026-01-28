package com.example.californiafishcompendium.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.californiafishcompendium.ui.theme.*

/**
 * Navigation item data
 */
data class NavItem(
    val route: String,
    val label: String,
    val emoji: String,
    val selectedEmoji: String = emoji
)

/**
 * App bottom navigation items
 */
object NavItems {
    val Home = NavItem(
        route = "home",
        label = "Home",
        emoji = "🏠",
        selectedEmoji = "🏠"
    )
    val Compendium = NavItem(
        route = "compendium",
        label = "Fish",
        emoji = "🐟",
        selectedEmoji = "🐠"
    )
    val Rankings = NavItem(
        route = "rankings",
        label = "Rankings",
        emoji = "🏆",
        selectedEmoji = "🥇"
    )
    val Friends = NavItem(
        route = "friends",
        label = "Friends",
        emoji = "👥",
        selectedEmoji = "👥"
    )
    val Profile = NavItem(
        route = "profile",
        label = "Profile",
        emoji = "👤",
        selectedEmoji = "🎣"
    )
    
    val all = listOf(Home, Compendium, Rankings, Friends, Profile)
}

/**
 * Custom bottom navigation bar matching the playful design style
 */
@Composable
fun FishBottomNavigation(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = CardWhite,
        contentColor = TextPrimary,
        tonalElevation = 8.dp
    ) {
        NavItems.all.forEach { item ->
            val selected = currentRoute == item.route
            
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(item.route) },
                icon = {
                    Text(
                        text = if (selected) item.selectedEmoji else item.emoji,
                        fontSize = 24.sp
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = OceanTeal,
                    selectedTextColor = OceanTeal,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary,
                    indicatorColor = OceanTealLight.copy(alpha = 0.3f)
                )
            )
        }
    }
}

@Preview
@Composable
fun BottomNavigationPreview() {
    CaliforniaFishCompendiumTheme {
        FishBottomNavigation(
            currentRoute = "home",
            onNavigate = {}
        )
    }
}
