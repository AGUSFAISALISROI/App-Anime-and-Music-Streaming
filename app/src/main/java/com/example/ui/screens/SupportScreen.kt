package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*

@Composable
fun SupportScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var selectedTier by remember { mutableStateOf("Pro") }
    var tipAmount by remember { mutableStateOf("") }
    
    val features = listOf(
        Triple("Pembaruan Lebih Cepat", "Lebih banyak sumber daya berarti iterasi lebih cepat dan menghadirkan fitur-fitur baru kepada Anda lebih cepat.", Color(0xFF4CD7F6)), // Secondary cyan
        Triple("Infrastruktur Lebih Baik", "Meningkatkan server untuk latensi lebih rendah serta pengalaman yang lebih lancar dan andal.", Color(0xFFEFC200)), // Tertiary yellow
        Triple("Pengembang Independen", "Tetap independen memungkinkan kami membangun demi komunitas, bukan untuk kepentingan korporasi.", Color(0xFFD2BBFF))  // Primary purple
    )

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
                .padding(bottom = 100.dp) // Navigate bar space
        ) {
            // Header bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.08f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                        .testTag("support_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }

                Text(
                    text = "Dukung Kami",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnSurfaceVariant
                )

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape)
                ) {
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuD3nqfGDgxwpeOF2vzXOhLWlUQBFzIsZs6gxzbvILX9XKGVgL6M0kPquunv8RjGu-NZuQGlfS5wmyuxDeomnlIszrzauRA4ntXp1zNa19QNSQXsfolmMVunyZeK9BkGtTYab0CrH7I9foKMtlMWGmOE9s5BoL_P__ma_qYkCgLAYBBxtdciVylS94cv7AavqlJlUiUHvlRF6goylFFVlsEa0evyGeouNnB1LjaZYuJR_2FM5aFzIWzOhIPqEek7P5aFagXiTXJ8Bdwj",
                        contentDescription = "Support User avatar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            // Hero Support Box Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Large heart floating icon element
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFF171F33).copy(alpha = 0.6f), RoundedCornerShape(24.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(24.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Primary,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Dukung Pengembangan Kami",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Primary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Membangun generasi berikutnya dari pengalaman imersif membutuhkan waktu dan kopi. Bantu kami menjaga server tetap berjalan dan kode terus mengalir.",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = OnSurfaceVariant,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Support Features info grid/list rows
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                features.forEach { feature ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icon bullet circle
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color(0xFF222A3D).copy(alpha = 0.5f), CircleShape)
                                .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when (feature.first) {
                                    "Pembaruan Lebih Cepat" -> Icons.Default.Speed
                                    "Infrastruktur Lebih Baik" -> Icons.Default.Security
                                    else -> Icons.Default.Code
                                },
                                contentDescription = null,
                                tint = feature.third,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {
                            Text(
                                text = feature.first,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = feature.second,
                                fontSize = 12.sp,
                                color = OnSurfaceVariant,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Select a Tier header
            Text(
                text = "Pilih Tingkat Dukungan",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Subscription Tiers layouts Column
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Tier 1: Coffee
                val t1Selected = selectedTier == "Coffee"
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(24.dp))
                        .border(
                            width = if (t1Selected) 2.dp else 1.dp,
                            color = if (t1Selected) Primary else Color.White.copy(alpha = 0.08f),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(20.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(Color(0xFF222A3D), RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(text = "TINGKAT 1", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = OnSurfaceVariant)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Kopi",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Text(
                        text = "$5",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black,
                        color = Primary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Perks
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Primary, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Peran Discord Pendukung", fontSize = 12.sp, color = OnSurfaceVariant)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Primary, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Nama dalam Kredit", fontSize = 12.sp, color = OnSurfaceVariant)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { selectedTier = "Coffee" },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (t1Selected) Primary else Color(0xFF222A3D)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (t1Selected) "Terpilih" else "Pilih",
                            fontWeight = FontWeight.Bold,
                            color = if (t1Selected) Color.Black else Color.White
                        )
                    }
                }

                // Tier 2: Pro (Most popular glowing design)
                val t2Selected = selectedTier == "Pro"
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF171F33).copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                            .border(
                                width = 2.dp,
                                color = if (t2Selected) Primary else Primary.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(24.dp)
                            )
                            .padding(horizontal = 24.dp, vertical = 24.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(Primary.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(text = "TINGKAT 2", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Primary)
                            }

                            // Popular badge
                            Box(
                                modifier = Modifier
                                    .background(PrimaryContainer, RoundedCornerShape(50))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(text = "PALING POPULER", fontSize = 9.sp, fontWeight = FontWeight.Black, color = Color.White)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Pro",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )

                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "$15",
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Black,
                                color = Secondary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "per bulan",
                                fontSize = 12.sp,
                                color = OnSurfaceVariant,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Perks
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Secondary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = "Semua Keuntungan Tingkat Kopi", fontSize = 13.sp, color = Color.White)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Secondary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = "Akses Awal ke Versi Beta", fontSize = 13.sp, color = Color.White)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Secondary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = "Lencana Pro Eksklusif", fontSize = 13.sp, color = Color.White)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // High contrast neon button
                        Button(
                            onClick = { selectedTier = "Pro" },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (t2Selected) Secondary else PrimaryContainer
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = if (t2Selected) "Terpilih" else "Langganan Sekarang",
                                fontWeight = FontWeight.Bold,
                                color = if (t2Selected) Color.Black else Color.White
                            )
                        }
                    }
                }

                // Tier 3: Legend
                val t3Selected = selectedTier == "Legend"
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(24.dp))
                        .border(
                            width = if (t3Selected) 2.dp else 1.dp,
                            color = if (t3Selected) Primary else Color.White.copy(alpha = 0.08f),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(20.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(Color(0xFF222A3D), RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(text = "TINGKAT 3", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = OnSurfaceVariant)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Legenda",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Text(
                        text = "$50",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFFEFC200) // Tertiary Gold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Perks
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Color(0xFFEFC200), modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Semua Keuntungan Tingkat Pro", fontSize = 12.sp, color = OnSurfaceVariant)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Color(0xFFEFC200), modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Saluran Masukan Pengembang Langsung", fontSize = 12.sp, color = OnSurfaceVariant)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Color(0xFFEFC200), modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Bingkai Avatar Kustom", fontSize = 12.sp, color = OnSurfaceVariant)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { selectedTier = "Legend" },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (t3Selected) Color(0xFFEFC200) else Color(0xFF222A3D)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (t3Selected) "Terpilih" else "Pilih",
                            fontWeight = FontWeight.Bold,
                            color = if (t3Selected) Color.Black else Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            // One-Time Custom Support Donation Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .background(Color(0xFF171F33).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                    .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                    .padding(18.dp)
            ) {
                Text(
                    text = "Dukungan Kustom Sekali Saja",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Hanya ingin memberikan tip? Masukkan jumlah berapa pun di bawah ini.",
                    fontSize = 12.sp,
                    color = OnSurfaceVariant
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Custom recessed text input with "$" prefix icon
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .background(Color(0xFF222A3D), RoundedCornerShape(12.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 14.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "$",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = OnSurfaceVariant
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            
                            // Native text field
                            BasicTextField(
                                value = tipAmount,
                                onValueChange = { value ->
                                    if (value.length <= 6 && value.all { it.isDigit() || it == '.' }) {
                                        tipAmount = value
                                    }
                                },
                                textStyle = LocalTextStyle.current.copy(
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                decorationBox = { innerTextField ->
                                    if (tipAmount.isEmpty()) {
                                        Text(
                                            text = "0.00",
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = OnSurfaceVariant.copy(alpha = 0.6f)
                                        )
                                    }
                                    innerTextField()
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // Donate Button action
                    Button(
                        onClick = {
                            val cleanAmount = tipAmount.trim()
                            if (cleanAmount.isNotEmpty() && cleanAmount.toDoubleOrNull() ?: 0.0 > 0.0) {
                                Toast.makeText(
                                    context,
                                    "Terima kasih atas donasi sebesar $$cleanAmount Anda!",
                                    Toast.LENGTH_LONG
                                ).show()
                                tipAmount = ""
                            } else {
                                Toast.makeText(
                                    context,
                                    "Silakan masukkan jumlah donasi yang valid.",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Primary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(52.dp)
                            .testTag("donate_submit_button")
                    ) {
                        Text(
                            text = "Donasi",
                            fontWeight = FontWeight.Bold,
                            color = OnPrimary
                        )
                    }
                }
            }
        }
    }
}
