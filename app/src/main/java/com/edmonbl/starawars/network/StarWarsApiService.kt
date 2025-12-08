package com.edmonbl.starawars.network

import com.edmonbl.starawars.model.PokemonDetails
import com.edmonbl.starawars.model.PokemonResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApiService {
    @GET("people/")
    suspend fun getPeople(@Query("page") page: Int = 1): PokemonResponse

    @GET("people/{id}/")
    suspend fun getPersonDetails(@Path("id") id: Int): PokemonDetails

    @GET("people/")
    suspend fun searchPeople(@Query("search") query: String): PokemonResponse
}

