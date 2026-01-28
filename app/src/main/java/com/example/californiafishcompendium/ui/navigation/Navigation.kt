package com.example.californiafishcompendium.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.californiafishcompendium.ui.screens.splash.SplashScreen
import com.example.californiafishcompendium.ui.screens.home.HomeScreen
import com.example.californiafishcompendium.ui.screens.compendium.CompendiumScreen
import com.example.californiafishcompendium.ui.screens.compendium.CategoryListScreen
import com.example.californiafishcompendium.ui.screens.compendium.SpeciesListScreen
import com.example.californiafishcompendium.ui.screens.compendium.FishDetailScreen
import com.example.californiafishcompendium.ui.screens.entry.AddEntryScreen
import com.example.californiafishcompendium.ui.screens.entry.EntryDetailScreen
import com.example.californiafishcompendium.ui.screens.rankings.RankingsScreen
import com.example.californiafishcompendium.ui.screens.friends.FriendsScreen
import com.example.californiafishcompendium.ui.screens.friends.AddFriendScreen
import com.example.californiafishcompendium.ui.screens.profile.ProfileScreen

/**
 * Navigation routes for the app
 */
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Compendium : Screen("compendium")
    object CategoryList : Screen("category/{waterType}") {
        fun createRoute(waterType: String) = "category/$waterType"
    }
    object SpeciesList : Screen("species/{categoryId}") {
        fun createRoute(categoryId: String) = "species/$categoryId"
    }
    object FishDetail : Screen("fish/{fishId}") {
        fun createRoute(fishId: String) = "fish/$fishId"
    }
    object AddEntry : Screen("add_entry?fishId={fishId}") {
        fun createRoute(fishId: String? = null) = if (fishId != null) "add_entry?fishId=$fishId" else "add_entry"
    }
    object EntryDetail : Screen("entry/{entryId}") {
        fun createRoute(entryId: String) = "entry/$entryId"
    }
    object Rankings : Screen("rankings")
    object Friends : Screen("friends")
    object AddFriend : Screen("add_friend")
    object Profile : Screen("profile")
}

/**
 * Main navigation host
 */
@Composable
fun AppNavigation(
    navController: NavHostController,
    startDestination: String = Screen.Splash.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Splash Screen
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        // Home Screen
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToCompendium = { navController.navigate(Screen.Compendium.route) },
                onNavigateToRankings = { navController.navigate(Screen.Rankings.route) },
                onNavigateToFriends = { navController.navigate(Screen.Friends.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToAddEntry = { navController.navigate(Screen.AddEntry.createRoute()) },
                onNavigateToEntryDetail = { entryId ->
                    navController.navigate(Screen.EntryDetail.createRoute(entryId))
                }
            )
        }
        
        // Compendium Screen (main fish categories)
        composable(Screen.Compendium.route) {
            CompendiumScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCategory = { waterType ->
                    navController.navigate(Screen.CategoryList.createRoute(waterType))
                },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToRankings = { navController.navigate(Screen.Rankings.route) },
                onNavigateToFriends = { navController.navigate(Screen.Friends.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }
        
        // Category List Screen (e.g., Freshwater fish types)
        composable(
            route = Screen.CategoryList.route,
            arguments = listOf(navArgument("waterType") { type = NavType.StringType })
        ) { backStackEntry ->
            val waterType = backStackEntry.arguments?.getString("waterType") ?: "freshwater"
            CategoryListScreen(
                waterType = waterType,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToSpecies = { categoryId ->
                    navController.navigate(Screen.SpeciesList.createRoute(categoryId))
                }
            )
        }
        
        // Species List Screen (e.g., Trout types)
        composable(
            route = Screen.SpeciesList.route,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            SpeciesListScreen(
                categoryId = categoryId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToFishDetail = { fishId ->
                    navController.navigate(Screen.FishDetail.createRoute(fishId))
                }
            )
        }
        
        // Fish Detail Screen
        composable(
            route = Screen.FishDetail.route,
            arguments = listOf(navArgument("fishId") { type = NavType.StringType })
        ) { backStackEntry ->
            val fishId = backStackEntry.arguments?.getString("fishId") ?: ""
            FishDetailScreen(
                fishId = fishId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAddEntry = {
                    navController.navigate(Screen.AddEntry.createRoute(fishId))
                }
            )
        }
        
        // Add Entry Screen
        composable(
            route = Screen.AddEntry.route,
            arguments = listOf(
                navArgument("fishId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { backStackEntry ->
            val fishId = backStackEntry.arguments?.getString("fishId")
            AddEntryScreen(
                preselectedFishId = fishId,
                onNavigateBack = { navController.popBackStack() },
                onEntrySaved = {
                    navController.popBackStack()
                }
            )
        }
        
        // Entry Detail Screen
        composable(
            route = Screen.EntryDetail.route,
            arguments = listOf(navArgument("entryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val entryId = backStackEntry.arguments?.getString("entryId") ?: ""
            EntryDetailScreen(
                entryId = entryId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Rankings Screen
        composable(Screen.Rankings.route) {
            RankingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToCompendium = { navController.navigate(Screen.Compendium.route) },
                onNavigateToFriends = { navController.navigate(Screen.Friends.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToEntryDetail = { entryId ->
                    navController.navigate(Screen.EntryDetail.createRoute(entryId))
                }
            )
        }
        
        // Friends Screen
        composable(Screen.Friends.route) {
            FriendsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToCompendium = { navController.navigate(Screen.Compendium.route) },
                onNavigateToRankings = { navController.navigate(Screen.Rankings.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToAddFriend = { navController.navigate(Screen.AddFriend.route) }
            )
        }
        
        // Add Friend Screen
        composable(Screen.AddFriend.route) {
            AddFriendScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Profile Screen
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToCompendium = { navController.navigate(Screen.Compendium.route) },
                onNavigateToRankings = { navController.navigate(Screen.Rankings.route) },
                onNavigateToFriends = { navController.navigate(Screen.Friends.route) }
            )
        }
    }
}
