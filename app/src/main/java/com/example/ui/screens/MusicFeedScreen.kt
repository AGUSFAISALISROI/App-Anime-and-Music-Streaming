package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*

@Composable
fun MusicFeedScreen() {
    var selectedGenre by remember { mutableStateOf("Lo-Fi") }
    
    val genres = listOf("Lo-Fi", "Elektronik", "J-Pop", "Akustik")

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
                .padding(bottom = 110.dp) // Navigate bar padding
        ) {
            // Top App Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { /* Search genre */ },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White.copy(alpha = 0.08f), CircleShape)
                            .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = Primary
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "selamat datang kembali", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = OnSurfaceVariant)
                        Text(text = "@cat11", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    }
                }

                // Profile circular thumbnail
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape)
                ) {
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuCnTzOUjIEKLx6wc32x2npJgKP6Q_vBM6X3eTTurFGkfmza3o9SHWoxe6gx8qYSOKBDrJ_ncdHVN8FT-8rJbEY7nf6YFLKHHc_vM9IoeG_tlYvM3YlRrAy2fpmtZE-F4CN6tDHlHfYKT95JIyvOuxZ3xSD2JrA6DPyn2GRCn_EssTh0acjoBh63T71HqBMutv1vpBFcipMXPQr1vbgB7YXzLadTCaN98zh-c_Ch6E_Dm1LlHXRo0dDOyxBbiwXnmrgo_c0LtXaJNgLL",
                        contentDescription = "cat11 avatar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Genres chip row
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Genre",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 12.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    genres.forEach { genre ->
                        val isActive = (genre == selectedGenre)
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
                                .clickable { selectedGenre = genre }
                                .padding(horizontal = 22.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = genre,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isActive) OnPrimary else OnSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Trending Mixes horizontal carousel
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Koleksi Campuran Populer",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Lihat semua",
                        fontSize = 12.sp,
                        color = OnSurfaceVariant,
                        modifier = Modifier.clickable { /* See All mixes */ }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Scroll mixes
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Item 1: Midnight Lo-Fi
                    Column(modifier = Modifier.width(160.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuArwpxCo8VkN_x2TzgHC88IJXu5WGAwZjTE-OvOXy_MAZD4kEJiEKUCmvE8luw523Kek3ElnQk15kAUhNVsfKSKcEzP9Whop-W_7OlabLqxvyDOvb4-fWDssXzmyFp9goqLkLfhCmz0gNAmNGdyjZE3jVb_wMb5veTzSbVB9J9XNQd-DJP1-3W3aRcPHvLe8XZ7bnM6Y42pQz9dPUL593hOmOlRNBsnjrBERU_kvJdpq6oCRh3MXwg94zAyBp59OjbxuvN1fkNuDckp",
                                contentDescription = "Midnight Lo-Fi",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Scrim gradient
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                        )
                                    )
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Midnight Lo-Fi", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text(text = "Irama untuk belajar", fontSize = 11.sp, color = OnSurfaceVariant)
                    }

                    // Item 2: Tokyo Neon J-Pop
                    Column(modifier = Modifier.width(160.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuDchoJhVtbwUpudWncr7FKTHcY7Wu1vazfoDSTemiF-m6JZj7Wd-mlXk9oERwU2-8QwBxd6YJVXPnB52ynAMM4RrdjsXFDBo_SrsHS0WYko-kvbIooVTxjmZqQd-_PUpzjtTLS9UVTa7XdenxtwHq3Q9UVJ4Cs1nylzuFjR3UEPAjOac94Ob_Rh-okTufwaHmC0PWCHR3qFqcuOBrGlVv59S5RNMxZSFkmBdUZN0RCFyk-Kr1-8GMPHmr-WfqMOhUbJoqOXV1WB-wC0",
                                contentDescription = "Tokyo Neon",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Scrim gradient
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                        )
                                    )
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Tokyo Neon", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text(text = "Lagu J-Pop Terpopuler", fontSize = 11.sp, color = OnSurfaceVariant)
                    }

                    // Item 3: Retrowave Synthwave Night
                    Column(modifier = Modifier.width(160.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuDqjiR8LtEAyIGTq9UpRL6xOogc9XhEzokocjQL6bIgNu1yfeHR22m16zctsgwkSUYBne3NzmeHjfrLa5YzSug2ip8KOxlUc1PSXLO-671jdYQly7tRFgfq9R283DwtU2BA6aTXL3Im_J9VUA-XpKvnO5YPUf94dlmSYaUAWgkYOhUDi5Jom-q5NVX0Zyh5QRIFkO9EOJyiVYbEOiLJ_6Qaf35PPryyne5qcbLc_ifiwIsNs0ajFYsPcasdn-csOw6sGeqxBpsY2Q8k",
                                contentDescription = "Synthwave Night",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Scrim gradient
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                        )
                                    )
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Synthwave Night", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text(text = "Elektronik Retro", fontSize = 11.sp, color = OnSurfaceVariant)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Live Concerts section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Konser Langsung",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Lihat semua",
                        fontSize = 12.sp,
                        color = OnSurfaceVariant,
                        modifier = Modifier.clickable { /* See All concerts */ }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // High fidelity concerts container card
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                ) {
                    Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                        AsyncImage(
                            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuB5SIHU2mLDVIN3I6uA8kwf3Tu5uP3GCV6b5y7mJzytoVXw0AQR6MooiwOBUhjXXocTn4NC-q25Yp3Jh8-tpHr4TgJbIqqEH4F5uWKHqa6hln1pxNedbb2sjZha3zWLCWARORUH-eB2N3EDVMFcI7MOhzgaeAnwUJSbAkLPQ2_WXk7xXGK15sEbU-8un5stPrypm6VAxhyfiisA1MTyskb9zCof7qSKOYjy2sV6NSD95c_wy9smIAAuDs510fS4-_hlKAt2mK9rhq5V",
                            contentDescription = "Electric Daisy Set",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                        // Scrim
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))
                                    )
                                )
                        )

                        // LIVE tag & view count overlay
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(10.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .background(Color(0xFFBA1A1A), RoundedCornerShape(4.dp))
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
                                Text(text = "LANGSUNG", fontSize = 9.sp, fontWeight = FontWeight.Black, color = Color.White)
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Row(
                                modifier = Modifier
                                    .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Visibility,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(11.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "12.4k", fontSize = 10.sp, color = Color.White)
                            }
                        }
                    }

                    // DJ Info metadata
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuCeQTY6VhMTry80s70QIa0GEkzRjDd7Z8aIxCX64ulsw3l6QdQTKmhukVPdGEfTUyIB0Ow1kC2ArsiKDkCht0Tvfr8aNcAh_zUbSaZVu6zPfnkLS0j3Kw1RZ8owfJYhzGIi1xd5Rg0jC9Zoi3LzkF94u73pJMFKZBRifmzYWOX6HE_xcXRW28IX_Js154h_dxd9fBVschUQpDG_IasPEdpZUVxV9lq_W65tUCcf2UF8gBAWHKV5gSW3jXuryfrhrQfabUDGz3W3fZo8",
                            contentDescription = "DJ Nova",
                            modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "Electric Daisy Carnival - Live Set",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(text = "@dj_nova", fontSize = 11.sp, color = OnSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
