package com.kimberley.stylemate.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage

// 🎨 StyleMate Luxury Theme
data class LuxuryGoldTheme(
    val gold: Color = Color(0xFFD4AF37),
    val champagne: Color = Color(0xFFEAD9B7),
    val ivory: Color = Color(0xFFFFF8E7),
    val deepBrown: Color = Color(0xFF4E3B1B)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    theme: LuxuryGoldTheme = LuxuryGoldTheme(),
    viewModel: ProfileViewModel = ProfileViewModel()
) {
    val profile by viewModel.userProfile.collectAsState()

    val gradientBg = Brush.verticalGradient(
        colors = listOf(theme.ivory, theme.champagne)
    )

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .background(
                        Brush.horizontalGradient(listOf(theme.deepBrown, theme.gold))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "My Profile",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradientBg)
                .padding(padding)
        ) {
            if (profile != null) {
                val user = profile!!

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    // 🖼️ Profile Image
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(theme.champagne)
                            .border(3.dp, theme.gold, CircleShape)
                            .shadow(8.dp, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncImage(
                            model = user.profileImageUrl,
                            contentDescription = "Profile Picture",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(115.dp)
                                .clip(CircleShape)
                        )
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "Edit Photo",
                            tint = theme.ivory.copy(alpha = 0.8f),
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .offset((-4).dp, (-4).dp)
                                .size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        user.name,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = theme.deepBrown
                    )
                    Text(
                        user.bio,
                        fontSize = 16.sp,
                        color = theme.deepBrown.copy(alpha = 0.7f)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // 📊 Stats
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        ProfileStat("Outfits", user.stats.outfits.toString(), theme)
                        ProfileStat("Favorites", user.stats.favorites.toString(), theme)
                        ProfileStat("Seasons", user.stats.seasons.toString(), theme)
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    // 🪩 Dynamic Action Items
                    user.actionItems.forEach { item ->
                        ProfileOptionCard(
                            icon = item.icon,
                            label = item.label,
                            color = item.color,
                            onClick = { navController.navigate(item.navRoute) }
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // 🌟 Premium
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(10.dp, RoundedCornerShape(16.dp))
                            .clickable { navController.navigate("premium") },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = theme.deepBrown)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                tint = theme.gold,
                                modifier = Modifier.size(32.dp)
                            )
                            Text(
                                "Upgrade to StyleMate Premium",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp
                            )
                            Text(
                                "Get AI stylist insights & exclusive looks",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))

                    // 🚪 Logout
                    TextButton(onClick = { /* TODO: handle logout */ }) {
                        Icon(Icons.Default.Logout, contentDescription = null, tint = theme.deepBrown)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Logout", color = theme.deepBrown, fontWeight = FontWeight.Medium)
                    }
                }
            } else {
                // Simple shimmer/loading
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = theme.deepBrown)
                }
            }
        }
    }
}

// 📊 Reusable Stat Box
@Composable
fun ProfileStat(label: String, value: String, theme: LuxuryGoldTheme) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = theme.gold)
        Text(label, fontSize = 14.sp, color = theme.deepBrown.copy(alpha = 0.8f))
    }
}

// 🪩 Reusable Option Card
@Composable
fun ProfileOptionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.2f)),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(26.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(label, color = Color(0xFF4E3B1B), fontWeight = FontWeight.Medium, fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(rememberNavController())
}
