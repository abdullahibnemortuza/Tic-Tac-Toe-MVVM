package com.example.tictactoeusingmvvm.repository

import com.example.tictactoeusingmvvm.model.GameState

class GameRepository {

    fun makeMove(state: GameState, position: Int): GameState {
        if (state.board[position].isNotEmpty() || state.winner != null) return state

        val newBoard = state.board.copyOf()
        newBoard[position] = state.currentPlayer

        val winner = checkWinner(newBoard)
        val isDraw = winner == null && newBoard.all { it.isNotEmpty() }

        val nextPlayer = if (state.currentPlayer == "X") "O" else "X"

        var updatedState = state.copy(
            board = newBoard,
            currentPlayer = nextPlayer,
            winner = winner,
            isDraw = isDraw
        )

        // If single player and game not over and now AI's turn
        if (updatedState.singlePlayer && updatedState.currentPlayer == "O" && winner == null && !isDraw) {
            updatedState = aiMove(updatedState)
        }

        return updatedState
    }

    private fun aiMove(state: GameState): GameState {
        val emptyIndices = state.board.mapIndexedNotNull { index, value ->
            if (value.isEmpty()) index else null
        }
        val choice = emptyIndices.random()
        return makeMove(state, choice)
    }

    private fun checkWinner(board: Array<String>): String? {
        val lines = listOf(
            listOf(0, 1, 2),
            listOf(3, 4, 5),
            listOf(6, 7, 8),
            listOf(0, 3, 6),
            listOf(1, 4, 7),
            listOf(2, 5, 8),
            listOf(0, 4, 8),
            listOf(2, 4, 6)
        )
        for (line in lines) {
            val (a, b, c) = line
            if (board[a].isNotEmpty() && board[a] == board[b] && board[a] == board[c]) {
                return board[a]
            }
        }
        return null
    }

    fun reset(singlePlayer: Boolean): GameState {
        return GameState(singlePlayer = singlePlayer)
    }
}
