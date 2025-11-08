package com.example.retrofitdemo.data

import com.example.retrofitdemo.data.remote.PokemonApiService
import com.example.retrofitdemo.data.repository.PokemonRepository
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import strikt.api.expectThat
import strikt.assertions.contains
import strikt.assertions.hasSize
import strikt.assertions.isEqualTo
import strikt.assertions.isFailure
import strikt.assertions.isNotNull
import strikt.assertions.isSuccess

@OptIn(ExperimentalCoroutinesApi::class)
class PokemonRepositoryTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var moshi: Moshi

    @Before
    fun setUp() {
        mockWebServer = MockWebServer().also { it.start() }
        moshi = Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `fetchPokemon returns list when server responds with success`() = runTest {
        val dispatcher = UnconfinedTestDispatcher(testScheduler)
        val repository = PokemonRepository(apiService(), dispatcher)

        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(200)
                .setBody(successResponse)
        )

        val result = repository.fetchPokemon()

        expectThat(result).isSuccess()
        val items = result.getOrThrow()
        expectThat(items).hasSize(2)
        expectThat(items[0].name).isEqualTo("bulbasaur")
    }

    @Test
    fun `fetchPokemon returns failure when server responds with error`() = runTest {
        val dispatcher = UnconfinedTestDispatcher(testScheduler)
        val repository = PokemonRepository(apiService(), dispatcher)

        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(500)
        )

        val result = repository.fetchPokemon()

        expectThat(result).isFailure()
        expectThat(result.exceptionOrNull()?.message).isNotNull().contains("servidor")
    }

    private fun apiService(): PokemonApiService {
        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()

        return retrofit.create(PokemonApiService::class.java)
    }

    private val successResponse = """
        {
          "count": 2,
          "results": [
            { "name": "bulbasaur", "url": "https://pokeapi.co/api/v2/pokemon/1/" },
            { "name": "ivysaur", "url": "https://pokeapi.co/api/v2/pokemon/2/" }
          ]
        }
    """.trimIndent()
}
