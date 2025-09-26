package com.example.ejemplo6

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.ejemplo6.models.Anime
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AnimeViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

    var animeList = mutableStateListOf<Anime>()
    var favoriteList = mutableStateListOf<String>()

    init {
        loadAnimes()
        loadFavorites()
    }

    fun loadAnimes() {
        db.collection("animes")
            .get()
            .addOnSuccessListener { result ->
                animeList.clear()
                for (doc in result) {
                    val anime = Anime(
                        id = doc.id,
                        title = doc.getString("title") ?: "",
                        description = doc.getString("description") ?: "",
                        imageUrl = doc.getString("imageUrl") ?: ""
                    )
                    animeList.add(anime)
                }
            }
    }

    fun loadFavorites() {
        if (userId.isEmpty()) return
        db.collection("users").document(userId).collection("favorites")
            .get()
            .addOnSuccessListener { result ->
                favoriteList.clear()
                for (doc in result) {
                    favoriteList.add(doc.id)
                }
            }
    }

    fun toggleFavorite(animeId: String) {
        if (userId.isEmpty()) return
        val favRef = db.collection("users").document(userId).collection("favorites").document(animeId)

        if (favoriteList.contains(animeId)) {
            favRef.delete()
            favoriteList.remove(animeId)
        } else {
            favRef.set(mapOf("favorite" to true))
            favoriteList.add(animeId)
        }
    }

    fun isFavorite(animeId: String): Boolean {
        return favoriteList.contains(animeId)
    }
}
