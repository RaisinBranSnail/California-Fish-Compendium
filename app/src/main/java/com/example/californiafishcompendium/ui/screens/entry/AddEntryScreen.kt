package com.example.californiafishcompendium.ui.screens.entry

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.californiafishcompendium.data.model.*
import com.example.californiafishcompendium.ui.components.*
import com.example.californiafishcompendium.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Add fish entry screen - log a new catch
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEntryScreen(
    preselectedFishId: String?,
    onNavigateBack: () -> Unit,
    onEntrySaved: () -> Unit
) {
    val preselectedFish = preselectedFishId?.let { FishData.getFishById(it) }
    
    var selectedFishName by remember { mutableStateOf(preselectedFish?.name ?: "") }
    var sizeInches by remember { mutableStateOf("") }
    var weightLbs by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var showDatePicker by remember { mutableStateOf(false) }
    
    val fishNames = FishData.allFish.map { it.name }
    
    val isFormValid = selectedFishName.isNotBlank() && sizeInches.isNotBlank()
    
    Scaffold(
        containerColor = SandyCreamLight
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            // Header
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(CoralOrange, CoralOrangeLight)
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 40.dp)
                    ) {
                        // Back button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = onNavigateBack) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }
                            TextButton(
                                onClick = {
                                    if (isFormValid) onEntrySaved()
                                },
                                enabled = isFormValid
                            ) {
                                Text(
                                    text = "Save",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isFormValid) Color.White else Color.White.copy(alpha = 0.5f)
                                )
                            }
                        }
                        
                        // Title
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎣",
                                fontSize = 48.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Log Your Catch",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Record your fishing success!",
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
            
            // Photo upload section
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    SectionHeader(title = "Photo (Optional)")
                    
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = OceanTealLight.copy(alpha = 0.2f))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PhotoCamera,
                                contentDescription = "Add photo",
                                modifier = Modifier.size(48.dp),
                                tint = OceanTeal
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Tap to add a photo",
                                style = MaterialTheme.typography.bodyMedium,
                                color = OceanTeal
                            )
                            Text(
                                text = "Show off your catch!",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }
            
            // Fish selection
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    FishDropdown(
                        selectedValue = selectedFishName,
                        options = fishNames,
                        onValueChange = { selectedFishName = it },
                        label = "Fish Species",
                        placeholder = "Select the fish you caught"
                    )
                }
            }
            
            // Size inputs
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    SectionHeader(title = "Measurements")
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SizeInputField(
                            value = sizeInches,
                            onValueChange = { sizeInches = it },
                            label = "Length *",
                            unit = "in",
                            modifier = Modifier.weight(1f),
                            isError = sizeInches.isBlank()
                        )
                        SizeInputField(
                            value = weightLbs,
                            onValueChange = { weightLbs = it },
                            label = "Weight",
                            unit = "lbs",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            
            // Date picker
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    DatePickerButton(
                        selectedDate = selectedDate.format(DateTimeFormatter.ofPattern("MMMM d, yyyy")),
                        onClick = { showDatePicker = true },
                        label = "Date Caught"
                    )
                }
            }
            
            // Location
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    FishTextField(
                        value = location,
                        onValueChange = { location = it },
                        label = "Location (Optional)",
                        placeholder = "Where did you catch it?"
                    )
                }
            }
            
            // Notes
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    FishTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = "Notes (Optional)",
                        placeholder = "Any details about your catch...",
                        singleLine = false,
                        maxLines = 4
                    )
                }
            }
            
            // Save button
            item {
                Spacer(modifier = Modifier.height(24.dp))
                
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    AccentButton(
                        text = "Save Catch",
                        onClick = {
                            if (isFormValid) onEntrySaved()
                        },
                        enabled = isFormValid,
                        icon = Icons.Default.Check,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
    
    // Date picker dialog
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = System.currentTimeMillis()
        )
        
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            selectedDate = java.time.Instant.ofEpochMilli(millis)
                                .atZone(java.time.ZoneId.systemDefault())
                                .toLocalDate()
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddEntryScreenPreview() {
    CaliforniaFishCompendiumTheme {
        AddEntryScreen(
            preselectedFishId = null,
            onNavigateBack = {},
            onEntrySaved = {}
        )
    }
}
