package com.example.devnotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.devnotes.ui.theme.DevNotesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DeveloperToolkitApp()
        }
    }
}

@Composable
fun DeveloperToolkitApp() {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "device",
            modifier = Modifier.padding(padding)
        ) {
            composable("device") { DeviceInfoScreen() }
            composable("notes") { NotesScreen() }
            composable("links") { LinksScreen() }
        }
    }
}

@Composable
fun BottomNavigationBar(x0: NavHostController) {
    TODO("Not yet implemented")
}



