package com.edmonbl.starawars.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.edmonbl.starawars.data.PokemonDatabase
import com.edmonbl.starawars.model.FavoritePokemon
import com.edmonbl.starawars.model.Person
import com.edmonbl.starawars.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = PokemonDatabase.getDatabase(application).favoritePokemonDao()

    private val _people = MutableStateFlow<List<Person>>(emptyList())
    val people: StateFlow<List<Person>> = _people

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _favoriteIds = MutableStateFlow<Set<Int>>(emptySet())
    val favoriteIds: StateFlow<Set<Int>> = _favoriteIds

    init {
        loadPeople()
        loadFavoriteIds()
    }

    private fun loadPeople() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = RetrofitInstance.api.getPeople()
                _people.value = response.results
            } catch (e: Exception) {
                _error.value = "Error al cargar personajes: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun loadFavoriteIds() {
        viewModelScope.launch {
            dao.getAllFavorites().collect { favorites ->
                _favoriteIds.value = favorites.map { it.id }.toSet()
            }
        }
    }

    fun isFavorite(id: Int): Boolean {
        return _favoriteIds.value.contains(id)
    }
}

