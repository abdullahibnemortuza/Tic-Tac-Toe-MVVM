package com.example.tictactoeusingmvvm.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.tictactoeusingmvvm.model.GameState
import com.example.tictactoeusingmvvm.repository.GameRepository

class GameViewModel : ViewModel() {

    private val repository = GameRepository()
    private val _gameState = MutableLiveData<GameState>()
    val gameState: LiveData<GameState> = _gameState

    fun startGame(singlePlayer: Boolean) {
        _gameState.value = repository.reset(singlePlayer)
    }

    fun makeMove(position: Int) {
        _gameState.value = _gameState.value?.let { repository.makeMove(it, position) }
    }
}