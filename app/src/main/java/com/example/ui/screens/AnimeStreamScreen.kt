package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*

@Composable
fun AnimeStreamScreen() {
    var selectedCategory by remember { mutableStateOf("Semua") }
    
    val categories = listOf("Semua", "Cyberpunk", "Mecha", "Shonen", "Keseharian (Slice of Life)")

    // Pulsing live animation dot
    val infiniteTransition = rememberInfiniteTransition(label = "LiveDotPulse")
    val pulseSize by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutLinearInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Size"
    )

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // Outer column content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 110.dp) // Gap for navigation bar
        ) {
            // High fidelity header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Search icon
                IconButton(
                    onClick = { /* Search logic */ },
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.08f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = OnSurfaceVariant
                    )
                }

                // Title label details
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "HUB LANGSUNG",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurfaceVariant,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Anime",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = Primary
                    )
                }

                // User Avatar profile info icon
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape)
                ) {
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuCMbvSzKhoxlcY1rkQFk_xcgPZNPrg9sT5ar7kRA_UITt8ZVulAHlsZWoaqTaaqlXCGcQFkktWQv8-VuNijv5qjw5fyARtW_5hZob9yqwv98OSl7x-zoHQ5FthlOw89vAsV6_QKXIRHlakGwlJ5UXRO9yEUigpyY7bD9LLK9W4ggfcrRv4WFLxQMMcN-jQXVv7jup1rKHQFMvEVliSsz0634Ur_ihgIhb3_kckgRSE2FAXHj4KV0Cx2SlWNSmj6dfeynO-oxtp5fD1e",
                        contentDescription = "Anime user avatar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            // Categories horizontal list row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                categories.forEach { category ->
                    val isActive = (category == selectedCategory)
                    Box(
                        modifier = Modifier
                            .background(
                                color = if (isActive) Primary else Color(0xFF171F33).copy(alpha = 0.4f),
                                shape = RoundedCornerShape(100)
                            )
                            .border(
                                width = 1.dp,
                                color = if (isActive) Color.Transparent else Color.White.copy(alpha = 0.08f),
                                shape = RoundedCornerShape(100)
                            )
                            .clickable { selectedCategory = category }
                            .padding(horizontal = 18.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = category,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isActive) OnPrimary else OnSurface
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Featured Live Stream section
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
                        text = "Siaran Langsung Terpopuler",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Lihat semua",
                        fontSize = 12.sp,
                        color = Primary,
                        modifier = Modifier.clickable { /* See All Streams */ }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Large cinematic stream poster card shape
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
                        .background(Color(0xFF131B2E))
                ) {
                    // Background city artwork
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAvSsKYcjIDzCIqGsyq9hM_6FUMZsPzlQutL5PrMJGHlkTuu3d_iZNK3N2ZZNA7UCspnlB2115pCLyXj2Aaf_UGnessb7JGAu78ZWKHenzTDjNpz5A-jdr67N_geuvlGmM9T_vI1dkrB9PX-FbkATlhtBTGcp-Qc3PcQIHP5GA-ensljdewlnQv3jDXJ4H6Hnma3P12vq68t_JMEdKKMHYa9BBzaw2nCmW65jALf7vxIRZgPPY7raYf5X0WbyhF0BcDkfLRzWLizm-y",
                        contentDescription = "Featured Cyber Stream",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    // Scrim transparency
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Black.copy(alpha = 0.2f),
                                        Color.Black.copy(alpha = 0.5f),
                                        Color.Black.copy(alpha = 0.9f)
                                    )
                                )
                            )
                    )

                    // Top Left "LIVE" Badge overlay
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(14.dp)
                            .background(Color(0xFFBA1A1A).copy(alpha = 0.9f), RoundedCornerShape(4.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "LANGSUNG",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    // Top Right "viewer count" badge overlay
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(14.dp)
                            .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Visibility,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "24.5k",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    // Content on bottom
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        // Streamer Profile meta-bar
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Streamer icon circle
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBLmh9BD5qtpN64CEl9GOWhIDyMhowYup1hSIao-DMVK0hDAYSeF_Caa0wtk0Bo2ByMIm87Wn4R5BRctLE4wE6r8nmQs9inE-0D5Y_o_WUzuTNeRq0IFcko9bKu5IjI4fDnqt-Xwc-z_kCBx0UcupOlooXqkkg759eDObrPM6fbyLdkbYHyqKUtOVy4Pxa0D86QZy2PRmwOfBVBBUkobx4YeuG7h7qHBlGDDIc_tmhwsNvaK-WtboJHtzmU7ISKwNsPbTtOSsoux27u",
                                contentDescription = "Streamer avatar",
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, Primary, CircleShape),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Column {
                                Text(
                                    text = "NeoTokyo_V",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Row {
                                    Box(
                                        modifier = Modifier
                                            .background(Primary.copy(alpha = 0.2f), RoundedCornerShape(2.dp))
                                            .padding(horizontal = 5.dp, vertical = 2.dp)
                                    ) {
                                        Text(text = "Aksi", fontSize = 9.sp, color = Primary, fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .background(Secondary.copy(alpha = 0.2f), RoundedCornerShape(2.dp))
                                            .padding(horizontal = 5.dp, vertical = 2.dp)
                                    ) {
                                        Text(text = "Fiksi Ilmiah", fontSize = 9.sp, color = Secondary, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Stream Title
                        Text(
                            text = "Cyber-Pulse: Episode 01 Premiere",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            lineHeight = 24.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        // Subtitle
                        Text(
                            text = "Bergabunglah dalam acara nonton bersama global untuk pemutaran perdana Cyber-Pulse. Dapatkan hadiah eksklusif!",
                            fontSize = 12.sp,
                            color = OnSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Midnight Sessions list row section
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Sesi Tengah Malam",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Lebih Banyak",
                        fontSize = 13.sp,
                        color = OnSurfaceVariant,
                        modifier = Modifier.clickable { /* More action */ }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Lazy horizontal scroll row of sessions
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Session Item 1: Chill lofi
                    Column(
                        modifier = Modifier.width(240.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(136.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFF171F33))
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuADENAd2P5ks9ZXDM_ax8a41aQDpJwJNSSqNLyB4HWICDF7tzxyV9PcylPpUbtWRK1rzqD4j-7Q3pkgSutrHHiFzFosUTFgRgn2gUFJ7ireYnP3DkwVqPwnGdTdX62UMVTzz8Ggn3IhMF0r24a7pMWFNyfTOWOhal5630pD3w1vjENMz4s78pTeikZPiqbuO_DX1x2pFChrcfw_e0uOpKidKquqT-1WWT2KCIBdV8LlgUucz7kqA87wJDytLOXI0NfuKwY8iZ4Vmzh0",
                                contentDescription = "Cozy Code",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Scrim gradient
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                                        )
                                    )
                            )

                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "45:20",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Irama Lo-Fi & Siaran Santai",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "ChillOtaku • 1.2rb menonton",
                            fontSize = 11.sp,
                            color = OnSurfaceVariant
                        )
                    }

                    // Session Item 2: Magic action
                    Column(
                        modifier = Modifier.width(240.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(136.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFF171F33))
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAalifG0yDQY03gzVMtEa6nv_XAsUD2dSs-KF1aFbVBtDPrc1tVqEVX4oMET7thl9HJpwhKR9Bgk2mguPABxVA4rfHhKy2PsTuz0k8JIV8YEV21p0OkyOc2uWyPXTXWPfb1FywL4nOkvObxyU0W_9wCq7XVygh47eXTag-gr3QWbev9C30KbB7pqgPEoUxnHL1OUDD0RkAUX1aMyEDbLw0iocuNBLyqAMN0ko4rIE8fCT0u1LEWNsDZksZGz56Xk9U1sNPwRH97fujk",
                                contentDescription = "Cozy Code Review",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Scrim gradient
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                                        )
                                    )
                            )

                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "24:00",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Arcane Magic: Peninjauan Ep 12",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "MageTalks • 8.5rb menonton",
                            fontSize = 11.sp,
                            color = OnSurfaceVariant
                        )
                    }

                    // Session Item 3: Mecha placeholder fallback
                    Column(
                        modifier = Modifier.width(240.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(136.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(SurfaceContainerLow)
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Image,
                                contentDescription = "",
                                tint = OnSurfaceVariant.copy(alpha = 0.4f),
                                modifier = Modifier.size(36.dp)
                            )

                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(8.dp)
                                    .background(Color(0xFFBA1A1A).copy(alpha = 0.9f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "LANGSUNG",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Menggambar Desain Mecha",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "StudioArt • 540 menonton",
                            fontSize = 11.sp,
                            color = OnSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
