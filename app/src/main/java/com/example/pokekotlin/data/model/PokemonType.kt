package com.example.pokekotlin.data.model

import androidx.compose.ui.graphics.Color

enum class PokemonType(
    val typeName: String,
    val primaryColor: Color,
    val cardColor: Color,
    val portugueseName: String
) {
    GRASS("grass", Color(0xFF78C850), Color(0xFF9BCC50), "Grama"),
    POISON("poison", Color(0xFFA040A0), Color(0xFFB97FC9), "Venenoso"),
    FIRE("fire", Color(0xFFF08030), Color(0xFFFDB971), "Fogo"),
    WATER("water", Color(0xFF6890F0), Color(0xFF85A8FB), "Água"),
    BUG("bug", Color(0xFFA8B820), Color(0xFFC6D16E), "Inseto"),
    NORMAL("normal", Color(0xFFA8A878), Color(0xFFC6C6A7), "Normal"),
    ELECTRIC("electric", Color(0xFFF8D030), Color(0xFFFAE078), "Elétrico"),
    GROUND("ground", Color(0xFFE0C068), Color(0xFFF4E7DA), "Terra"),
    FAIRY("fairy", Color(0xFFEE99AC), Color(0xFFF4BDC9), "Fada"),
    FIGHTING("fighting", Color(0xFFC03028), Color(0xFFD67873), "Lutador"),
    PSYCHIC("psychic", Color(0xFFF85888), Color(0xFFFA85A9), "Psíquico"),
    ROCK("rock", Color(0xFFB8A038), Color(0xFFD1C17D), "Pedra"),
    GHOST("ghost", Color(0xFF705898), Color(0xFF927DC3), "Fantasma"),
    ICE("ice", Color(0xFF98D8D8), Color(0xFFBCE6E6), "Gelo"),
    DRAGON("dragon", Color(0xFF7038F8), Color(0xFF9B82F9), "Dragão"),
    STEEL("steel", Color(0xFFB8B8D0), Color(0xFFD1D1E0), "Aço"),
    DARK("dark", Color(0xFF705848), Color(0xFFA28E7E), "Sombrio"),
    FLYING("flying", Color(0xFFA890F0), Color(0xFFC6B7F5), "Voador");

    companion object {
        fun fromString(name: String): PokemonType {
            return entries.find { it.typeName.equals(name, ignoreCase = true) } ?: NORMAL
        }
    }
}
