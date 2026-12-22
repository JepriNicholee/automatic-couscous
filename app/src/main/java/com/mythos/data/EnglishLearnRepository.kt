package com.mythos.data

import com.mythos.database.AppDatabase
import com.mythos.database.LessonDao
import com.mythos.database.ProgressDao
import com.mythos.database.SessionDao
import com.mythos.database.VocabularyDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class EnglishLearnRepository(private val db: AppDatabase) {
    private val vocabularyDao: VocabularyDao = db.vocabularyDao()
    private val lessonDao: LessonDao = db.lessonDao()
    private val progressDao: ProgressDao = db.progressDao()
    private val sessionDao: SessionDao = db.sessionDao()

    // ---------- Vocabulary ----------
    private val _allVocabulary = MutableStateFlow<List<Vocabulary>>(emptyList())
    val allVocabulary: Flow<List<Vocabulary>> = _allVocabulary.asStateFlow()

    suspend fun refreshVocabulary() {
        _allVocabulary.value = vocabularyDao.getAll()
    }

    suspend fun getVocabularyById(id: Long): Vocabulary? = vocabularyDao.getById(id)
    suspend fun getDueForReview(): List<Vocabulary> = vocabularyDao.getDueForReview(System.currentTimeMillis())
    suspend fun getVocabularyByCategory(category: String): List<Vocabulary> = vocabularyDao.getByCategory(category)
    suspend fun getVocabularyByDifficulty(difficulty: Int): List<Vocabulary> = vocabularyDao.getByDifficulty(difficulty)
    suspend fun countVocabulary(): Int = vocabularyDao.count()

    suspend fun addVocabulary(v: Vocabulary) {
        vocabularyDao.insert(v)
        refreshVocabulary()
    }

    suspend fun deleteVocabulary(id: Long) {
        vocabularyDao.getById(id)?.let { refreshVocabulary() }
    }

    // ---------- Lessons ----------
    private val _allLessons = MutableStateFlow<List<Lesson>>(emptyList())
    val allLessons: Flow<List<Lesson>> = _allLessons.asStateFlow()

    suspend fun refreshLessons() {
        _allLessons.value = lessonDao.getAll()
    }

    suspend fun getLessonById(id: Long): Lesson? = lessonDao.getById(id)
    suspend fun getLessonsByLevel(level: Int): List<Lesson> = lessonDao.getByLevel(level)
    suspend fun countLessons(): Int = lessonDao.getAll().size
    suspend fun countCompletedLessons(): Int = lessonDao.countCompleted()

    suspend fun completeLesson(id: Long) {
        lessonDao.updateCompletion(id, true, System.currentTimeMillis())
        refreshLessons()
    }

    // ---------- Progress ----------
    private val _progress = MutableStateFlow(UserProgress())
    val progress: Flow<UserProgress> = _progress.asStateFlow()

    suspend fun refreshProgress() {
        _progress.value = progressDao.getProgress() ?: UserProgress()
    }

    suspend fun getProgress(): UserProgress = progressDao.getProgress() ?: UserProgress()

    suspend fun updateProgress(words: Int, lessons: Int, streak: Int, longest: Int, lastStudyDate: Long, time: Int, xp: Int, level: Int) {
        progressDao.updateProgress(words, lessons, streak, longest, lastStudyDate, time, xp, level)
        refreshProgress()
    }

    // ---------- Study sessions ----------
    suspend fun addSession(session: StudySession) {
        sessionDao.insert(session)
    }

    suspend fun getRecentSessions(): List<StudySession> = sessionDao.getRecent()

    // ---------- Seeding ----------
    suspend fun seedDataIfNeeded() {
        if (vocabularyDao.count() == 0) {
            vocabularyDao.insertAll(SeedData.vocabularies.map {
                Vocabulary(
                    english = it.english,
                    indonesian = it.indonesian,
                    pronunciation = it.pronunciation,
                    exampleSentence = it.exampleSentence,
                    exampleTranslation = it.exampleTranslation,
                    category = it.category,
                    difficulty = it.difficulty
                )
            })
        }
        if (lessonDao.getAll().isEmpty()) {
            lessonDao.insertAll(SeedData.lessons.map {
                Lesson(
                    title = it.title,
                    description = it.description,
                    category = it.category,
                    level = it.level
                )
            })
        }
        if (progressDao.countProgress() == 0) {
            progressDao.insert(UserProgress())
        }
        refreshVocabulary()
        refreshLessons()
        refreshProgress()
    }
}
