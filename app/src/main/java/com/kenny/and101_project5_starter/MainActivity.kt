package com.kenny.and101_project5_starter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kenny.and101_project5_starter.databinding.ActivityMainBinding
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var currentPokemonId = 1

    // Mock data for testing
    private val pokemonData = mapOf(
        1 to Triple("BULBASAUR", "GRASS, POISON", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png"),
        2 to Triple("IVYSAUR", "GRASS, POISON", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/2.png"),
        3 to Triple("VENUSAUR", "GRASS, POISON", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/3.png"),
        4 to Triple("CHARMANDER", "FIRE", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/4.png"),
        5 to Triple("CHARMELEON", "FIRE", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/5.png")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayPokemon(currentPokemonId)

        binding.nextButton.setOnClickListener {
            currentPokemonId++
            if (currentPokemonId > 5) currentPokemonId = 1
            displayPokemon(currentPokemonId)
        }

        binding.searchButton.setOnClickListener {
            val input = binding.searchInput.text.toString().toIntOrNull()
            if (input != null && input in 1..5) {
                currentPokemonId = input
                displayPokemon(currentPokemonId)
            } else {
                binding.pokemonName.text = "Error: Please enter a number between 1-5"
            }
        }
    }

    private fun displayPokemon(id: Int) {
        val data = pokemonData[id]
        if (data != null) {
            val (name, types, imageUrl) = data
            binding.pokemonName.text = "Name: $name"
            binding.pokemonType.text = "Type: $types"
            binding.pokemonHeight.text = "Height: ${id * 10} cm"

            Glide.with(this).load(imageUrl).into(binding.pokemonImage)
        }
    }
}