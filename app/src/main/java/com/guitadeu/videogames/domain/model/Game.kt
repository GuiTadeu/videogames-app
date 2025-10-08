package com.guitadeu.videogames.domain.model

import java.time.LocalDate

/*
NOTE: data class gera automaticamente os gets e sets
construtor, equals, hashcode e toString
*/
data class Game (

    val id: Int,
    val name: String,
    val genre: String,
    val rating: Double,
    val releaseDate: LocalDate,
    val description: String,
    val imageUrl: String,
    val screenshotUrls: List<String>
)