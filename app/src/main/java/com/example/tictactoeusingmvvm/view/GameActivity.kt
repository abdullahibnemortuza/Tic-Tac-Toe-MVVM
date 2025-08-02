package com.example.tictactoeusingmvvm.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tictactoeusingmvvm.R
import com.example.tictactoeusingmvvm.databinding.ActivityGameBinding
import com.example.tictactoeusingmvvm.viewmodel.GameViewModel

class GameActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding
    private val viewModel: GameViewModel by viewModels()
    private val buttons by lazy {
        listOf(
            binding.btn0, binding.btn1, binding.btn2,
            binding.btn3, binding.btn4, binding.btn5,
            binding.btn6, binding.btn7, binding.btn8
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val singlePlayer = intent.getBooleanExtra("singlePlayer", false)
        viewModel.startGame(singlePlayer)

        buttons.forEachIndexed { index, button ->
            button.setOnClickListener {
                viewModel.makeMove(index)
            }
        }

        viewModel.gameState.observe(this) { state ->
            buttons.forEachIndexed { index, button ->
                button.text = state.board[index]
            }
            binding.tvStatus.text = when {
                state.winner != null -> "Winner: ${state.winner}"
                state.isDraw -> "It's a draw!"
                else -> "Turn: ${state.currentPlayer}"
            }
        }
    }
}