package com.mythos.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mythos.data.Lesson
import com.mythos.data.StudySession
import com.mythos.data.UserProgress
import com.mythos.data.Vocabulary

@Database(entities = [Vocabulary::class, Lesson::class, UserProgress::class, StudySession::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun lessonDao(): LessonDao
    abstract fun progressDao(): ProgressDao
    abstract fun sessionDao(): SessionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "english_learn_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
