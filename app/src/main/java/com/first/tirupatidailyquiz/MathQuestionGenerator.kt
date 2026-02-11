package com.first.tirupatidailyquiz

object MathQuestionGenerator {

    fun getRandomMathQuestion(): Question {
        val a = (1..10).random()
        val b = (1..10).random()

        val correctAnswer = a + b

        val options = mutableListOf(
            correctAnswer,
            correctAnswer + 1,
            correctAnswer - 1,
            correctAnswer + 2
        ).shuffled()

        return Question(
            question = "What is $a + $b ?",
            options = options.map { it.toString() },
            correctIndex = options.indexOf(correctAnswer)
        )
    }
}
