package com.guitadeu.videogames.domain.repository

import com.guitadeu.videogames.domain.model.Game
import kotlinx.coroutines.flow.Flow

/*
* No Clean Arch a interface fica no domain/repository
* e a implementação fica no data/repository
*
* Assim a UI e regra de negócio não sabem de onde
* os dados vêm (pode ser internet, banco local, etc.)
* */
interface GameRepository {

    /*
    * suspend é uma função que pode ser pausada e retomada
    * é usada em corrotinas, a thread de execução não é bloqueada
    * executa código assíncrono sem travar a Main thread
    * em vez de bloquear, o Kotlin pausa e retoma a execução da função
    * quando o resultado estiver disponível
    * */
    suspend fun getGames(page: Int, pageSize: Int): Flow<List<Game>>

    suspend fun getGameDetails(gameId: Int): Game

    /*
    * Flow vem de corrotinas, é uma stream de dados
    * que pode ser emitido de forma assíncrona
    * representa um fluxo contínuo de dados que
    * pode emitir múltiplos valores ao longo do tempo
    * */
    suspend fun getFavorites(): Flow<List<Game>>

    suspend fun favoriteGame(game: Game)
    suspend fun unfavoriteGame(game: Game)
}