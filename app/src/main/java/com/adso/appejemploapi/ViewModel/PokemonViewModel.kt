package com.adso.appejemploapi.ViewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adso.appejemploapi.Apiservice.RetrofitClient
import com.adso.appejemploapi.model.Pokemon
import kotlinx.coroutines.launch

class PokemonViewModel: ViewModel() {
    var pokemons = mutableStateListOf<Pokemon>()
        private set
    init {
        fetchPokemons()
    }

    private fun fetchPokemons(){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getPokemons(20)
                pokemons.addAll(response.results)
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}