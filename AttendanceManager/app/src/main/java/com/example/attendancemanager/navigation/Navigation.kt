package com.example.attendancemanager.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val label: String, val icon: ImageVector? = null) {
    object Splash : Screen("splash", "Splash")
    object TimetableSetup : Screen("timetable_setup", "Setup")
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Home)
    object Timetable : Screen("timetable", "Timetable", Icons.Default.Schedule)
    object History : Screen("history", "History", Icons.Default.Today)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    val navigationItems = listOf(
        Screen.Dashboard,
        Screen.Timetable,
        Screen.History,
        Screen.Profile
    )
    
    BottomAppBar(
        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surface
    ) {
        navigationItems.forEach { screen ->
            NavigationBarItem(
                icon = {
                    screen.icon?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = screen.label
                        )
                    }
                },
                label = { Text(text = screen.label) },
                selected = currentRoute == screen.route,
                onClick = { onNavigate(screen.route) }
            )
        }
    }
}
