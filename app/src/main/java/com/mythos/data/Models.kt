package com.mythos.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "vocabulary")
@Serializable
data class Vocabulary(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val english: String,
    val indonesian: String,
    val pronunciation: String = "",
    val exampleSentence: String = "",
    val exampleTranslation: String = "",
    val category: String = "General",
    val difficulty: Int = 1, // 1=Easy, 2=Medium, 3=Hard
    val lastReviewed: Long = 0,
    val reviewCount: Int = 0,
    val easeFactor: Float = 2.5f,
    val intervalDays: Int = 0,
    val nextReviewDate: Long = 0
)

@Entity(tableName = "lessons")
@Serializable
data class Lesson(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val category: String,
    val level: Int, // 1=Beginner, 2=Intermediate, 3=Advanced
    val vocabularyIds: String = "", // comma-separated IDs
    val isCompleted: Boolean = false,
    val completedDate: Long = 0
)

@Entity(tableName = "user_progress")
@Serializable
data class UserProgress(
    @PrimaryKey val id: Int = 1,
    val totalWordsLearned: Int = 0,
    val totalLessonsCompleted: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastStudyDate: Long = 0,
    val totalStudyTimeMinutes: Int = 0,
    val xp: Int = 0,
    val level: Int = 1
)

@Entity(tableName = "study_sessions")
@Serializable
data class StudySession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: Long,
    val wordsStudied: Int,
    val correctAnswers: Int,
    val wrongAnswers: Int,
    val durationMinutes: Int,
    val sessionType: String // "flashcard", "quiz", "lesson"
)