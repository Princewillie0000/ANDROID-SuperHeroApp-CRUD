package com.example.superheroapp.models

/**
 * Model class representing a superhero.
 *
 * @property id Unique identifier for the superhero.
 * @property realName The superhero's real name.
 * @property superheroName The superhero's hero name.
 * @property powerLevel The superhero's power level.
 * @property superheroImageUrl The image URL for the superhero.
 * @property description A brief description of the superhero.
 */
data class Superhero(
    val id: Int,
    val realName: String,
    val superheroName: String,
    val powerLevel: Int,
    val superheroImageUrl: String,
    val description: String
)