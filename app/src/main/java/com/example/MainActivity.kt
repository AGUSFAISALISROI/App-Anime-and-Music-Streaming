package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.screens.*
import com.example.ui.theme.Background
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.Primary
import com.example.ui.theme.SurfaceContainerLow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                AppContainer()
            }
        }
    }
}

@Composable
fun AppContainer() {
    var showSplash by remember { mutableStateOf(true) }
    var currentTab by remember { mutableStateOf("home") }
    var previousTab by remember { mutableStateOf("home") }

    if (showSplash) {
        SplashScreen(onSplashFinished = { showSplash = false })
    } else {
        Scaffold(
            bottomBar = {
                // Glassmorphism bottom bar anchored to safe inset area
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Background)
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .background(Color(0xFF171F33).copy(alpha = 0.61f), RoundedCornerShape(20.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 12.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Tab 1: Home
                        val t1Active = currentTab == "home"
                        IconButton(
                            onClick = { 
                                previousTab = currentTab
                                currentTab = "home" 
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (t1Active) Primary.copy(alpha = 0.08f) else Color.Transparent)
                                .testTag("nav_home_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Beranda",
                                tint = if (t1Active) Primary else Color(0xFF958DA1),
                                modifier = Modifier.size(if (t1Active) 28.dp else 24.dp)
                            )
                        }

                        // Tab 2: Music Feed
                        val t2Active = currentTab == "music"
                        IconButton(
                            onClick = { 
                                previousTab = currentTab
                                currentTab = "music" 
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (t2Active) Primary.copy(alpha = 0.08f) else Color.Transparent)
                                .testTag("nav_music_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Musik",
                                tint = if (t2Active) Primary else Color(0xFF958DA1),
                                modifier = Modifier.size(if (t2Active) 28.dp else 24.dp)
                            )
                        }

                        // Tab 3: Videos (Center Pulsing active item)
                        val t3Active = currentTab == "video"
                        IconButton(
                            onClick = { 
                                previousTab = currentTab
                                currentTab = "video" 
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (t3Active) Primary.copy(alpha = 0.08f) else Color.Transparent)
                                .testTag("nav_video_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Videocam,
                                contentDescription = "Video",
                                tint = if (t3Active) Primary else Color(0xFF958DA1),
                                modifier = Modifier.size(if (t3Active) 28.dp else 24.dp)
                            )
                        }

                        // Tab 4: Donate Hearts
                        val t4Active = currentTab == "support"
                        IconButton(
                            onClick = { 
                                previousTab = currentTab
                                currentTab = "support" 
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (t4Active) Primary.copy(alpha = 0.08f) else Color.Transparent)
                                .testTag("nav_support_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = "Dukungan",
                                tint = if (t4Active) Primary else Color(0xFF958DA1),
                                modifier = Modifier.size(if (t4Active) 28.dp else 24.dp)
                            )
                        }

                        // Tab 5: Profile
                        val t5Active = currentTab == "profile"
                        IconButton(
                            onClick = { 
                                previousTab = currentTab
                                currentTab = "profile" 
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (t5Active) Primary.copy(alpha = 0.08f) else Color.Transparent)
                                .testTag("nav_profile_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Profil",
                                tint = if (t5Active) Primary else Color(0xFF958DA1),
                                modifier = Modifier.size(if (t5Active) 28.dp else 24.dp)
                            )
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Background)
                    .padding(innerPadding)
            ) {
                // Crossfade animation wrapper around native tabs
                Crossfade(targetState = currentTab, label = "ScreenTransition") { tab ->
                    when (tab) {
                        "home" -> {
                            HomeScreen(
                                onNavigateToProfile = { 
                                    previousTab = currentTab
                                    currentTab = "profile" 
                                },
                                onNavigateToSupport = { 
                                    previousTab = currentTab
                                    currentTab = "support" 
                                }
                            )
                        }
                        "music" -> {
                            MusicFeedScreen()
                        }
                        "video" -> {
                            AnimeStreamScreen()
                        }
                        "support" -> {
                            SupportScreen(
                                onBack = { 
                                    currentTab = previousTab
                                }
                            )
                        }
                        "profile" -> {
                            ProfileScreen()
                        }
                    }
                }
            }
        }
    }
}

