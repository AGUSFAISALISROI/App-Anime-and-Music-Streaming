package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*

@Composable
fun ProfileScreen() {
    var selectedTag by remember { mutableStateOf("Valorant") }
    var selectedTab by remember { mutableStateOf("Anime") }
    var likedGame1 by remember { mutableStateOf(true) }
    var likedGame2 by remember { mutableStateOf(false) }

    val tags = listOf("Valorant", "Call Of Duty", "APEX")
    val tabs = listOf("Anime", "Musik", "Daftar Putar", "Tentang")

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 100.dp) // Gap for bottom navigate bar
        ) {
            // Background Image/Header Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
            ) {
                AsyncImage(
                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBCvgIVaei7HL9V1VmJgNtaoyk7nsz6CR6E4bQmtjr-LgaN2N-redtBopaCcZYplo7tSZ5XXifobA6EEUfozUHjw_cyVV0IVBeevU340P_vTfXgpJkscAt0LIesqIRu5nCZmTyEwPvdY8spJdnmdPcRdlL4wzLD7WzwomrXAfEujV13Hx6A-5Fsp59fFe1WjSkdVwqmQqo2n-AXKUGTiLwtVoW043hjhtJAnsepCA9QiRMqnlxjI2WgO1G0EA6LxQBTVBMHVPUU967h",
                    contentDescription = "Cover Landscape",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Bottom smooth gradient blend
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Background.copy(alpha = 0.6f), Background)
                            )
                        )
                )

                // Header bar buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                        .align(Alignment.TopCenter),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { /* Go Back or Notification */ },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.Black.copy(alpha = 0.3f), CircleShape)
                            .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Color.White
                        )
                    }

                    IconButton(
                        onClick = { /* Menu */ },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.Black.copy(alpha = 0.3f), CircleShape)
                            .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreHoriz,
                            contentDescription = "Menu",
                            tint = Color.White
                        )
                    }
                }
            }

            // Main info, slightly overlapping cover image at -100.dp
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-80).dp)
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Circular avatar with color stroke
                Box(
                    modifier = Modifier.size(104.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Outer glow/gradient border
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.verticalGradient(listOf(Secondary, Primary)),
                                shape = CircleShape
                            )
                    )

                    // Avatar actual image with border cut out
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuD4juEgCXwqFFJaRO222GuDkgT7m6ST1JkrN0GlVNJPXlO8Fj5jLsriJW6YzQ6Ou8sYAT6oV4lvsI4TMP32hr78ng92AIjvyjg6bP22jbQWLAFMllOCxj-tI3vZ9mZsm8oswPbozPc_T92IP5vL2bUpmnO7cUIBx8eEJPxjuKOKactysFvUP3KYadRmMd_9Ix9e93yP6mMMGugzkygfiKJlkvDMOdH5zzwfpKiu63_vWhhROdHGLaSLmpx-k6wLTEQOBO3EdCv85LmO",
                        contentDescription = "AFI User Avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .border(3.dp, Background, CircleShape)
                    )

                    // Profile Left Badge (Fire icon red circle)
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .offset(x = (-8).dp, y = (0).dp)
                            .size(32.dp)
                            .background(
                                Brush.linearGradient(listOf(Color(0xFFFF5462), Color(0xFFC60012))),
                                CircleShape
                            )
                            .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Fire Streak",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    // Profile Right Badge (ID bubble)
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .offset(x = 16.dp, y = 8.dp)
                            .size(32.dp)
                            .background(Color(0xFF171F33).copy(alpha = 0.5f), CircleShape)
                            .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "ID",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // User names
                Text(
                    text = "AFI-CORPORATION",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Profil Merek Resmi",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = OnSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Custom Game Tags row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    tags.forEach { tag ->
                        val isSelected = (tag == selectedTag)
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (isSelected) PrimaryContainer.copy(alpha = 0.2f) else Color(0xFF171F33).copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(100)
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) Primary.copy(alpha = 0.4f) else Color.White.copy(alpha = 0.08f),
                                    shape = RoundedCornerShape(100)
                                )
                                .clickable { selectedTag = tag }
                                .padding(horizontal = 16.dp, vertical = 7.dp)
                        ) {
                            Text(
                                text = tag,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Primary else OnSurfaceVariant
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Glass Statistics metrics dashboard panel
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                        .padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Posts
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "Postingan", fontSize = 12.sp, color = OnSurfaceVariant)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "1rb", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }

                    // Divider
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(32.dp)
                            .background(Color.White.copy(alpha = 0.1f))
                    )

                    // Followers
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "Pengikut", fontSize = 12.sp, color = OnSurfaceVariant)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "420rb", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }

                    // Divider
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(32.dp)
                            .background(Color.White.copy(alpha = 0.1f))
                    )

                    // Following
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "Mengikuti", fontSize = 12.sp, color = OnSurfaceVariant)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "95", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Horizontal Content Tabs
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(width = (0.5).dp, color = Color.White.copy(alpha = 0.08f), shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    tabs.forEach { tab ->
                        val isSelected = (tab == selectedTab)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selectedTab = tab }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = tab,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Primary else OnSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                if (isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .width(28.dp)
                                            .height(2.dp)
                                            .background(
                                                color = Primary,
                                                shape = RoundedCornerShape(1.dp)
                                            )
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Recent Activities title header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Aktivitas Terbaru",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Lihat semua",
                        fontSize = 13.sp,
                        color = OnSurfaceVariant,
                        modifier = Modifier.clickable { /* See All click */ }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Horizontal scroll activity items
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Card 1
                    Column(
                        modifier = Modifier
                            .width(260.dp)
                            .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuA5acxUHpfgN22WxhL0EHYUj1MB1Ca9SVAGpjQGsQmR6hkqSkrEiSNzBgL2in89KHxloArbAH6aSUw20yYwt0KKg5AYf5gncP7W8ARwVG0GDJ_ScTl23fAGT1v-a5Ut3I_haOS7n_sYq1zuBOkwEg3-_K6Rn1PHwBT0TvqLEmqkWoZwQkYMObunXg6A3LuQPTCIWhDR3HmN7g3RX4HgIdXz4TJUbhy4Bc4z-bV5RPhpjmtrLlAx_lQhX4lQaj4PPbFT3UqzX_siPHTY",
                                contentDescription = "Stream 1",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                                contentScale = ContentScale.Crop
                            )

                            // Scrim gradient
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color(0xFF171F33).copy(alpha = 0.9f))
                                        )
                                    )
                            )

                            // Badge duration
                            Row(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Schedule,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(10.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(text = "1j 35m", fontSize = 10.sp, color = Color.White)
                            }

                            // Heart interactive toggle
                            IconButton(
                                onClick = { likedGame1 = !likedGame1 },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(8.dp)
                                    .size(28.dp)
                                    .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = if (likedGame1) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Like",
                                    tint = if (likedGame1) Color(0xFFFF486C) else Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }

                        Text(
                            text = "Tonton: Cyberpunk Edgerunners - Ep 01",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    // Card 2
                    Column(
                        modifier = Modifier
                            .width(260.dp)
                            .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAzb6_TQQX1Ppja70G3dUy8ocVi-C5_Z36YiRrczUQsdLEl0fzso0CUTctyvNOve56uB6WOE5agEfu28lnDzp-ha9IkKLkOFiguDftwIfm1I0w109FRdwv2ZoCGoFMkAIc8NU5We3cxcXvG90S7NZCyGSSlSel1GFE_Orcv7ZMl4w4-hST9SOZJRcenZedz3d3RNo1h_g8a3TSONv5YVvdxMmiEgrSQahgujuzoA8reyDmTvzzqPbjKG5Y76RZvR8k2Slx0pvjOIRie",
                                contentDescription = "Stream 2",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                                contentScale = ContentScale.Crop
                            )

                            // Scrim gradient
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color(0xFF171F33).copy(alpha = 0.9f))
                                        )
                                    )
                            )

                            // Badge duration
                            Row(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Schedule,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(10.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(text = "45m", fontSize = 10.sp, color = Color.White)
                            }

                            // Heart interactive toggle
                            IconButton(
                                onClick = { likedGame2 = !likedGame2 },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(8.dp)
                                    .size(28.dp)
                                    .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = if (likedGame2) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Like",
                                    tint = if (likedGame2) Color(0xFFFF486C) else Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }

                        Text(
                            text = "Dengar: Midnight City - AFI Remix",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}
