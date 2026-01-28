package com.example.californiafishcompendium.data.model

import java.time.LocalDate
import java.util.UUID

/**
 * Represents a fish catch entry by a user
 */
data class FishEntry(
    val id: String = UUID.randomUUID().toString(),
    val fishId: String,
    val fishName: String,
    val userId: String,
    val userName: String,
    val sizeInches: Double,
    val weightLbs: Double? = null,
    val dateCaught: LocalDate,
    val location: String? = null,
    val photoUri: String? = null,
    val notes: String? = null,
    val isVerified: Boolean = false, // For future size verification feature
    val createdAt: Long = System.currentTimeMillis()
) {
    /**
     * Format size for display
     */
    fun getFormattedSize(): String {
        val weightPart = weightLbs?.let { " / ${String.format("%.1f", it)} lbs" } ?: ""
        return "${String.format("%.1f", sizeInches)}\"$weightPart"
    }
    
    /**
     * Format date for display
     */
    fun getFormattedDate(): String {
        return "${dateCaught.month.name.lowercase().replaceFirstChar { it.uppercase() }} ${dateCaught.dayOfMonth}, ${dateCaught.year}"
    }
}

/**
 * Sample fish entries for preview/testing
 */
object SampleFishEntries {
    
    private val currentDate = LocalDate.now()
    
    val sampleEntries = listOf(
        FishEntry(
            id = "entry1",
            fishId = "rainbow_trout",
            fishName = "Rainbow Trout",
            userId = "user1",
            userName = "FishMaster2024",
            sizeInches = 24.5,
            weightLbs = 6.2,
            dateCaught = currentDate.minusDays(5),
            location = "Shasta Lake, CA",
            notes = "Beautiful colors!"
        ),
        FishEntry(
            id = "entry2",
            fishId = "largemouth_bass",
            fishName = "Largemouth Bass",
            userId = "user2",
            userName = "BassHunter",
            sizeInches = 22.0,
            weightLbs = 8.5,
            dateCaught = currentDate.minusDays(10),
            location = "Clear Lake, CA"
        ),
        FishEntry(
            id = "entry3",
            fishId = "chinook_salmon",
            fishName = "Chinook Salmon",
            userId = "user1",
            userName = "FishMaster2024",
            sizeInches = 36.0,
            weightLbs = 28.0,
            dateCaught = currentDate.minusDays(15),
            location = "Sacramento River, CA",
            notes = "Personal best!"
        ),
        FishEntry(
            id = "entry4",
            fishId = "bluefin_tuna",
            fishName = "Bluefin Tuna",
            userId = "user3",
            userName = "DeepSeaAngler",
            sizeInches = 72.0,
            weightLbs = 180.0,
            dateCaught = currentDate.minusDays(30),
            location = "San Diego offshore"
        ),
        FishEntry(
            id = "entry5",
            fishId = "vermilion_rockfish",
            fishName = "Vermilion Rockfish",
            userId = "user4",
            userName = "CoastalCatcher",
            sizeInches = 18.5,
            weightLbs = 4.2,
            dateCaught = currentDate.minusDays(45),
            location = "Monterey Bay, CA"
        ),
        FishEntry(
            id = "entry6",
            fishId = "brown_trout",
            fishName = "Brown Trout",
            userId = "user5",
            userName = "TroutWhisperer",
            sizeInches = 26.0,
            weightLbs = 8.0,
            dateCaught = currentDate.minusMonths(2),
            location = "Owens River, CA"
        ),
        FishEntry(
            id = "entry7",
            fishId = "golden_trout",
            fishName = "Golden Trout",
            userId = "user1",
            userName = "FishMaster2024",
            sizeInches = 12.0,
            weightLbs = 1.5,
            dateCaught = currentDate.minusMonths(3),
            location = "High Sierra, CA",
            notes = "State fish caught at 10,000ft!"
        ),
        FishEntry(
            id = "entry8",
            fishId = "striped_bass",
            fishName = "Striped Bass",
            userId = "user2",
            userName = "BassHunter",
            sizeInches = 34.0,
            weightLbs = 15.0,
            dateCaught = currentDate.minusMonths(4),
            location = "San Francisco Bay"
        )
    )
    
    // Get entries from last 6 months
    fun getRecentEntries(): List<FishEntry> {
        val sixMonthsAgo = currentDate.minusMonths(6)
        return sampleEntries.filter { it.dateCaught.isAfter(sixMonthsAgo) }
    }
    
    // Get all entries sorted by size
    fun getAllTimeBySizeDesc(): List<FishEntry> {
        return sampleEntries.sortedByDescending { it.sizeInches }
    }
    
    // Get recent entries sorted by size
    fun getRecentBySizeDesc(): List<FishEntry> {
        return getRecentEntries().sortedByDescending { it.sizeInches }
    }
}
