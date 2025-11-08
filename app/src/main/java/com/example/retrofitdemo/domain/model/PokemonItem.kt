package com.example.retrofitdemo.domain.model

data class PokemonItem(
    val name: String,
    val url: String
) {
    val displayName: String = name.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
}
