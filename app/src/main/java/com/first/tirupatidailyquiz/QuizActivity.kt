package com.first.tirupatidailyquiz

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuizActivity : AppCompatActivity() {

    private lateinit var tvQuestion: TextView
    private lateinit var tvTimer: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnNext: Button
    private lateinit var btnSubmit: Button

    private var currentIndex = 0
    private val totalQuestions = 10
    private var score = 0

    private lateinit var question: Question
    private var selectedIndex = -1
    private var timer: CountDownTimer? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)


        tvQuestion = findViewById(R.id.tvQuestion)
        tvTimer = findViewById(R.id.tvTimer)
        radioGroup = findViewById(R.id.radioGroup)
        btnNext = findViewById(R.id.btnNext)
        btnSubmit = findViewById(R.id.btnSubmit)

        loadQuestion()

        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            selectedIndex = radioGroup.indexOfChild(findViewById(checkedId))
        }

        btnNext.setOnClickListener {
            timer?.cancel()
            checkAnswer()
            currentIndex++
            loadQuestion()
        }

        btnSubmit.setOnClickListener {
            timer?.cancel()
            checkAnswer()
            openResult()
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    @SuppressLint("SetTextI18n")
    private fun loadQuestion() {

        if (currentIndex == totalQuestions) {
            openResult()
            return
        }

        selectedIndex = -1
        radioGroup.removeAllViews()

        // 0 = Normal, 1 = Math
        val type = (0..1).random()
        question = if (type == 0) {
            QuestionProvider.getRandomNormalQuestion()
        } else {
            MathQuestionGenerator.getRandomMathQuestion()
        }

        tvQuestion.text = "Q${currentIndex + 1}. ${question.question}"

        question.options.forEach {
            val rb = RadioButton(this)
            rb.text = it
            radioGroup.addView(rb)
        }


        startTimer()
    }

    // ================= TIMER =================
    private fun startTimer() {
        timer?.cancel()

        timer = object : CountDownTimer(15000, 1000) {
            @SuppressLint("SetTextI18n")
            override fun onTick(ms: Long) {
                tvTimer.text = "Time: ${ms / 1000}s"
            }

            override fun onFinish() {
                checkAnswer()
                currentIndex++
                loadQuestion()
            }
        }.start()
    }

    // ================= CHECK ANSWER =================
    private fun checkAnswer() {
        if (selectedIndex == question.correctIndex) {
            score++
        }
    }

    // ================= RESULT =================
    private fun openResult() {
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("score", score)
        intent.putExtra("total", totalQuestions)
        startActivity(intent)
        finish()
    }
}