package com.mythos.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mythos.data.EnglishLearnRepository
import com.mythos.data.Lesson
import com.mythos.data.StudySession
import com.mythos.data.UserProgress
import com.mythos.data.Vocabulary

@Composable
fun MainScreen(repository: EnglishLearnRepository) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Flashcards", "Pelajaran", "Progres")
    val progress by repository.progress.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(MaterialTheme.colorScheme.surface),
            contentAlignment = Alignment.CenterStart
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "EnglishLearn",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Belajar Bahasa Inggris",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEachIndexed { index, tab ->
                TabButton(
                    text = tab,
                    selected = selectedTab == index,
                    onClick = { selectedTab = index }
                )
            }
        }

        when (selectedTab) {
            0 -> FlashcardScreen(repository = repository)
            1 -> LessonsScreen(repository = repository)
            2 -> ProgressScreen(progress = progress)
        }
    }
}

@Composable
fun TabButton(text: String, selected: Boolean, onClick: () -> Unit) {
    val colors = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    TextButton(
        onClick = onClick,
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = colors
        )
    }
}

@Composable
fun FlashcardScreen(repository: EnglishLearnRepository) {
    val vocabList by repository.allVocabulary.collectAsState()
    val dueList = vocabList.filter { it.nextReviewDate <= System.currentTimeMillis() }

    if (dueList.isEmpty()) {
        Text(
            text = "Semua kosakata sudah diuji hari ini!\nLakukan review besok lagi.",
            style = MaterialTheme.typography.bodyMedium
        )
        return
    }

    val current = dueList.firstOrNull()
    if (current == null) return

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterStart
    ) {
        Text(
            text = current.english,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = current.indonesian,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                onClick = {
                    repository.addSession(StudySession(
                        date = System.currentTimeMillis(),
                        wordsStudied = 1,
                        correctAnswers = 1,
                        wrongAnswers = 0,
                        durationMinutes = 5,
                        sessionType = "flashcard"
                    ))
                },
                content = { Text("Benar") }
            )
            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                onClick = {
                    repository.addSession(StudySession(
                        date = System.currentTimeMillis(),
                        wordsStudied = 1,
                        correctAnswers = 0,
                        wrongAnswers = 1,
                        durationMinutes = 5,
                        sessionType = "flashcard"
                    ))
                },
                content = { Text("Salah") }
            )
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun LessonsScreen(repository: EnglishLearnRepository) {
    val lessons by repository.allLessons.collectAsState(emptyList())

    if (lessons.isEmpty()) {
        Text(text = "Belum ada pelajaran. Tambahkan vocab terlebih dahulu.")
            .padding(32.dp)
        return
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Pelajaran Saya",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        lessons.forEach { lesson ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = 2.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = lesson.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = lesson.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(
                        onClick = { repository.completeLesson(lesson.id) },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("Tandai Selesai")
                    }
                }
            }
        }
    }
}

@Composable
fun ProgressScreen(progress: UserProgress) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterStart
    ) {
        Text(
            text = "Progres Belajar",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        val stats = remember { mutableStateOf(listOf(
            ("Kata yang dipelajari", progress.totalWordsLearned),
            ("Pelajaran selesai", progress.totalLessonsCompleted),
            ("Streak saat ini", progress.currentStreak),
            ("Streak terpanjang", progress.longestStreak),
            ("Total waktu (menit)", progress.totalStudyTimeMinutes),
            ("XP", progress.xp),
            ("Level", progress.level)
        ))}

        stats.forEach { (label, value) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label + ":",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.width(120.dp)
                )
                Text(
                    text = value.toString(),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(
            onClick = {},
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("Reset Progres")
        }
    }
}
