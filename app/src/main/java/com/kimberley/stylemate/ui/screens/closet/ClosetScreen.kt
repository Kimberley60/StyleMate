package com.kimberley.stylemate.ui.screens.closet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.navigation.NavController
import com.kimberley.stylemate.ui.screens.closet.ClosetViewModel
import com.kimberley.stylemate.model.Outfit
import com.kimberley.stylemate.navigation.ROUT_CLOSET
import com.kimberley.stylemate.navigation.ROUT_HOME
import com.kimberley.stylemate.navigation.ROUT_PROFILE
import com.kimberley.stylemate.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClosetScreen(
    navController: NavController,
    userGender: String,
    outfits: List<Outfit>,
    onAddOutfit: () -> Unit,
    onOutfitClick: (Outfit) -> Unit,
    onSearch: (String) -> Unit,
    viewModel: ClosetViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val outfits by viewModel.outfits.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    // Load outfits on first composition
    LaunchedEffect(Unit) {
        viewModel.loadOutfitsFromFirebase()
    }


    Scaffold(
        containerColor = SoftIvory,
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .shadow(15.dp)
                    .background(
                        Brush.verticalGradient(listOf(DeepGold, WarmGold))
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "My Closet",
                        color = SoftIvory,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                    IconButton(onClick = { /* optional search icon click */ }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = SoftIvory
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            AddOutfitButtonWithDropdown(onAddOutfit = {
                navController.navigate("upload_outfit")
            })
        },
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(ChampagneGold.copy(alpha = 0.2f))
        ) {
            // 🔍 Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.updateSearch(it) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = WarmGold,
                    unfocusedBorderColor = Color.Gray,
                    cursorColor = WarmGold
                )
            )

            // 🪶 Category Chips
            val categories = if (userGender.lowercase() == "male") {
                listOf("All", "Shirts", "Trousers", "Suits", "Shoes")
            } else {
                listOf("All", "Dresses", "Skirts", "Tops", "Shoes")
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { viewModel.updateCategory(category) },
                        label = { Text(category) },
                        shape = RoundedCornerShape(16.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = WarmGold,
                            selectedLabelColor = SoftIvory,
                            containerColor = Color(0xFFFDF5E6),
                            labelColor = DeepGold
                        )
                    )
                }
            }

            // 👗 Outfit Grid
            val filteredOutfits = viewModel.getFilteredOutfits()

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 180.dp),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                if (filteredOutfits.isEmpty()) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Text(
                            "No outfits found",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            color = Color.Gray,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    items(filteredOutfits) { outfit ->
                        OutfitCard(
                            outfit = outfit,
                            onClick = {
                                // Navigate to outfit details (optional)
                                 navController.navigate("outfit_detail/${outfit.outfitId}")
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AddOutfitButtonWithDropdown(onAddOutfit: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("Select Category") }

    Box {
        FloatingActionButton(
            onClick = { expanded = !expanded },
            containerColor = WarmGold,
            contentColor = SoftIvory,
            modifier = Modifier.shadow(10.dp, shape = RoundedCornerShape(50))
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Outfit")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(SoftIvory)
                .padding(4.dp)
        ) {
            val categories = listOf(
                "Dresses", "Trousers", "Shirts", "Skirts",
                "Jackets", "Shoes", "Shorts", "Blouses"
            )
            categories.forEach { category ->
                DropdownMenuItem(
                    text = { Text(category) },
                    onClick = {
                        selectedCategory = category
                        expanded = false
                        onAddOutfit()
                    }
                )
            }
        }
    }
}

@Composable
fun OutfitCard(outfit: Outfit, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = SoftIvory)
    ) {
        Column {
            AsyncImage(
                model = outfit.imageUrl,
                contentDescription = outfit.category,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = outfit.category,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold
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

@Composable
fun BottomNavigationBar(navController: NavController) {
    val items = listOf(
        BottomNavItem("Home", Icons.Default.Dashboard, ROUT_HOME),
        BottomNavItem("Closet", Icons.Default.ShoppingBag, ROUT_CLOSET),
        BottomNavItem("Profile", Icons.Default.Star, ROUT_PROFILE)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .shadow(20.dp)
            .background(Brush.verticalGradient(listOf(DeepGold, WarmGold)))
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp,
            modifier = Modifier.fillMaxSize()
        ) {
            items.forEach { item ->
                val selected = item.label == "Closet"
                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        if (!selected) {
                            navController.navigate(item.route) {
                                popUpTo(ROUT_HOME) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    },
                    icon = {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .graphicsLayer { alpha = 0.9f }
                        ) {
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .blur(10.dp)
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
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }
    }
}

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)
