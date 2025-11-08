package com.example.retrofitdemo.data.repository

import com.example.retrofitdemo.data.remote.PokemonApiService
import com.example.retrofitdemo.data.remote.model.PokemonDto
import com.example.retrofitdemo.domain.model.PokemonItem
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class PokemonRepository(
    private val apiService: PokemonApiService,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun fetchPokemon(limit: Int = 20): Result<List<PokemonItem>> = withContext(ioDispatcher) {
        runCatching {
            apiService.listPokemon(limit).results.map(::mapToDomain)
        }.mapError(::wrapException)
    }

    private fun mapToDomain(dto: PokemonDto): PokemonItem = PokemonItem(
        name = dto.name,
        url = dto.url
    )

    private fun wrapException(throwable: Throwable): Throwable = when (throwable) {
        is IOException -> PokemonRepositoryException(
            message = "Revisa tu conexión a internet e inténtalo de nuevo.",
            cause = throwable
        )
        is HttpException -> PokemonRepositoryException(
            message = "El servidor respondió con un error (${throwable.code()}).",
            cause = throwable
        )
        else -> PokemonRepositoryException(
            message = "Ocurrió un error inesperado.",
            cause = throwable
        )
    }
}

class PokemonRepositoryException(
    override val message: String,
    override val cause: Throwable? = null
) : Exception(message, cause)

private inline fun <T> Result<T>.mapError(transform: (Throwable) -> Throwable): Result<T> = fold(
    onSuccess = { Result.success(it) },
    onFailure = { Result.failure(transform(it)) }
)
