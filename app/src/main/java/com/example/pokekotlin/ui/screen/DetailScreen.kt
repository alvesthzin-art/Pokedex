package com.example.pokekotlin.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pokekotlin.R
import com.example.pokekotlin.data.model.PokemonDetail
import com.example.pokekotlin.data.model.PokemonSpecies
import com.example.pokekotlin.data.model.PokemonType
import com.example.pokekotlin.data.repository.PokemonUiModel
import com.example.pokekotlin.ui.component.skeletonColor

@Composable
fun DetailScreen(
    pokemon: PokemonDetail?,
    species: PokemonSpecies?,
    evolutionChain: List<PokemonUiModel>,
    isLoading: Boolean,
    onBackClick: () -> Unit,
    onEvolutionClick: (PokemonUiModel) -> Unit
) {
    val skeletonColor = skeletonColor()

    if (isLoading || pokemon == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE0E0E0))
                .statusBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(skeletonColor, RoundedCornerShape(4.dp))
                )
                Box(
                    modifier = Modifier
                        .width(140.dp)
                        .height(24.dp)
                        .background(skeletonColor, RoundedCornerShape(4.dp))
                )
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(24.dp)
                        .background(skeletonColor, RoundedCornerShape(4.dp))
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                contentAlignment = Alignment.Center
            ) {}

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .align(Alignment.BottomCenter)
                        .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                        .background(Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                            .padding(top = 120.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .width(70.dp)
                                    .height(28.dp)
                                    .background(skeletonColor, RoundedCornerShape(14.dp))
                            )
                            Box(
                                modifier = Modifier
                                    .width(70.dp)
                                    .height(28.dp)
                                    .background(skeletonColor, RoundedCornerShape(14.dp))
                            )
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Box(
                            modifier = Modifier
                                .width(80.dp)
                                .height(20.dp)
                                .background(skeletonColor, RoundedCornerShape(4.dp))
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(90.dp)
                                    .height(45.dp)
                                    .background(skeletonColor, RoundedCornerShape(8.dp))
                            )
                            Box(
                                modifier = Modifier
                                    .width(90.dp)
                                    .height(45.dp)
                                    .background(skeletonColor, RoundedCornerShape(8.dp))
                            )
                            Box(
                                modifier = Modifier
                                    .width(90.dp)
                                    .height(45.dp)
                                    .background(skeletonColor, RoundedCornerShape(8.dp))
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(16.dp)
                                .background(skeletonColor, RoundedCornerShape(4.dp))
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.75f)
                                .height(16.dp)
                                .background(skeletonColor, RoundedCornerShape(4.dp))
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        Box(
                            modifier = Modifier
                                .width(100.dp)
                                .height(20.dp)
                                .background(skeletonColor, RoundedCornerShape(4.dp))
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        repeat(6) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(16.dp)
                                    .background(skeletonColor, RoundedCornerShape(4.dp))
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .align(Alignment.TopCenter)
                        .offset(y = (-50).dp)
                        .background(skeletonColor, RoundedCornerShape(80.dp))
                )
            }
        }
        return
    }

    val primaryTypeStr = pokemon.types.firstOrNull()?.type?.name ?: "normal"
    val pokemonType = PokemonType.fromString(primaryTypeStr)
    val themeColor = pokemonType.primaryColor

    val scrollState = rememberScrollState()

    val flavorText = species?.flavorTextEntries
        ?.firstOrNull { it.language.name == "en" || it.language.name == "pt" }
        ?.flavorText
        ?.replace("\n", " ")
        ?.replace("\u000c", " ")
        ?: "No description available."

    val weightKg = pokemon.weight / 10.0
    val heightM = pokemon.height / 10.0
    val abilitiesStr = pokemon.abilities?.joinToString(", ") { it.ability.name.replaceFirstChar { c -> c.uppercase() } } ?: "N/A"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(themeColor)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
            Text(
                text = pokemon.name.replaceFirstChar { it.uppercase() },
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = String.format("#%03d", pokemon.id),
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.pokebola),
                contentDescription = null,
                alpha = 0.18f,
                colorFilter = ColorFilter.tint(Color.White),
                modifier = Modifier
                    .size(900.dp)
                    .align(Alignment.CenterEnd)
                    .offset(x = 90.dp)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .align(Alignment.BottomCenter)
                    .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                    .background(Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(horizontal = 24.dp)
                        .padding(top = 50.dp, bottom = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        pokemon.types.forEach { typeSlot ->
                            val t = PokemonType.fromString(typeSlot.type.name)
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = t.primaryColor,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            ) {
                                Text(
                                    text = typeSlot.type.name.replaceFirstChar { it.uppercase() },
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "About",
                        color = themeColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "$weightKg kg", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.DarkGray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Weight", fontSize = 12.sp, color = Color.Gray)
                        }
                        VerticalDivider(modifier = Modifier.height(30.dp).width(1.dp), color = Color.LightGray)
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "$heightM m", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.DarkGray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Height", fontSize = 12.sp, color = Color.Gray)
                        }
                        VerticalDivider(modifier = Modifier.height(30.dp).width(1.dp), color = Color.LightGray)
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = abilitiesStr, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.DarkGray, maxLines = 1)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Abilities", fontSize = 12.sp, color = Color.Gray)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = flavorText,
                        color = Color.DarkGray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Base Stats",
                        color = themeColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    pokemon.stats.forEach { statSlot ->
                        val statName = when (statSlot.stat.name) {
                            "hp" -> "HP"
                            "attack" -> "ATK"
                            "defense" -> "DEF"
                            "special-attack" -> "SATK"
                            "special-defense" -> "SDEF"
                            "speed" -> "SPD"
                            else -> statSlot.stat.name.uppercase()
                        }
                        StatBarRow(label = statName, value = statSlot.baseStat, color = themeColor)
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    if (evolutionChain.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = "Evoluções & Involuções",
                            color = themeColor,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(evolutionChain, key = { it.id }) { evo ->
                                EvolutionItemCard(pokemon = evo, onClick = { onEvolutionClick(evo) })
                            }
                        }
                    }
                }
            }

            AsyncImage(
                model = pokemon.imageUrl,
                contentDescription = pokemon.name,
                modifier = Modifier
                    .size(190.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = (-135).dp)
            )
        }
    }
}

@Composable
fun StatBarRow(label: String, value: Int, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = color,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            modifier = Modifier.width(45.dp)
        )
        Text(
            text = String.format("#%03d", value),
            color = Color.DarkGray,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            modifier = Modifier.width(35.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        LinearProgressIndicator(
            progress = { (value / 200f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = Color.LightGray.copy(alpha = 0.4f)
        )
    }
}

@Composable
fun EvolutionItemCard(pokemon: PokemonUiModel, onClick: () -> Unit) {
    val primaryTypeStr = pokemon.types.firstOrNull() ?: "normal"
    val pokemonType = PokemonType.fromString(primaryTypeStr)

    Card(
        modifier = Modifier
            .width(100.dp)
            .height(110.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = pokemonType.cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = String.format("#%03d", pokemon.id),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black.copy(alpha = 0.6f)
            )
            AsyncImage(
                model = pokemon.imageUrl,
                contentDescription = pokemon.name,
                modifier = Modifier.size(50.dp)
            )
            Text(
                text = pokemon.name,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray,
                maxLines = 1
            )
        }
    }
}
