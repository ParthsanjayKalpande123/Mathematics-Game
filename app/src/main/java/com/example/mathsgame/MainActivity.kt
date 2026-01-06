
package com.example.mathsgame

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mathsgame.R

class MainActivity : AppCompatActivity() {
    private lateinit var clueTextView: TextView
    private lateinit var answerEditText: EditText
    private lateinit var submitButton: Button
    private lateinit var successSound: MediaPlayer

    private var currentClue = 0

    private val clues = listOf(
        Pair("Solve: 5 + 3", 8),
        Pair("Solve: 12 - 4", 8),
        Pair("Find X: 2X = 10", 5),
        Pair("Solve: 9 × 3", 27),
        Pair("Final Clue: Square root of 49?", 7)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI elements
        clueTextView = findViewById(R.id.clueTextView)
        answerEditText = findViewById(R.id.answerEditText)
        submitButton = findViewById(R.id.submitButton)
        submitButton.setOnClickListener {
            checkAnswer()
        }
    }

    private fun checkAnswer() {
        val userAnswer = answerEditText.text.toString().toIntOrNull()
        if (userAnswer == clues[currentClue].second) {
            successSound.start()
            if (currentClue < clues.size - 1) {
                currentClue++
                clueTextView.text = "🔎 Clue ${currentClue + 1}: ${clues[currentClue].first}"
                answerEditText.text.clear()
            } else {
                Toast.makeText(this, "🎉 You found the treasure!", Toast.LENGTH_LONG).show()
            }
        } else {
            Toast.makeText(this, "❌ Wrong! Try again.", Toast.LENGTH_SHORT).show()
        }
    }
}
