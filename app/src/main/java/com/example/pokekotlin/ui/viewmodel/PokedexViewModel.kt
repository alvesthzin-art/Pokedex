package com.example.pokekotlin.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokekotlin.data.model.ChainLink
import com.example.pokekotlin.data.model.PokemonDetail
import com.example.pokekotlin.data.model.PokemonSpecies
import com.example.pokekotlin.data.repository.PokeRepository
import com.example.pokekotlin.data.repository.PokemonUiModel
import kotlinx.coroutines.launch

class PokedexViewModel : ViewModel() {
    private val repository = PokeRepository()

    var pokemonList by mutableStateOf<List<PokemonUiModel>>(emptyList())
        private set

    var filteredPokemonList by mutableStateOf<List<PokemonUiModel>>(emptyList())
        private set

    var searchQuery by mutableStateOf("")
        private set

    var selectedPokemon by mutableStateOf<PokemonDetail?>(null)
        private set

    var selectedPokemonSpecies by mutableStateOf<PokemonSpecies?>(null)
        private set

    var evolutionChain by mutableStateOf<List<PokemonUiModel>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var isLoadingDetail by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadPokemonList()
    }

    fun loadPokemonList() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val list = repository.getPokemonList(151)
                pokemonList = list
                filteredPokemonList = list
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Erro ao carregar lista"
            } finally {
                isLoading = false
            }
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
        if (query.isBlank()) {
            filteredPokemonList = pokemonList
        } else {
            val q = query.trim().lowercase()
            filteredPokemonList = pokemonList.filter { pokemon ->
                pokemon.name.lowercase().contains(q) || pokemon.id.toString() == q || "#${pokemon.id}".contains(q)
            }
        }
    }

    fun loadPokemonDetail(idOrName: String) {
        viewModelScope.launch {
            isLoadingDetail = true
            selectedPokemon = null
            selectedPokemonSpecies = null
            evolutionChain = emptyList()
            errorMessage = null

            try {
                val detail = repository.getPokemonDetail(idOrName)
                selectedPokemon = detail

                if (detail != null) {
                    val species = repository.getPokemonSpecies(detail.id.toString())
                    selectedPokemonSpecies = species

                    if (species != null) {
                        val chainId = species.evolutionChain.id
                        if (chainId.isNotBlank()) {
                            val chainResponse = repository.getEvolutionChain(chainId)
                            if (chainResponse != null) {
                                val names = mutableListOf<String>()
                                extractEvolutionNames(chainResponse.chain, names)
                                val evoModels = mutableListOf<PokemonUiModel>()
                                for (name in names) {
                                    val d = repository.getPokemonDetail(name)
                                    if (d != null) {
                                        evoModels.add(
                                            PokemonUiModel(
                                                id = d.id,
                                                name = d.name.replaceFirstChar { it.uppercase() },
                                                imageUrl = d.imageUrl,
                                                types = d.types.map { it.type.name }
                                            )
                                        )
                                    }
                                }
                                evolutionChain = evoModels
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Erro ao carregar detalhes"
            } finally {
                isLoadingDetail = false
            }
        }
    }

    private fun extractEvolutionNames(link: ChainLink, list: MutableList<String>) {
        list.add(link.species.name)
        for (next in link.evolvesTo) {
            extractEvolutionNames(next, list)
        }
    }
}
