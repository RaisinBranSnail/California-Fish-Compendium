package com.example.californiafishcompendium.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// California Fish Compendium Shapes
// Rounded, friendly, playful corners
val Shapes = Shapes(
    // Extra small - for small tags and chips
    extraSmall = RoundedCornerShape(8.dp),
    
    // Small - for buttons and small cards
    small = RoundedCornerShape(12.dp),
    
    // Medium - for standard cards and dialogs
    medium = RoundedCornerShape(16.dp),
    
    // Large - for large cards and bottom sheets
    large = RoundedCornerShape(24.dp),
    
    // Extra large - for modals and full-width cards
    extraLarge = RoundedCornerShape(32.dp)
)

// Custom shapes for specific use cases
val TopRoundedShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
val BottomRoundedShape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
val LeftRoundedShape = RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp)
val RightRoundedShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp)

// Pill shape for tags and labels
val PillShape = RoundedCornerShape(50)

// Button shapes
val ButtonShape = RoundedCornerShape(16.dp)
val SmallButtonShape = RoundedCornerShape(12.dp)
val FloatingButtonShape = RoundedCornerShape(20.dp)
