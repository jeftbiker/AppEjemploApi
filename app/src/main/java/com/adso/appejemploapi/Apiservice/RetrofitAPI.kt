package com.adso.appejemploapi.Apiservice

import com.adso.appejemploapi.model.Pokemon
import com.adso.appejemploapi.model.PokemonResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Query

interface RetrofitAPI {
    @GET("pokemon")
    suspend fun getPokemons(@Query("limit") limit: Int = 20): PokemonResponse
}