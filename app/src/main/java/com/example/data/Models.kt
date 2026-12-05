package com.example.data

data class Lecture(
    val id: String,
    val title: String,
    val subject: String,
    val instructor: String,
    val duration: String,
    val videoUrl: String,
    val description: String,
    val thumbnailRes: String = ""
)

data class PyqPaper(
    val id: String,
    val year: String,
    val title: String,
    val subject: String,
    val totalQuestions: Int,
    val questions: List<PyqQuestion>
)

data class PyqQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

data class StudyNote(
    val id: String,
    val title: String,
    val subject: String,
    val semester: String,
    val fileSize: String,
    val pageCount: Int
)

data class Quiz(
    val id: String,
    val title: String,
    val subject: String,
    val questionCount: Int,
    val questions: List<QuizQuestion>
)

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class ChatMessage(
    val id: String,
    val sender: String, // "user" or "ai"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class UserProfile(
    val name: String,
    val email: String,
    val mobile: String,
    val enrolledCourse: String,
    val state: String = "",
    val city: String = ""
)
