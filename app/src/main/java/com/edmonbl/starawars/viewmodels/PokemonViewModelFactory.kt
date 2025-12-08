package com.edmonbl.starawars.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.edmonbl.starawars.data.PokemonDatabase
import com.edmonbl.starawars.model.FavoritePokemon
import com.edmonbl.starawars.model.PokemonDetails
import com.edmonbl.starawars.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PokemonViewModelFactory {
    companion object {
        fun create(application: Application): PokemonViewModel {
            return PokemonViewModel(application)
        }
    }
}

