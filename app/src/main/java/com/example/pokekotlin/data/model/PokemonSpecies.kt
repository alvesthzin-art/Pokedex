package com.example.pokekotlin.data.model

import com.google.gson.annotations.SerializedName

data class PokemonSpecies(
    @SerializedName("flavor_text_entries") val flavorTextEntries: List<FlavorTextEntry>,
    @SerializedName("evolution_chain") val evolutionChain: EvolutionChainRef
)

data class FlavorTextEntry(
    @SerializedName("flavor_text") val flavorText: String,
    @SerializedName("language") val language: NamedApiResource
)

data class EvolutionChainRef(
    @SerializedName("url") val url: String
) {
    val id: String
        get() {
            val segments = url.trimEnd('/').split("/")
            return segments.lastOrNull() ?: ""
        }
}
