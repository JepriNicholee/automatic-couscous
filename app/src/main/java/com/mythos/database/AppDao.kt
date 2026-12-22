package com.mythos.database

import androidx.room.Dao
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mythos.data.Lesson
import com.mythos.data.StudySession
import com.mythos.data.UserProgress
import com.mythos.data.Vocabulary
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabularyDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(vocabulary: Vocabulary): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vocabularies: List<Vocabulary>)

    @Query("DELETE FROM vocabulary")
    suspend fun deleteAll()

    @Query("SELECT * FROM vocabulary ORDER BY category, difficulty, english")
    suspend fun getAll(): List<Vocabulary>

    @Query("SELECT * FROM vocabulary WHERE category = :category ORDER BY difficulty, english")
    suspend fun getByCategory(category: String): List<Vocabulary>

    @Query("SELECT * FROM vocabulary WHERE difficulty = :difficulty ORDER BY english")
    suspend fun getByDifficulty(difficulty: Int): List<Vocabulary>

    @Query("SELECT * FROM vocabulary WHERE id = :id")
    suspend fun getById(id: Long): Vocabulary?

    @Query("SELECT * FROM vocabulary WHERE nextReviewDate <= :now ORDER BY nextReviewDate")
    suspend fun getDueForReview(now: Long): List<Vocabulary>

    @Query("UPDATE vocabulary SET lastReviewed = :now, reviewCount = reviewCount + 1, easeFactor = :ef, intervalDays = :interval, nextReviewDate = :nextReview WHERE id = :id")
    suspend fun updateReview(id: Long, now: Long, ef: Float, interval: Int, nextReview: Long)

    @Query("SELECT COUNT(*) FROM vocabulary")
    suspend fun count(): Int
}

@Dao
interface LessonDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(lesson: Lesson): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(lessons: List<Lesson>)

    @Query("DELETE FROM lessons")
    suspend fun deleteAll()

    @Query("SELECT * FROM lessons ORDER BY level, title")
    suspend fun getAll(): List<Lesson>

    @Query("SELECT * FROM lessons WHERE level = :level ORDER BY title")
    suspend fun getByLevel(level: Int): List<Lesson>

    @Query("SELECT * FROM lessons WHERE id = :id")
    suspend fun getById(id: Long): Lesson?

    @Query("UPDATE lessons SET isCompleted = :completed, completedDate = :date WHERE id = :id")
    suspend fun updateCompletion(id: Long, completed: Boolean, date: Long)

    @Query("SELECT COUNT(*) FROM lessons WHERE isCompleted = 1")
    suspend fun countCompleted(): Int
}

@Dao
interface ProgressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(progress: UserProgress)

    @Query("SELECT * FROM user_progress WHERE id = 1")
    suspend fun getProgress(): UserProgress?

    @Query("UPDATE user_progress SET totalWordsLearned = :words, totalLessonsCompleted = :lessons, currentStreak = :streak, longestStreak = :longest, lastStudyDate = :date, totalStudyTimeMinutes = :time, xp = :xp, level = :lvl WHERE id = 1")
    suspend fun updateProgress(words: Int, lessons: Int, streak: Int, longest: Int, date: Long, time: Int, xp: Int, lvl: Int)

    @Query("SELECT COUNT(*) FROM user_progress")
    suspend fun countProgress(): Int
}

@Dao
interface SessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: StudySession): Long

    @Query("SELECT * FROM study_sessions ORDER BY date DESC LIMIT 30")
    suspend fun getRecent(): List<StudySession>

    @Query("SELECT * FROM study_sessions")
    suspend fun getAll(): List<StudySession>
}
