package com.example.tictactoeusingmvvm.model

data class GameState(
    val board: Array<String> = Array(9) { "" },
    val currentPlayer: String = "X",
    val winner: String? = null,
    val isDraw: Boolean = false,
    val singlePlayer: Boolean = false
)
