package com.example.attendancemanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.attendancemanager.navigation.BottomNavigationBar
import com.example.attendancemanager.navigation.Screen
import com.example.attendancemanager.ui.screens.DashboardScreen
import com.example.attendancemanager.ui.screens.HistoryScreen
import com.example.attendancemanager.ui.screens.ProfileScreen
import com.example.attendancemanager.ui.screens.SplashScreen
import com.example.attendancemanager.ui.screens.TimetableScreen
import com.example.attendancemanager.ui.screens.TimetableSetupScreen
import com.example.attendancemanager.ui.theme.AttendanceManagerTheme
import com.example.attendancemanager.viewmodel.AppState
import com.example.attendancemanager.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AttendanceManagerTheme {
                AttendanceManagerApp()
            }
        }
    }
}

@Composable
fun AttendanceManagerApp(
    appViewModel: AppViewModel = viewModel()
) {
    val appState by appViewModel.appState.collectAsState()
    val navController = rememberNavController()
    var currentRoute by remember { mutableStateOf(Screen.Dashboard.route) }
    
    when (appState) {
        is AppState.Loading -> {
            // Loading state
        }
        
        is AppState.Splash -> {
            SplashScreen()
        }
        
        is AppState.TimetableSetup -> {
            TimetableSetupScreen(
                onTimetableSetupComplete = {
                    appViewModel.completeTimetableSetup()
                }
            )
        }
        
        is AppState.MainApp -> {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    BottomNavigationBar(
                        currentRoute = currentRoute,
                        onNavigate = { route ->
                            currentRoute = route
                            navController.navigate(route) {
                                // Pop up to the start destination of the graph to avoid building up a large
                                // stack of destinations on the back stack as users select items
                                popUpTo(navController.graph.startDestinationRoute!!) {
                                    saveState = true
                                }
                                // Avoid multiple copies of the same destination when
                                // re-selecting the same item
                                launchSingleTop = true
                                // Restore state when re-selecting a previously selected item
                                restoreState = true
                            }
                        }
                    )
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = Screen.Dashboard.route,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(Screen.Dashboard.route) {
                        DashboardScreen()
                    }
                    
                    composable(Screen.Timetable.route) {
                        TimetableScreen()
                    }
                    
                    composable(Screen.History.route) {
                        HistoryScreen()
                    }
                    
                    composable(Screen.Profile.route) {
                        ProfileScreen()
                    }
                }
            }
        }
    }
}
