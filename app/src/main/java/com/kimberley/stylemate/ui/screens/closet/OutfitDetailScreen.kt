package com.kimberley.stylemate.ui.screens.closet

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.kimberley.stylemate.model.Outfit
import com.kimberley.stylemate.ui.theme.WarmGold
import com.kimberley.stylemate.ui.theme.ChampagneGold
import com.kimberley.stylemate.ui.theme.SoftIvory
import com.kimberley.stylemate.ui.theme.DeepGold
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OutfitDetailScreen(
    outfit: Outfit,
    onBack: () -> Unit,
    onEdit: (Outfit) -> Unit,
    onDelete: (Outfit) -> Unit,
    themeColors: DetailThemeColors = DetailThemeColors()
) {
    var isFavorite by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = themeColors.backgroundColor,
        topBar = {
            // 🌟 Gradient Top Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .shadow(15.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(themeColors.primaryDark, themeColors.primary)
                        )
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = themeColors.onPrimary
                        )
                    }
                    Text(
                        text = "Outfit Details",
                        color = themeColors.onPrimary,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                    IconButton(onClick = { onEdit(outfit) }) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "Edit",
                            tint = themeColors.onPrimary
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(themeColors.surface)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 👗 Outfit Image with Favorite Icon
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .shadow(8.dp)
            ) {
                AsyncImage(
                    model = outfit.imageUrl,
                    contentDescription = outfit.category,
                    modifier = Modifier
                        .matchParentSize()
                        .clip(RoundedCornerShape(20.dp))
                )

                IconButton(
                    onClick = { isFavorite = !isFavorite },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .background(
                            color = Color.White.copy(alpha = 0.25f),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) themeColors.primary else themeColors.onPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🎨 Color Palette Section
            Text(
                text = "Color Palette",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = themeColors.primaryDark,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(start = 8.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 🎨 Updated colors (white, black, red, green, blue)
                val colors = listOf(
                    Color.White,
                    Color.Black,
                    Color.Red,
                    Color(0xFF2ECC71), // Green
                    Color(0xFF3498DB)  // Blue
                )
                colors.forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(1.dp, Color.Gray.copy(alpha = 0.3f), CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            // 🏷️ Outfit Info
            Text(
                text = outfit.category,
                color = themeColors.primaryDark,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Season: ${outfit.season}",
                color = themeColors.secondaryText,
                fontSize = 17.sp,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Weather: ${outfit.weather}",
                color = themeColors.secondaryText,
                fontSize = 17.sp,
                textAlign = TextAlign.Center
            )

            outfit.description?.let {
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = it,
                    color = themeColors.bodyText,
                    fontSize = 15.sp,
                    lineHeight = 21.sp,
                    textAlign = TextAlign.Justify,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ✨ “Wear Now” Button
            Button(
                onClick = { /* TODO: implement Try On / AR feature */ },
                colors = ButtonDefaults.buttonColors(containerColor = themeColors.primary),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(50.dp)
                    .shadow(4.dp, RoundedCornerShape(10.dp))
            ) {
                Text(
                    "Wear Now",
                    fontWeight = FontWeight.SemiBold,
                    color = themeColors.onPrimary,
                    fontSize = 17.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🗑️ Delete Outfit Button
            Button(
                onClick = { onDelete(outfit) },
                colors = ButtonDefaults.buttonColors(containerColor = themeColors.errorColor),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(46.dp)
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = themeColors.onError
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Delete Outfit",
                    color = themeColors.onError,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

/**
 * 🌈 Softcoded Theme Configuration
 */
data class DetailThemeColors(
    val primary: Color = WarmGold,
    val primaryDark: Color = DeepGold,
    val backgroundColor: Color = SoftIvory,
    val surface: Color = ChampagneGold.copy(alpha = 0.15f),
    val onPrimary: Color = SoftIvory,
    val errorColor: Color = Color(0xFF8C2E2E),
    val onError: Color = SoftIvory,
    val secondaryText: Color = Color.DarkGray,
    val bodyText: Color = Color(0xFF5A4634)
)

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun OutfitDetailScreenPreview() {
    val sampleOutfit = Outfit(
        outfitId = "1",
        userId = "001",
        category = "Golden Summer Dress",
        season = "Summer",
        weather = "Sunny",
        description = "A radiant gold dress with soft flowing fabric — perfect for warm, sunny days or elegant evening dinners.",
        imageUrl = "https://via.placeholder.com/500x600.png?text=Golden+Dress"
    )

    OutfitDetailScreen(
        outfit = sampleOutfit,
        onBack = {},
        onEdit = {},
        onDelete = {},
        themeColors = DetailThemeColors()
    )
}
