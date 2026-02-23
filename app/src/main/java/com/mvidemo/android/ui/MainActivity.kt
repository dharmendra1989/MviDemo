package com.mvidemo.android.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import com.mvidemo.android.R
import com.mvidemo.android.databinding.ActivityMainBinding
import com.mvidemo.android.event.CounterEvent
import com.mvidemo.android.viewmodel.CounterViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var counterViewModel: CounterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        counterViewModel = ViewModelProvider(this)[CounterViewModel::class.java]

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnIncrement.setOnClickListener {
            counterViewModel.event(CounterEvent.Increment)
        }

        binding.btnDecrement.setOnClickListener {
            counterViewModel.event(CounterEvent.Decrement)
        }

        counterViewModel.state.asLiveData().observe(this,{ state->
            binding.tvCounter.text = state.count.toString()
        })
    }
}