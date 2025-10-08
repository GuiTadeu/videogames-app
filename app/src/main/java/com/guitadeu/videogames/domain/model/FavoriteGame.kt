package com.guitadeu.videogames.domain.model

import java.time.LocalDateTime

data class FavoriteGame(
    val id: Int,
    val gameId: Int,
    val favoritedAt: LocalDateTime
)
