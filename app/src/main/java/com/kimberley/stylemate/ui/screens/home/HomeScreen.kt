package com.kimberley.stylemate.ui.screens.home

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.R
import com.kimberley.stylemate.navigation.ROUT_CLOSET
import com.kimberley.stylemate.navigation.ROUT_SUGGESTEDMATCHINGOUTFIT
import com.kimberley.stylemate.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, userGender: String) {
    // ✅ Simple log check to verify navigation argument
    LaunchedEffect(Unit) {
        println("🧭 HomeScreen received gender: $userGender")
    }

    // You can also show it on screen temporarily for testing:
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome, $userGender user!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }

    val textPrimary = Color(0xFFA87143)
    val textSecondary = SoftIvory

    val cards = listOf(
        HomeCardData(
            title = "Your Closet",
            description = "Organize your outfits easily",
            buttonText = "Open Closet",
            route = ROUT_CLOSET,
            background = WarmGold.copy(alpha = 0.9f),
            textColor = SoftIvory,
            icon = Icons.Default.ShoppingBag
        ),
        HomeCardData(
            title = "Generate Outfit",
            description = "Find styles for today's weather",
            buttonText = "Get Started",
            route = ROUT_SUGGESTEDMATCHINGOUTFIT,
            background = ChampagneGold.copy(alpha = 0.9f),
            textColor = textPrimary,
            icon = Icons.Default.Add
        )
    )

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            // 🔶 Premium Gradient Bottom Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .shadow(20.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF8C6336),
                                WarmGold
                            )
                        )
                    )
            ) {
                NavigationBar(
                    containerColor = Color.Transparent,
                    tonalElevation = 0.dp,
                    modifier = Modifier.fillMaxSize()
                ) {
                    val items = listOf(
                        BottomNavItem("Home", Icons.Default.Dashboard),
                        BottomNavItem("Closet", Icons.Default.ShoppingBag),
                        BottomNavItem("Profile", Icons.Default.Star)
                    )

                    items.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = index == 0,
                            onClick = {
                                when (item.label) {
                                    "Closet" -> navController.navigate(ROUT_CLOSET)
                                    // Add other screens if needed
                                }
                            },
                            icon = {
                                // ✨ Glowing icons
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .graphicsLayer { alpha = 0.9f }
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .matchParentSize()
                                            .blur(
                                                radius = 10.dp,
                                                edgeTreatment = BlurredEdgeTreatment.Unbounded
                                            )
                                            .background(
                                                Brush.radialGradient(
                                                    colors = listOf(
                                                        Color.White.copy(alpha = 0.25f),
                                                        Color.Transparent
                                                    )
                                                )
                                            )
                                    )
                                    Icon(
                                        item.icon,
                                        contentDescription = item.label,
                                        tint = SoftIvory,
                                        modifier = Modifier.align(Alignment.Center)
                                    )
                                }
                            },
                            label = {
                                Text(
                                    item.label,
                                    color = SoftIvory,
                                    fontWeight = if (index == 0) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->

        // 🌆 Background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.Black)
        ) {
            Image(
                painter = painterResource(id = R.drawable.homeb),
                contentDescription = "Fashion background",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .blur(
                        radius = 10.dp,
                        edgeTreatment = BlurredEdgeTreatment.Unbounded
                    )
            )

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(Color.Black.copy(alpha = 0.25f))
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Spacer(modifier = Modifier.height(60.dp))

                // 🧍 Personalized Greeting
                val greeting = when (userGender.lowercase()) {
                    "female" -> "Welcome, Stylish Queen 👑"
                    "male" -> "Welcome, Trendsetter 👔"
                    else -> "Welcome to StyleMate 👋"
                }

                Text(
                    text = greeting,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = textSecondary
                )

                Spacer(modifier = Modifier.height(120.dp))

                cards.forEach { card ->
                    HomeActionCard(card = card, navController = navController)
                    Spacer(modifier = Modifier.height(18.dp))
                }
            }
        }
    }
}

@Composable
fun HomeActionCard(card: HomeCardData, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clickable {
                if (card.route == ROUT_SUGGESTEDMATCHINGOUTFIT) {
                    val sampleImageUri = Uri.encode("https://via.placeholder.com/300")
                    val defaultTemperature = 25.0f
                    val defaultCondition = "Sunny"
                    navController.navigate("suggestedMatchingOutfit/$sampleImageUri/$defaultTemperature/$defaultCondition")
                } else {
                    navController.navigate(card.route)
                }
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = card.background)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(16.dp)
            ) {
                Icon(
                    card.icon,
                    contentDescription = card.title,
                    tint = card.textColor,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    card.title,
                    color = card.textColor,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    card.description,
                    color = card.textColor.copy(alpha = 0.85f),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = {
                        if (card.route == ROUT_SUGGESTEDMATCHINGOUTFIT) {
                            val sampleImageUri = Uri.encode("https://via.placeholder.com/300")
                            val defaultTemperature = 25.0f
                            val defaultCondition = "Sunny"
                            navController.navigate("suggestedMatchingOutfit/$sampleImageUri/$defaultTemperature/$defaultCondition")
                        } else {
                            navController.navigate(card.route)
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = card.textColor,
                        contentColor = card.background
                    )
                ) {
                    Text(
                        text = card.buttonText,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

// 🪶 Data Models
data class HomeCardData(
    val title: String,
    val description: String,
    val buttonText: String,
    val route: String,
    val background: Color,
    val textColor: Color,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

data class BottomNavItem(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(navController = rememberNavController(), userGender = "female")
}
