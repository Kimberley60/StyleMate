package com.kimberley.stylemate.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

// 🎭 Represents one clickable profile option card (e.g., Favorites, My Uploads)
data class ProfileActionItem(
    val icon: ImageVector,
    val label: String,
    val color: Color,
    val navRoute: String
)

// 📊 Represents user statistics
data class UserStats(
    val outfits: Int = 0,
    val favorites: Int = 0,
    val seasons: Int = 0
)

// 👤 Represents the full user profile data
data class UserProfile(
    val id: String = "",
    val name: String = "",
    val bio: String = "",
    val profileImageUrl: String = "",
    val stats: UserStats = UserStats(),
    val actionItems: List<ProfileActionItem> = emptyList()
)
