package com.example.retrofitdemo.data.remote.model

data class PokemonListResponse(
    val count: Int,
    val results: List<PokemonDto>
)

data class PokemonDto(
    val name: String,
    val url: String
)
