package com.example.pokekotlin.data.repository

import com.example.pokekotlin.data.model.*
import com.example.pokekotlin.data.remote.PokeApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

data class PokemonUiModel(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val types: List<String>
)

class PokeRepository {
    private val apiService: PokeApiService by lazy {
        Retrofit.Builder()
            .baseUrl(PokeApiService.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokeApiService::class.java)
    }

    suspend fun getPokemonList(limit: Int = 151): List<PokemonUiModel> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getPokemonList(limit = limit, offset = 0)
            val deferreds = response.results.map { item ->
                async {
                    try {
                        val detail = apiService.getPokemonDetail(item.id.toString())
                        PokemonUiModel(
                            id = detail.id,
                            name = detail.name.replaceFirstChar { it.uppercase() },
                            imageUrl = detail.imageUrl,
                            types = detail.types.map { it.type.name }
                        )
                    } catch (e: Exception) {
                        PokemonUiModel(
                            id = item.id,
                            name = item.name.replaceFirstChar { it.uppercase() },
                            imageUrl = item.imageUrl,
                            types = listOf("normal")
                        )
                    }
                }
            }
            deferreds.awaitAll()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getPokemonDetail(idOrName: String): PokemonDetail? = withContext(Dispatchers.IO) {
        try {
            apiService.getPokemonDetail(idOrName.lowercase().trim())
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getPokemonSpecies(idOrName: String): PokemonSpecies? = withContext(Dispatchers.IO) {
        try {
            apiService.getPokemonSpecies(idOrName.lowercase().trim())
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getEvolutionChain(chainId: String): EvolutionChainResponse? = withContext(Dispatchers.IO) {
        try {
            apiService.getEvolutionChain(chainId)
        } catch (e: Exception) {
            null
        }
    }
}
