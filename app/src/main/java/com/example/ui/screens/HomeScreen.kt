package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    onNavigateToProfile: () -> Unit,
    onNavigateToSupport: () -> Unit
) {
    var isFollowing by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("Anime") }
    
    val categories = listOf("Anime", "Musik", "J-Pop", "Lo-fi")
    
    val trendingMixes = listOf(
        Pair("Koleksi Musim Panas", "Musik AFI"),
        Pair("Karya Asli AFI", "Studio AFI"),
        Pair("Lo-fi Larut Malam", "Irama AFI")
    )
    
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // Main Screen Scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 100.dp) // Leave space for bottom nav
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Search Button (Glass Icon)
                IconButton(
                    onClick = { /* Search Action */ },
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.08f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                        .testTag("search_glass_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = OnSurfaceVariant
                    )
                }

                // Brand Title Info
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "selamat datang kembali",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurfaceVariant,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "AFI-CORPORATION",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Primary
                    )
                }

                // User profile avatar image
                IconButton(
                    onClick = onNavigateToProfile,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape)
                        .testTag("profile_avatar_button")
                ) {
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuB4olJpJ2K_fuYs-Z0r8_z_OQ7jDVK5XIAkh2z-QA6D5PpbbzWbCHEsceAOvwTBd0gtYJDjjuTJK8SSg2C-gCDFv2bwN77Ygn4QLuhU-3BmOcQrhrqRykuuqpdLHoUG0hGg-UVRXnyEQX5JUkiTeWRLuiu4NVnPQzEMDVejrP9ZdhTkBJlsDnRnycMLwFr4RT5GBoTQUu2WpVvvU1tg3x9QO-plsGaiQwr_C9-HG3SCdx6fJ_FRPb44JZ6HU4IDnlAfNKE06MD95RS4",
                        contentDescription = "Profile avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            // Hero Section (Aspect Ratio / High-fidelity Banner Card)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(440.dp)
                    .testTag("hero_banner_section")
            ) {
                // Background image
                AsyncImage(
                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBEDsaUz2eFukg1k2aXLjv9am7CieTRMCe4SBzknA2jv0-ZxTf84zYd4eIrEfjRBzSNkXEYC4LRJQiqnoevGNm4SGGcFuKPGeTD2yV_KLkOTAzUNQJj9wB2xxMN08HYjxH3nV9XPJ9vrIY8IlElDp39qjD6_bncZ2st8YVcIjK6p9Mz6IAgvDHp_AubkQ7hWQIlPJe6jZXfVHjI1XgeBLjpbWn5e31ZByh_NEJYXCgCh2wbVThFMjK-SGz9HfeCvBFd-dIWfZJIHPJg",
                    contentDescription = "AFI Hero Banner",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter
                )

                // Immersive atmospheric bottom gradient
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Background.copy(alpha = 0.3f),
                                    Background
                                )
                            )
                        )
                )

                // Bottom floating glass panel overlay
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 20.dp, vertical = 24.dp)
                        .fillMaxWidth(0.92f)
                        .background(
                            color = Color(0xFF171F33).copy(alpha = 0.5f),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = Color.White.copy(alpha = 0.08f),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(18.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "AFI",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            letterSpacing = 1.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Shooter Info Tag
                            Box(
                                modifier = Modifier
                                    .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(50))
                                    .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(50))
                                    .padding(horizontal = 14.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "Penembak",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = OnSurfaceVariant
                                )
                            }

                            // Follow Action Button with responsive toggle state
                            Button(
                                onClick = { isFollowing = !isFollowing },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isFollowing) PrimaryContainer.copy(alpha = 0.3f) else PrimaryContainer,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(50),
                                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .border(
                                        width = if (isFollowing) 1.dp else 0.dp,
                                        color = if (isFollowing) Primary.copy(alpha = 0.4f) else Color.Transparent,
                                        shape = RoundedCornerShape(50)
                                    )
                                    .testTag("follow_toggle_button")
                            ) {
                                Text(
                                    text = if (isFollowing) "Mengikuti" else "Ikuti",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Stats Horizontal Grid Splitter
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(Color.White.copy(alpha = 0.08f))
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            // Stat 1
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "10M", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Spacer(modifier = Modifier.height(2.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Groups,
                                        contentDescription = null,
                                        tint = OnSurfaceVariant,
                                        modifier = Modifier.size(11.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(text = "PENGIKUT", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = OnSurfaceVariant)
                                }
                            }
                            // Stat 2
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "50.6M", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Spacer(modifier = Modifier.height(2.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.SportsEsports,
                                        contentDescription = null,
                                        tint = OnSurfaceVariant,
                                        modifier = Modifier.size(11.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(text = "PEMAIN", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = OnSurfaceVariant)
                                }
                            }
                            // Stat 3
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "1.8K", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Spacer(modifier = Modifier.height(2.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Sensors,
                                        contentDescription = null,
                                        tint = OnSurfaceVariant,
                                        modifier = Modifier.size(11.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(text = "PENGALIR", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = OnSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // New Releases Category Section
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Rilis Baru",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnSurface,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Lazy Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    categories.forEach { category ->
                        val isActive = (category == selectedCategory)
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (isActive) PrimaryContainer.copy(alpha = 0.2f) else Color(0xFF171F33).copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(50)
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isActive) Primary.copy(alpha = 0.3f) else Color.White.copy(alpha = 0.06f),
                                    shape = RoundedCornerShape(50)
                                )
                                .clickable { selectedCategory = category }
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = category,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isActive) Primary else OnSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Trending Now Section
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Sedang Tren",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurface
                    )
                    Text(
                        text = "Lihat semua",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurfaceVariant,
                        modifier = Modifier
                            .clickable { onNavigateToSupport() }
                            .padding(4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Horizontal list of mixes
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(trendingMixes) { mix ->
                        Box(
                            modifier = Modifier
                                .width(140.dp)
                                .height(200.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(14.dp))
                                .clickable { /* Open Details */ }
                        ) {
                            // Poster (same beautiful character)
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBEDsaUz2eFukg1k2aXLjv9am7CieTRMCe4SBzknA2jv0-ZxTf84zYd4eIrEfjRBzSNkXEYC4LRJQiqnoevGNm4SGGcFuKPGeTD2yV_KLkOTAzUNQJj9wB2xxMN08HYjxH3nV9XPJ9vrIY8IlElDp39qjD6_bncZ2st8YVcIjK6p9Mz6IAgvDHp_AubkQ7hWQIlPJe6jZXfVHjI1XgeBLjpbWn5e31ZByh_NEJYXCgCh2wbVThFMjK-SGz9HfeCvBFd-dIWfZJIHPJg",
                                contentDescription = mix.first,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop,
                                alignment = Alignment.Center
                            )

                            // Glass scrim bottom gradient for content legibility
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f)),
                                            startY = 180f
                                        )
                                    )
                            )

                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = mix.first,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    lineHeight = 16.sp
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = mix.second,
                                    fontSize = 10.sp,
                                    color = OnSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // New Releases Section (TLOU Part I)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Rilis Baru",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurface
                    )
                    Text(
                        text = "Lihat semua",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurfaceVariant,
                        modifier = Modifier
                            .clickable { onNavigateToSupport() }
                            .padding(4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // The Last Of Us Part I Card (Glass panel container)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Image thumbnail
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuCPU0qW59DHG2DCGCjpKuUG68WnFA5roYojQSQfCW80TVrMMYI_HLtgKNhhoSvS-8t4DATNQ0UXckokVep8JoOh2hJ34m9OglPH8D7qSVnaY5Cy-7cGitjIwxY3MiAFCapFvM3lh2jnBQ7ynR876ZyrB9AGbDn1MpefvLdpIW9ShhD3h8Ni-COz71XQ-jBdOdKz-_AoUFDgceRR3QAbGo0nvQlegqPeSbTTs7BpGHb8zA-9SCy8E2Bk4qNIIJ7XxxGKHuhAp7nE9bHi",
                        contentDescription = "The Last Of Us Part I",
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "The Last Of Us Part I",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Aksi · Petualangan · Penembak",
                            fontSize = 11.sp,
                            color = OnSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
