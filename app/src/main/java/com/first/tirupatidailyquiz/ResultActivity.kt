package com.first.tirupatidailyquiz

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)

        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvPercentage = findViewById<TextView>(R.id.tvPercentage)
        val tvCorrect = findViewById<TextView>(R.id.tvCorrect)
        val tvWrong = findViewById<TextView>(R.id.tvWrong)
        val btnRetry = findViewById<Button>(R.id.btnRetry)
        val btnHome = findViewById<Button>(R.id.btnHome)

        // Receive data from QuizActivity
        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 10)

        val wrong = total - score
        val percentage = (score * 100) / total

        // Set result text
        tvResult.text = "Your Score: $score / $total"
        tvCorrect.text = score.toString()
        tvWrong.text = wrong.toString()
        tvPercentage.text = "$percentage% Correct"

        // Retry Quiz
        btnRetry.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
            finish()
        }

        // Go Home
        btnHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


}