package com.kimberley.stylemate.ui.screens.closet


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.kimberley.stylemate.model.Outfit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ClosetViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private var listenerRegistration: ListenerRegistration? = null

    // 👗 Outfits list
    private val _outfits = MutableStateFlow<List<Outfit>>(emptyList())
    val outfits: StateFlow<List<Outfit>> = _outfits

    // 🎯 Filter & Search state
    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    // 📡 Realtime Firestore Listener
    fun loadOutfitsFromFirebase() {
        val userId = auth.currentUser?.uid ?: return

        // Remove old listener if any
        listenerRegistration?.remove()

        listenerRegistration = firestore.collection("outfits")
            .whereEqualTo("userId", userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    error.printStackTrace()
                    return@addSnapshotListener
                }

                val outfitsList = snapshot?.toObjects(Outfit::class.java) ?: emptyList()
                _outfits.value = outfitsList
            }
    }

    // 🔍 Update search query
    fun updateSearch(query: String) {
        _searchQuery.value = query
    }

    // 🔄 Filter by category
    fun updateCategory(category: String) {
        _selectedCategory.value = category
    }

    // ➕ Add a new outfit (already handled by UploadOutfitViewModel, but safe fallback)
    fun addOutfit(outfit: Outfit) {
        viewModelScope.launch {
            firestore.collection("outfits")
                .document(outfit.outfitId)
                .set(outfit)
                .addOnFailureListener { it.printStackTrace() }
        }
    }

    // ❌ Delete outfit
    fun removeOutfit(outfitId: String) {
        viewModelScope.launch {
            firestore.collection("outfits")
                .document(outfitId)
                .delete()
                .addOnFailureListener { it.printStackTrace() }
        }
    }

    // 🧠 Filter logic for UI
    fun getFilteredOutfits(): List<Outfit> {
        val currentQuery = _searchQuery.value.lowercase()
        val currentCategory = _selectedCategory.value

        return _outfits.value.filter { outfit ->
            (currentCategory == "All" || outfit.category.equals(currentCategory, true)) &&
                    (currentQuery.isEmpty() || outfit.category.contains(currentQuery, true))
        }
    }

    override fun onCleared() {
        super.onCleared()
        listenerRegistration?.remove()
    }
}
