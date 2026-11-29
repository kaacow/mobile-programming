package com.example.lab2

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.lab2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var score = 0
    private var timeLeft = 60

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tapButton.setOnClickListener {
            score++
            binding.scoreTextView.text = "Your Score: $score"
        }

        startTimer()
    }

    private fun startTimer() {
        val timer = object : CountDownTimer(60000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeft--
                binding.timeLeftTextView.text = "Time left: $timeLeft"
            }

            override fun onFinish() {
                showTimerDialog()
            }
        }
        timer.start()
    }

    private fun showTimerDialog() {
        val dialog = android.app.AlertDialog.Builder(this)
            .setTitle("Timer is up!")
            .setMessage("You scored $score points.")
            .setPositiveButton("OK") { _, _ ->
                goToMenu()
            }
            .create()
        dialog.show()
    }

    private fun goToMenu() {
        val intent = Intent(this, MenuActivity::class.java)
        finish()
        startActivity(intent)
    }

}
