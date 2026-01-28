package com.example.californiafishcompendium.data.model

/**
 * Represents the water type category for fish
 */
enum class WaterType {
    SALTWATER,
    FRESHWATER
}

/**
 * Represents a fish species category (e.g., Trout, Bass, Salmon)
 */
data class FishCategory(
    val id: String,
    val name: String,
    val waterType: WaterType,
    val description: String,
    val iconEmoji: String, // Using emoji for simple icons
    val subspeciesCount: Int = 0
)

/**
 * Sample data for fish categories
 */
object FishCategoryData {
    
    val saltwaterCategories = listOf(
        FishCategory(
            id = "rockfish",
            name = "Rockfish",
            waterType = WaterType.SALTWATER,
            description = "Various species of rockfish found along the California coast",
            iconEmoji = "🐟",
            subspeciesCount = 12
        ),
        FishCategory(
            id = "halibut",
            name = "Halibut",
            waterType = WaterType.SALTWATER,
            description = "California halibut, a prized flatfish",
            iconEmoji = "🐠",
            subspeciesCount = 2
        ),
        FishCategory(
            id = "lingcod",
            name = "Lingcod",
            waterType = WaterType.SALTWATER,
            description = "Large predatory fish with excellent meat",
            iconEmoji = "🦈",
            subspeciesCount = 1
        ),
        FishCategory(
            id = "yellowtail",
            name = "Yellowtail",
            waterType = WaterType.SALTWATER,
            description = "Fast-swimming game fish popular with anglers",
            iconEmoji = "🐟",
            subspeciesCount = 2
        ),
        FishCategory(
            id = "tuna",
            name = "Tuna",
            waterType = WaterType.SALTWATER,
            description = "Bluefin, yellowfin, and other tuna species",
            iconEmoji = "🐟",
            subspeciesCount = 5
        ),
        FishCategory(
            id = "seabass",
            name = "Sea Bass",
            waterType = WaterType.SALTWATER,
            description = "White sea bass and other bass species",
            iconEmoji = "🐠",
            subspeciesCount = 3
        ),
        FishCategory(
            id = "shark",
            name = "Sharks",
            waterType = WaterType.SALTWATER,
            description = "Leopard sharks, thresher sharks, and more",
            iconEmoji = "🦈",
            subspeciesCount = 8
        ),
        FishCategory(
            id = "mackerel",
            name = "Mackerel",
            waterType = WaterType.SALTWATER,
            description = "Pacific and Spanish mackerel",
            iconEmoji = "🐟",
            subspeciesCount = 3
        )
    )
    
    val freshwaterCategories = listOf(
        FishCategory(
            id = "trout",
            name = "Trout",
            waterType = WaterType.FRESHWATER,
            description = "Rainbow, brown, and brook trout",
            iconEmoji = "🐟",
            subspeciesCount = 5
        ),
        FishCategory(
            id = "bass",
            name = "Bass",
            waterType = WaterType.FRESHWATER,
            description = "Largemouth, smallmouth, and spotted bass",
            iconEmoji = "🐠",
            subspeciesCount = 4
        ),
        FishCategory(
            id = "catfish",
            name = "Catfish",
            waterType = WaterType.FRESHWATER,
            description = "Channel catfish and other varieties",
            iconEmoji = "🐡",
            subspeciesCount = 3
        ),
        FishCategory(
            id = "salmon",
            name = "Salmon",
            waterType = WaterType.FRESHWATER,
            description = "Chinook, coho, and other salmon",
            iconEmoji = "🐟",
            subspeciesCount = 4
        ),
        FishCategory(
            id = "crappie",
            name = "Crappie",
            waterType = WaterType.FRESHWATER,
            description = "Black and white crappie",
            iconEmoji = "🐠",
            subspeciesCount = 2
        ),
        FishCategory(
            id = "bluegill",
            name = "Bluegill",
            waterType = WaterType.FRESHWATER,
            description = "Popular panfish species",
            iconEmoji = "🐟",
            subspeciesCount = 1
        ),
        FishCategory(
            id = "carp",
            name = "Carp",
            waterType = WaterType.FRESHWATER,
            description = "Common and mirror carp",
            iconEmoji = "🐟",
            subspeciesCount = 2
        ),
        FishCategory(
            id = "sturgeon",
            name = "Sturgeon",
            waterType = WaterType.FRESHWATER,
            description = "White and green sturgeon",
            iconEmoji = "🐟",
            subspeciesCount = 2
        )
    )
    
    val allCategories = saltwaterCategories + freshwaterCategories
}
