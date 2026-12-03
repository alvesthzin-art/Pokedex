package com.example.pokekotlin.data.model

import com.google.gson.annotations.SerializedName

data class EvolutionChainResponse(
    @SerializedName("chain") val chain: ChainLink
)

data class ChainLink(
    @SerializedName("species") val species: NamedApiResource,
    @SerializedName("evolves_to") val evolvesTo: List<ChainLink>
)
