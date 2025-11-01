package com.example.flashcardapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isInvisible

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

     val flashcardquestion = findViewById<TextView>(R. id.flashcard_question)
        val flashcardanswer = findViewById<TextView>(R. id.flashcard_questionn)

            flashcardquestion.setOnClickListener {
                flashcardquestion.visibility = View.INVISIBLE
                flashcardanswer . visibility = View.VISIBLE
            }

        }
}
