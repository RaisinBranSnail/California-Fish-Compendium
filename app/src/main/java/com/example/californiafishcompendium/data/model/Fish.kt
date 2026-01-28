package com.example.californiafishcompendium.data.model

/**
 * Represents a specific fish species/subspecies
 */
data class Fish(
    val id: String,
    val name: String,
    val categoryId: String,
    val waterType: WaterType,
    val scientificName: String,
    val description: String,
    val averageSize: String, // e.g., "12-18 inches"
    val recordSize: String, // e.g., "28 inches, 12 lbs"
    val habitat: String,
    val iconEmoji: String
)

/**
 * Sample data for fish species
 */
object FishData {
    
    // Trout subspecies
    val troutSpecies = listOf(
        Fish(
            id = "rainbow_trout",
            name = "Rainbow Trout",
            categoryId = "trout",
            waterType = WaterType.FRESHWATER,
            scientificName = "Oncorhynchus mykiss",
            description = "Beautiful trout with pink stripe, popular game fish",
            averageSize = "12-20 inches",
            recordSize = "27 lbs",
            habitat = "Cold streams and lakes",
            iconEmoji = "🌈"
        ),
        Fish(
            id = "brown_trout",
            name = "Brown Trout",
            categoryId = "trout",
            waterType = WaterType.FRESHWATER,
            scientificName = "Salmo trutta",
            description = "Brown-spotted trout, known for being wary",
            averageSize = "14-22 inches",
            recordSize = "40 lbs",
            habitat = "Rivers and streams",
            iconEmoji = "🟤"
        ),
        Fish(
            id = "brook_trout",
            name = "Brook Trout",
            categoryId = "trout",
            waterType = WaterType.FRESHWATER,
            scientificName = "Salvelinus fontinalis",
            description = "Colorful char with worm-like markings",
            averageSize = "8-14 inches",
            recordSize = "14 lbs",
            habitat = "Cold mountain streams",
            iconEmoji = "💧"
        ),
        Fish(
            id = "golden_trout",
            name = "Golden Trout",
            categoryId = "trout",
            waterType = WaterType.FRESHWATER,
            scientificName = "Oncorhynchus aguabonita",
            description = "California's state fish, found in high Sierra",
            averageSize = "6-12 inches",
            recordSize = "11 lbs",
            habitat = "High mountain lakes",
            iconEmoji = "⭐"
        ),
        Fish(
            id = "cutthroat_trout",
            name = "Cutthroat Trout",
            categoryId = "trout",
            waterType = WaterType.FRESHWATER,
            scientificName = "Oncorhynchus clarkii",
            description = "Named for red slash marks under jaw",
            averageSize = "10-18 inches",
            recordSize = "41 lbs",
            habitat = "Streams and lakes",
            iconEmoji = "🔴"
        )
    )
    
    // Bass subspecies
    val bassSpecies = listOf(
        Fish(
            id = "largemouth_bass",
            name = "Largemouth Bass",
            categoryId = "bass",
            waterType = WaterType.FRESHWATER,
            scientificName = "Micropterus salmoides",
            description = "Most popular game fish in California",
            averageSize = "12-18 inches",
            recordSize = "22 lbs 4 oz",
            habitat = "Lakes, ponds, reservoirs",
            iconEmoji = "🏆"
        ),
        Fish(
            id = "smallmouth_bass",
            name = "Smallmouth Bass",
            categoryId = "bass",
            waterType = WaterType.FRESHWATER,
            scientificName = "Micropterus dolomieu",
            description = "Bronze-colored bass, excellent fighter",
            averageSize = "10-16 inches",
            recordSize = "11 lbs",
            habitat = "Clear rocky waters",
            iconEmoji = "🥉"
        ),
        Fish(
            id = "spotted_bass",
            name = "Spotted Bass",
            categoryId = "bass",
            waterType = WaterType.FRESHWATER,
            scientificName = "Micropterus punctulatus",
            description = "Rows of spots on lower sides",
            averageSize = "10-14 inches",
            recordSize = "10 lbs",
            habitat = "Reservoirs and rivers",
            iconEmoji = "🔵"
        ),
        Fish(
            id = "striped_bass",
            name = "Striped Bass",
            categoryId = "bass",
            waterType = WaterType.FRESHWATER,
            scientificName = "Morone saxatilis",
            description = "Anadromous fish with dark stripes",
            averageSize = "18-30 inches",
            recordSize = "67 lbs",
            habitat = "Delta and coastal waters",
            iconEmoji = "〰️"
        )
    )
    
    // Salmon subspecies
    val salmonSpecies = listOf(
        Fish(
            id = "chinook_salmon",
            name = "Chinook Salmon",
            categoryId = "salmon",
            waterType = WaterType.FRESHWATER,
            scientificName = "Oncorhynchus tshawytscha",
            description = "Also known as King Salmon, the largest Pacific salmon",
            averageSize = "24-36 inches",
            recordSize = "88 lbs",
            habitat = "Rivers and ocean",
            iconEmoji = "👑"
        ),
        Fish(
            id = "coho_salmon",
            name = "Coho Salmon",
            categoryId = "salmon",
            waterType = WaterType.FRESHWATER,
            scientificName = "Oncorhynchus kisutch",
            description = "Also known as Silver Salmon",
            averageSize = "18-24 inches",
            recordSize = "31 lbs",
            habitat = "Coastal streams",
            iconEmoji = "🥈"
        ),
        Fish(
            id = "kokanee_salmon",
            name = "Kokanee Salmon",
            categoryId = "salmon",
            waterType = WaterType.FRESHWATER,
            scientificName = "Oncorhynchus nerka",
            description = "Landlocked sockeye salmon",
            averageSize = "10-14 inches",
            recordSize = "9 lbs",
            habitat = "Cold lakes",
            iconEmoji = "❄️"
        ),
        Fish(
            id = "pink_salmon",
            name = "Pink Salmon",
            categoryId = "salmon",
            waterType = WaterType.FRESHWATER,
            scientificName = "Oncorhynchus gorbuscha",
            description = "Smallest but most abundant Pacific salmon",
            averageSize = "18-25 inches",
            recordSize = "15 lbs",
            habitat = "Rivers and streams",
            iconEmoji = "💗"
        )
    )
    
    // Rockfish subspecies
    val rockfishSpecies = listOf(
        Fish(
            id = "vermilion_rockfish",
            name = "Vermilion Rockfish",
            categoryId = "rockfish",
            waterType = WaterType.SALTWATER,
            scientificName = "Sebastes miniatus",
            description = "Bright red rockfish with mottled pattern",
            averageSize = "14-22 inches",
            recordSize = "15 lbs",
            habitat = "Rocky reefs 60-900 feet",
            iconEmoji = "🔴"
        ),
        Fish(
            id = "blue_rockfish",
            name = "Blue Rockfish",
            categoryId = "rockfish",
            waterType = WaterType.SALTWATER,
            scientificName = "Sebastes mystinus",
            description = "Blue-black coloring, common in California",
            averageSize = "12-16 inches",
            recordSize = "4 lbs",
            habitat = "Kelp forests and reefs",
            iconEmoji = "🔵"
        ),
        Fish(
            id = "black_rockfish",
            name = "Black Rockfish",
            categoryId = "rockfish",
            waterType = WaterType.SALTWATER,
            scientificName = "Sebastes melanops",
            description = "Dark colored rockfish, excellent eating",
            averageSize = "14-20 inches",
            recordSize = "11 lbs",
            habitat = "Nearshore waters",
            iconEmoji = "⚫"
        ),
        Fish(
            id = "copper_rockfish",
            name = "Copper Rockfish",
            categoryId = "rockfish",
            waterType = WaterType.SALTWATER,
            scientificName = "Sebastes caurinus",
            description = "Copper-orange coloring with dark bands",
            averageSize = "12-18 inches",
            recordSize = "8 lbs",
            habitat = "Rocky bottom areas",
            iconEmoji = "🟠"
        )
    )
    
    // Tuna subspecies
    val tunaSpecies = listOf(
        Fish(
            id = "bluefin_tuna",
            name = "Bluefin Tuna",
            categoryId = "tuna",
            waterType = WaterType.SALTWATER,
            scientificName = "Thunnus orientalis",
            description = "Premium game fish, highly prized",
            averageSize = "40-60 inches",
            recordSize = "450+ lbs",
            habitat = "Open ocean",
            iconEmoji = "💎"
        ),
        Fish(
            id = "yellowfin_tuna",
            name = "Yellowfin Tuna",
            categoryId = "tuna",
            waterType = WaterType.SALTWATER,
            scientificName = "Thunnus albacares",
            description = "Fast swimmer with yellow finlets",
            averageSize = "30-50 inches",
            recordSize = "388 lbs",
            habitat = "Tropical/subtropical waters",
            iconEmoji = "💛"
        ),
        Fish(
            id = "albacore_tuna",
            name = "Albacore Tuna",
            categoryId = "tuna",
            waterType = WaterType.SALTWATER,
            scientificName = "Thunnus alalunga",
            description = "Long pectoral fins, white meat",
            averageSize = "20-35 inches",
            recordSize = "88 lbs",
            habitat = "Temperate waters",
            iconEmoji = "⚪"
        )
    )
    
    // All fish data organized by category
    val allFish = troutSpecies + bassSpecies + salmonSpecies + rockfishSpecies + tunaSpecies
    
    fun getFishByCategory(categoryId: String): List<Fish> {
        return allFish.filter { it.categoryId == categoryId }
    }
    
    fun getFishById(fishId: String): Fish? {
        return allFish.find { it.id == fishId }
    }
}
