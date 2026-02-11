package com.first.tirupatidailyquiz

data class Question(
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

