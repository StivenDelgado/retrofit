package com.example.retrofitdemo.data.remote

import com.example.retrofitdemo.data.remote.model.PokemonListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface PokemonApiService {
    @GET("pokemon")
    suspend fun listPokemon(@Query("limit") limit: Int = 20): PokemonListResponse
}
