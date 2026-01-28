package com.example.californiafishcompendium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.californiafishcompendium.ui.navigation.AppNavigation
import com.example.californiafishcompendium.ui.theme.CaliforniaFishCompendiumTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CaliforniaFishCompendiumTheme {
                CaliforniaFishCompendiumApp()
            }
        }
    }
}

@Composable
fun CaliforniaFishCompendiumApp() {
    val navController = rememberNavController()
    AppNavigation(navController = navController)
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    CaliforniaFishCompendiumTheme {
        CaliforniaFishCompendiumApp()
    }
}