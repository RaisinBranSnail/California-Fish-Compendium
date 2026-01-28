package com.example.californiafishcompendium.data.model

import java.util.UUID

/**
 * Represents a user profile
 */
data class User(
    val id: String = UUID.randomUUID().toString(),
    val username: String,
    val friendCode: String = generateFriendCode(),
    val avatarEmoji: String = "🎣",
    val bio: String = "",
    val joinDate: Long = System.currentTimeMillis(),
    val totalCatches: Int = 0,
    val largestCatch: Double = 0.0, // in inches
    val favoriteCategory: String? = null,
    val friends: List<String> = emptyList() // List of friend user IDs
) {
    companion object {
        /**
         * Generate a unique friend code for sharing
         */
        fun generateFriendCode(): String {
            val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
            return (1..8)
                .map { chars.random() }
                .joinToString("")
                .chunked(4)
                .joinToString("-")
        }
    }
}

/**
 * Represents a friend relationship with basic info
 */
data class Friend(
    val userId: String,
    val username: String,
    val avatarEmoji: String,
    val totalCatches: Int,
    val largestCatch: Double,
    val recentCatches: List<FishEntry> = emptyList()
)

/**
 * Sample users for preview/testing
 */
object SampleUsers {
    
    val currentUser = User(
        id = "user1",
        username = "FishMaster2024",
        friendCode = "FISH-2024",
        avatarEmoji = "🎣",
        bio = "California angler since 2015. Love trout fishing!",
        totalCatches = 47,
        largestCatch = 36.0,
        favoriteCategory = "trout"
    )
    
    val sampleFriends = listOf(
        Friend(
            userId = "user2",
            username = "BassHunter",
            avatarEmoji = "🐠",
            totalCatches = 82,
            largestCatch = 34.0
        ),
        Friend(
            userId = "user3",
            username = "DeepSeaAngler",
            avatarEmoji = "🦈",
            totalCatches = 35,
            largestCatch = 72.0
        ),
        Friend(
            userId = "user4",
            username = "CoastalCatcher",
            avatarEmoji = "🌊",
            totalCatches = 156,
            largestCatch = 28.5
        ),
        Friend(
            userId = "user5",
            username = "TroutWhisperer",
            avatarEmoji = "🏔️",
            totalCatches = 203,
            largestCatch = 26.0
        )
    )
}
