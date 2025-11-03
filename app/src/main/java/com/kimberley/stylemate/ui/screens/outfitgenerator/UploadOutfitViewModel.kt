package com.kimberley.stylemate.ui.screens.uploadoutfit

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.kimberley.stylemate.model.Outfit
import com.kimberley.stylemate.utils.CloudinaryUploader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class UploadOutfitViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    // UI state
    private val _isUploading = MutableStateFlow(false)
    val isUploading = _isUploading.asStateFlow()

    private val _uploadMessage = MutableStateFlow<String?>(null)
    val uploadMessage = _uploadMessage.asStateFlow()

    /**
     * Uploads the outfit image to Cloudinary and saves metadata to Firestore.
     */
    fun uploadOutfit(
        context: Context,
        imageUri: Uri,
        category: String,
        season: String,
        color: String,
        description: String,
        gender: String
    ) {
        val userId = auth.currentUser?.uid ?: run {
            _uploadMessage.value = "User not authenticated."
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                _isUploading.value = true

                // ✅ STEP 1: Upload image to Cloudinary
                val imageUrl = CloudinaryUploader.uploadImage(context, imageUri)

                // ✅ STEP 2: Create outfit model
                val outfitId = firestore.collection("outfits").document().id
                val outfit = Outfit(
                    outfitId = outfitId,
                    userId = userId,
                    imageUrl = imageUrl,
                    category = category,
                    season = season,
                    color = color,
                    description = description,
                    gender = gender
                )

                // ✅ STEP 3: Save to Firestore
                firestore.collection("outfits")
                    .document(outfitId)
                    .set(outfit)
                    .await()

                _uploadMessage.value = "✅ Outfit uploaded successfully!"
            } catch (e: Exception) {
                _uploadMessage.value = "Upload failed: ${e.localizedMessage}"
            } finally {
                _isUploading.value = false
            }
        }
    }

    fun clearMessage() {
        _uploadMessage.value = null
    }
}
