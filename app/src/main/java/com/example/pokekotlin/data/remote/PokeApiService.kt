package com.example.pokekotlin.data.remote

import com.example.pokekotlin.data.model.EvolutionChainResponse
import com.example.pokekotlin.data.model.PokemonDetail
import com.example.pokekotlin.data.model.PokemonListResponse
import com.example.pokekotlin.data.model.PokemonSpecies
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokeApiService {
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 151,
        @Query("offset") offset: Int = 0
    ): PokemonListResponse

    @GET("pokemon/{idOrName}")
    suspend fun getPokemonDetail(
        @Path("idOrName") idOrName: String
    ): PokemonDetail

    @GET("pokemon-species/{idOrName}")
    suspend fun getPokemonSpecies(
        @Path("idOrName") idOrName: String
    ): PokemonSpecies

    @GET("evolution-chain/{id}")
    suspend fun getEvolutionChain(
        @Path("id") id: String
    ): EvolutionChainResponse

    companion object {
        const val BASE_URL = "https://pokeapi.co/api/v2/"
    }
}
