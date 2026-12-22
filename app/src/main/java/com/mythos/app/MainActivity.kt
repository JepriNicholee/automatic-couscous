package com.mythos.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mythos.data.EnglishLearnRepository
import com.mythos.database.AppDatabase
import com.mythos.ui.MainScreen
import com.mythos.ui.theme.EnglishLearnTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val repository by lazy { EnglishLearnRepository(AppDatabase.getInstance(this)) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EnglishLearnTheme {
                MainScreen(repository = repository)
            }
        }
        initData()
    }

    private fun initData() {
        CoroutineScope(Dispatchers.IO).launch {
            repository.refreshVocabulary()
            repository.refreshLessons()
            repository.refreshProgress()
        }
    }
}
