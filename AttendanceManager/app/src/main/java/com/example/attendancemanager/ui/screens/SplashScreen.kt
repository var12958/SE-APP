package com.example.attendancemanager.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

/**
 * Splash screen with app logo and minimal animation
 */
@Composable
fun SplashScreen() {
    var showLogo by remember { mutableStateOf(false) }
    var showText by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        delay(200)
        showLogo = true
        delay(400)
        showText = true
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Animated logo placeholder (circle)
        AnimatedVisibility(
            visible = showLogo,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Logo circle (can be replaced with actual image)
                Text(
                    text = "📋",
                    fontSize = 64.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
        
        // App name
        AnimatedVisibility(
            visible = showText,
            enter = slideInVertically(initialOffsetY = { 20 }),
            exit = slideOutVertically()
        ) {
            Text(
                text = "Attendance Manager",
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        
        // Subtitle
        AnimatedVisibility(
            visible = showText,
            enter = slideInVertically(initialOffsetY = { 30 }),
            exit = slideOutVertically()
        ) {
            Text(
                text = "Stay organized, stay on track",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
