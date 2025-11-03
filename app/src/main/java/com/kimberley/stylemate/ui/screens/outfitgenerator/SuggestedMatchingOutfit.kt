package com.kimberley.stylemate.ui.screens.outfitgenerator

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.kimberley.stylemate.R
import com.kimberley.stylemate.model.Outfit
import com.kimberley.stylemate.navigation.ROUT_UPLOADOUTFIT
import com.kimberley.stylemate.ui.screens.closet.ClosetViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuggestedMatchingOutfit(
    navController: NavController,
    imageUri: String,
    temperature: Double,
    condition: String,
    closetViewModel: ClosetViewModel = viewModel()
) {
    var showResult by remember { mutableStateOf(false) }

    val uploadedUri = remember(imageUri) {
        if (imageUri.isNotEmpty()) Uri.parse(imageUri)
        else Uri.parse("https://via.placeholder.com/300")
    }

    // Detect outfit type
    val outfitType = remember(imageUri) {
        when {
            imageUri.contains("dress", ignoreCase = true) -> "Dress"
            imageUri.contains("shirt", ignoreCase = true) -> "Shirt"
            imageUri.contains("jacket", ignoreCase = true) -> "Jacket"
            imageUri.contains("shoe", ignoreCase = true) -> "Shoe"
            imageUri.contains("trouser", ignoreCase = true) -> "Trouser"
            else -> "Casual"
        }
    }

    val matchData = remember(outfitType) {
        when (outfitType) {
            "Dress" -> OutfitMatch(
                R.drawable.dress,
                "Elegant Evening Match",
                "Perfect for warm events and dinners 🌇",
                listOf(
                    "Pair with nude or gold heels.",
                    "Add a light cardigan or shawl for evening chill.",
                    "Minimal gold jewelry complements perfectly."
                )
            )
            "Shirt" -> OutfitMatch(
                R.drawable.shirt,
                "Smart Casual Match",
                "Ideal for daytime outings ☀️",
                listOf(
                    "Combine with beige chinos or dark jeans.",
                    "Add a casual watch and clean sneakers.",
                    "Roll sleeves for a relaxed look."
                )
            )
            "Jacket" -> OutfitMatch(
                R.drawable.jacket,
                "Cool Weather Combo",
                "Perfect for breezy evenings 🌤️",
                listOf(
                    "Layer with a plain tee or turtle neck.",
                    "Pair with slim-fit jeans or leggings.",
                    "Boots complete the confident aesthetic."
                )
            )
            "Shoe" -> OutfitMatch(
                R.drawable.shoe,
                "Footwear Focused Look",
                "Versatile style that enhances any outfit 👟",
                listOf(
                    "Match with neutral-toned trousers or jeans.",
                    "Maintain contrast — dark shoes, light outfit.",
                    "Accessorize subtly to keep balance."
                )
            )
            "Trouser" -> OutfitMatch(
                R.drawable.trousers,
                "Effortless Everyday Vibe",
                "Perfect for errands or casual hangouts 🏙️",
                listOf(
                    "Pair with a tucked-in tee and sneakers.",
                    "Add a crossbody bag for utility chic.",
                    "Avoid loud patterns to keep balance."
                )
            )
            else -> OutfitMatch(
                R.drawable.shorts,
                "Luxury Casual Blend",
                "Stylish and relaxed for sunny conditions ☀️",
                listOf(
                    "Add a tailored blazer for sophistication.",
                    "Gold accessories enhance the palette.",
                    "Nude sandals finish the premium tone."
                )
            )
        }
    }

    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFF8E7),
            Color(0xFFF7E7CE),
            Color(0xFFD4AF37)
        )
    )

    // Load outfits from ClosetViewModel
    val outfits by closetViewModel.outfits.collectAsState()
    LaunchedEffect(Unit) {
        closetViewModel.loadOutfitsFromFirebase()
        delay(2000)
        showResult = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBrush)
            .padding(16.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize()) {

            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color(0xFF7B5804))
                }
                Text(
                    text = "AI Luxury Match ✨",
                    color = Color(0xFF7B5804),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Loading
            AnimatedVisibility(visible = !showResult, enter = fadeIn(), exit = fadeOut()) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Color(0xFFD4AF37))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Analyzing your stylish outfit...",
                        color = Color(0xFF7B5804),
                        fontSize = 16.sp
                    )
                }
            }

            // Result & AI Match Card
            AnimatedVisibility(visible = showResult, enter = fadeIn(), exit = fadeOut()) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                        .animateContentSize()
                ) {
                    Text(
                        text = "Your Uploaded Outfit",
                        color = Color(0xFF7B5804),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Image(
                        painter = rememberAsyncImagePainter(uploadedUri),
                        contentDescription = "Uploaded Outfit",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(180.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .border(2.dp, Color(0xFFD4AF37), RoundedCornerShape(18.dp))
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // AI Match Card
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBF0)),
                        elevation = CardDefaults.cardElevation(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                            .shadow(12.dp, RoundedCornerShape(24.dp))
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFFD4AF37),
                                modifier = Modifier.size(48.dp)
                            )
                            Text(
                                text = matchData.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = Color(0xFF7B5804),
                                modifier = Modifier.padding(top = 4.dp)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Image(
                                painter = painterResource(id = matchData.imageRes),
                                contentDescription = "Matched Outfit",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(200.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .border(2.dp, Color(0xFFD4AF37), RoundedCornerShape(20.dp))
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Info,
                                    contentDescription = null,
                                    tint = Color(0xFFE0C16D),
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = matchData.description,
                                    color = Color(0xFF4E3B1B),
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))
                            Divider(color = Color(0xFFD4AF37).copy(alpha = 0.3f))
                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "💎 Style Tips",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color(0xFF7B5804)
                            )

                            Spacer(modifier = Modifier.height(8.dp))
                            matchData.tips.forEach { tip ->
                                Text(
                                    text = "• $tip",
                                    color = Color(0xFF4E3B1B),
                                    fontSize = 15.sp,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(22.dp))

                            Button(
                                onClick = { navController.navigate(ROUT_UPLOADOUTFIT) },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37))
                            ) {
                                Text(
                                    "Try Another Outfit",
                                    color = Color.White,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 👗 Show matching outfits from ClosetViewModel
                    Text(
                        text = "Your Closet Matches",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF7B5804),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 140.dp),
                        contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (outfits.isEmpty()) {
                            item {
                                Text(
                                    "No matching outfits in your closet",
                                    color = Color.Gray,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        } else {
                            items(outfits) { outfit ->
                                OutfitCard(outfit = outfit, onClick = {
                                    // Optional: navigate to outfit detail
                                    navController.navigate("outfit_detail/${outfit.outfitId}")
                                })
                            }
                        }
                    }
                }
            }
        }
    }
}

// Reuse OutfitCard from ClosetScreen
@Composable
fun OutfitCard(outfit: Outfit, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBF0))
    ) {
        Column {
            Image(
                painter = rememberAsyncImagePainter(outfit.imageUrl),
                contentDescription = outfit.category,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = outfit.category,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD4AF37)
                )
                Text(
                    text = "${outfit.season} • ${outfit.weather}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
    }
}

// 🪶 Data class for AI match (unchanged)
data class OutfitMatch(
    val imageRes: Int,
    val title: String,
    val description: String,
    val tips: List<String>
)

@Preview(showBackground = true)
@Composable
fun SuggestedMatchingOutfitPreview() {
    SuggestedMatchingOutfit(
        navController = androidx.navigation.compose.rememberNavController(),
        imageUri = "https://example.com/dress.jpg",
        temperature = 25.0,
        condition = "Sunny"
    )
}
