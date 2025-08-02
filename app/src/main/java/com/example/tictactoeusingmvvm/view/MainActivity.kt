package com.example.tictactoeusingmvvm.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tictactoeusingmvvm.R
import com.example.tictactoeusingmvvm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSingle.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("singlePlayer", true)
            startActivity(intent)
        }

        binding.btnMulti.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("singlePlayer", false)
            startActivity(intent)
        }
    }
}