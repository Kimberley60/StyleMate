package com.kimberley.stylemate.model

data class User(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val userId: String = "",
    val profileImageUrl: String = "",
    val id: String = "",
    val name: String = "",
    val bio: String = "",
    val stats: UserStats = UserStats() // ← Uses shared model
)
