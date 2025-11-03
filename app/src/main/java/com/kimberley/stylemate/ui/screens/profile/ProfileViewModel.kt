package com.kimberley.stylemate.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import com.kimberley.stylemate.model.ProfileActionItem
import com.kimberley.stylemate.model.UserProfile
import com.kimberley.stylemate.model.UserStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import androidx.navigation.NavController

class ProfileViewModel : ViewModel() {

    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile

    init {
        // Load user info when ViewModel initializes
        fetchUserProfile()
    }

    private fun fetchUserProfile() {
        viewModelScope.launch {
            // ✅ Simulated backend data (softcoded for now)
            val fetchedProfile = UserProfile(
                id = "U123",
                name = "Kimberley Styles",
                bio = "Effortless Elegance ✨",
                profileImageUrl = "https://res.cloudinary.com/demo/image/upload/v1692321430/fashion_user.jpg", // example placeholder
                stats = UserStats(
                    outfits = 18,
                    favorites = 9,
                    seasons = 4
                ),
                actionItems = listOf(
                    ProfileActionItem(Icons.Default.ShoppingBag, "My Uploads", Color(0xFFD4AF37), "uploads"),
                    ProfileActionItem(Icons.Default.AutoAwesome, "AI Recommendations", Color(0xFFEAD9B7), "weather_screen"),
                    ProfileActionItem(Icons.Default.Favorite, "Favorites", Color(0xFFD4AF37).copy(alpha = 0.8f), "favorites"),
                    ProfileActionItem(Icons.Default.Settings, "Preferences & Settings", Color(0xFFFFF8E7), "settings")
                )
            )
            _userProfile.value = fetchedProfile
        }
    }

    // 🧭 Logout (placeholder)
    fun logout(navController: NavController) {
        viewModelScope.launch {
            // TODO: clear user session or token if backend auth exists
            navController.navigate("login") {
                popUpTo("profile") { inclusive = true }
            }
        }
    }

    // 🧪 Used in @Preview for demo
    fun mockUserData() {
        _userProfile.value = UserProfile(
            id = "P001",
            name = "Demo User",
            bio = "Style with Confidence 💎",
            profileImageUrl = "https://via.placeholder.com/300",
            stats = UserStats(12, 6, 3),
            actionItems = listOf(
                ProfileActionItem(Icons.Default.ShoppingBag, "My Uploads", Color(0xFFD4AF37), "uploads"),
                ProfileActionItem(Icons.Default.Favorite, "Favorites", Color(0xFFEAD9B7), "favorites")
            )
        )
    }
}
