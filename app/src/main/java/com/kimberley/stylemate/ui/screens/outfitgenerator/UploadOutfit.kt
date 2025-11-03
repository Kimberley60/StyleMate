package com.kimberley.stylemate.ui.screens.uploadoutfit

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.google.firebase.firestore.FirebaseFirestore
import com.kimberley.stylemate.utils.CloudinaryUploader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// ✨ GOLD-CHAMPAGNE THEME
data class GoldThemeColors(
    val primary: Color = Color(0xFFB8904E),
    val primaryDark: Color = Color(0xFF7A5A2F),
    val secondary: Color = Color(0xFFD7BFA3),
    val backgroundGradient: List<Color> = listOf(Color(0xFFFDF9F3), Color(0xFFEADCC8)),
    val cardBackground: Color = Color(0xFFF9F5EE),
    val onPrimary: Color = Color.White,
    val textColor: Color = Color(0xFF5C4630)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadOutfitScreen(
    navController: NavController,
    userGender: String,
    temperature: Double = 0.0,
    condition: String = "",
    themeColors: GoldThemeColors = GoldThemeColors()
) {
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var category by remember { mutableStateOf("") }
    var season by remember { mutableStateOf("") }
    var color by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isUploading by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current
    val firestore = if (!isPreview) FirebaseFirestore.getInstance() else null
    val snackbarHostState = remember { SnackbarHostState() }

    val categories = listOf("T-Shirt", "Dresses", "Trousers", "Jackets", "Shoes", "Tops")
    val seasons = listOf("Summer", "Winter", "Autumn", "Spring")

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> selectedImageUri = uri }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .shadow(10.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(themeColors.primaryDark, themeColors.primary)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "Upload Outfit",
                        color = themeColors.onPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                    if (condition.isNotEmpty()) {
                        Text(
                            text = "Weather: $condition, ${"%.1f".format(temperature)}°C",
                            color = themeColors.onPrimary.copy(alpha = 0.9f),
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { data ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(themeColors.primaryDark, themeColors.primary)
                                )
                            )
                            .padding(14.dp)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = data.visuals.message,
                            color = themeColors.onPrimary,
                            fontSize = 15.sp
                        )
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(themeColors.backgroundGradient))
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // 🖼️ Image Picker
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(themeColors.cardBackground)
                        .clickable { imagePickerLauncher.launch("image/*") }
                        .shadow(6.dp, RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedImageUri != null) {
                        AsyncImage(
                            model = selectedImageUri,
                            contentDescription = "Selected Outfit",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Default.AddAPhoto,
                                contentDescription = "Add Photo",
                                tint = themeColors.primary,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                "Tap to upload photo",
                                color = themeColors.textColor,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // 👕 Category Dropdown
                DropdownField(
                    label = "Select Category",
                    options = categories,
                    selected = category,
                    onSelect = { category = it },
                    accentColor = themeColors.primary,
                    textColor = themeColors.textColor
                )

                // 🌤️ Season Dropdown
                DropdownField(
                    label = "Select Season",
                    options = seasons,
                    selected = season,
                    onSelect = { season = it },
                    accentColor = themeColors.primary,
                    textColor = themeColors.textColor
                )

                // 🎨 Color Input
                StyledTextField(
                    value = color,
                    onValueChange = { color = it },
                    label = "Main Color",
                    accentColor = themeColors.primary,
                    textColor = themeColors.textColor
                )

                // 📝 Description Input
                StyledTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = "Description",
                    accentColor = themeColors.primary,
                    textColor = themeColors.textColor
                )

                // 💾 Upload Button
                Button(
                    onClick = {
                        if (selectedImageUri == null || category.isEmpty() || season.isEmpty()) {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Please select an image and fill all fields.")
                            }
                            return@Button
                        }

                        isUploading = true
                        coroutineScope.launch {
                            try {
                                val imageUrl = if (!isPreview) {
                                    CloudinaryUploader.uploadImage(context, selectedImageUri!!)
                                } else {
                                    "https://via.placeholder.com/300"
                                }

                                if (!isPreview) {
                                    val outfit = hashMapOf(
                                        "imageUrl" to imageUrl,
                                        "category" to category,
                                        "season" to season,
                                        "color" to color,
                                        "description" to description,
                                        "gender" to userGender
                                    )

                                    firestore?.collection("outfits")
                                        ?.add(outfit)
                                        ?.addOnSuccessListener {
                                            coroutineScope.launch {
                                                isUploading = false
                                                snackbarHostState.showSnackbar("✅ Outfit uploaded successfully!")
                                                delay(1500)
                                                delay(1500)
                                                navController.navigate(
                                                    "weather/${Uri.encode(selectedImageUri.toString())}"
                                                )


                                            }
                                        }
                                        ?.addOnFailureListener { e ->
                                            coroutineScope.launch {
                                                isUploading = false
                                                snackbarHostState.showSnackbar("Upload failed: ${e.message}")
                                            }
                                        }
                                } else {
                                    isUploading = false
                                    snackbarHostState.showSnackbar("Preview mode – no upload performed.")
                                }

                            } catch (e: Exception) {
                                e.printStackTrace()
                                withContext(Dispatchers.Main) {
                                    isUploading = false
                                    snackbarHostState.showSnackbar("Error: ${e.localizedMessage}")
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = themeColors.primary)
                ) {
                    if (isUploading)
                        CircularProgressIndicator(color = themeColors.onPrimary, strokeWidth = 2.dp)
                    else
                        Text("Upload Outfit", color = themeColors.onPrimary, fontSize = 17.sp)
                }

                // 🌟 Generate Outfit Button (Navigates to SuggestedMatchingOutfit)
                Button(
                    onClick = {
                        selectedImageUri?.let { uri ->
                            navController.navigate("suggestedMatchingOutfit/${Uri.encode(uri.toString())}")
                        } ?: coroutineScope.launch {
                            snackbarHostState.showSnackbar("Please upload or select an outfit image first.")
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = themeColors.secondary)
                ) {
                    Text("Generate Outfit", color = themeColors.primaryDark, fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    accentColor: Color,
    textColor: Color
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label, color = textColor) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = accentColor,
                unfocusedBorderColor = accentColor.copy(alpha = 0.4f)
            )
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it, color = textColor) },
                    onClick = {
                        onSelect(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    accentColor: Color,
    textColor: Color
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = textColor) },
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = accentColor,
            unfocusedBorderColor = accentColor.copy(alpha = 0.4f)
        )
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun UploadOutfitScreenPreview() {
    UploadOutfitScreen(
        navController = rememberNavController(),
        userGender = "Female",
        temperature = 27.5,
        condition = "Sunny"
    )
}
