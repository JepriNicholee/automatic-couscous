package com.mythos.data

import kotlinx.serialization.Serializable

@Serializable
data class SeedVocabulary(
    val english: String,
    val indonesian: String,
    val pronunciation: String = "",
    val exampleSentence: String = "",
    val exampleTranslation: String = "",
    val category: String = "General",
    val difficulty: Int = 1
)

@Serializable
data class SeedLesson(
    val title: String,
    val description: String,
    val category: String,
    val level: Int,
    val wordIds: List<Int>
)

object SeedData {
    val vocabularies = listOf(
        SeedVocabulary("Hello", "Halo", "həˈləʊ", "Hello, how are you?", "Halo, apa kabar?", "Greetings", 1),
        SeedVocabulary("Goodbye", "Selamat tinggal", "ɡʌdˈbaɪ", "Goodbye, see you tomorrow.", "Selamat tinggal, sampai besok.", "Greetings", 1),
        SeedVocabulary("Thank you", "Terima kasih", "ˈθæŋk juː", "Thank you for your help.", "Terima kasih atas bantuanmu.", "Politeness", 1),
        SeedVocabulary("Please", "Tolong", "pliːz", "Please sit down.", "Tolong duduk.", "Politeness", 1),
        SeedVocabulary("Yes", "Ya", "jes", "Yes, I understand.", "Ya, saya mengerti.", "Basics", 1),
        SeedVocabulary("No", "Tidak", "noʊ", "No, I don't know.", "Tidak, saya tidak tahu.", "Basics", 1),
        SeedVocabulary("Water", "Air", "ˈwɔːtər", "I drink water every day.", "Saya minum air setiap hari.", "Food & Drink", 1),
        SeedVocabulary("Food", "Makanan", "ˈfudʒ", "I like this food.", "Saya suka makanan ini.", "Food & Drink", 1),
        SeedVocabulary("House", "Rumah", "haʊs", "This is my house.", "Ini adalah rumahku.", "Places", 1),
        SeedVocabulary("Car", "Mobil", "kɑːr", "My car is red.", "Mobilku merah.", "Transport", 1),
        SeedVocabulary("Book", "Buku", "bʊk", "I read a book every night.", "Saya membaca buku setiap malam.", "Objects", 1),
        SeedVocabulary("Friend", "Teman", "frɛnd", "He is my best friend.", "Dia adalah temanku terbaik.", "People", 1),
        SeedVocabulary("Eat", "Makan", "iːt", "We eat breakfast at 7 AM.", "Kami makan sarapan jam 7 pagi.", "Verbs", 1),
        SeedVocabulary("Drink", "Minum", "drɪŋk", "She drinks coffee in the morning.", "Dia minum kopi di pagi hari.", "Verbs", 1),
        SeedVocabulary("Go", "Pergi", "ɡoʊ", "Where do you go?", "Kamu pergi ke mana?", "Verbs", 1),
        SeedVocabulary("Run", "Berlari", "rʌn", "He runs every morning.", "Dia berlari setiap pagi.", "Verbs", 1),
        SeedVocabulary("Speak", "Bercakap", "spiːk", "She speaks English well.", "Dia berbicara Inggris dengan baik.", "Verbs", 1),
        SeedVocabulary("Learn", "Belajar", "lɜːrn", "I want to learn English.", "Saya ingin belajar bahasa Inggris.", "Verbs", 1),
        SeedVocabulary("Work", "Kerja", "wɜːrk", "I work in an office.", "Saya bekerja di kantor.", "Verbs", 1),
        SeedVocabulary("Play", "Main", "pleɪ", "We play football on Sunday.", "Kami bermain sepak bola pada hari Minggu.", "Verbs", 1),
        SeedVocabulary("Happy", "Senang", "ˈhæpi", "I am very happy today.", "Saya sangat senang hari ini.", "Adjectives", 1),
        SeedVocabulary("Sad", "Sedih", "sæd", "He is always sad.", "Dia selalu sedih.", "Adjectives", 1),
        SeedVocabulary("Big", "Besar", "bɪɡ", "This is a big house.", "Ini adalah rumah yang besar.", "Adjectives", 1),
        SeedVocabulary("Small", "Kecil", "smɔːl", "I live in a small room.", "Saya tinggal di kamar yang kecil.", "Adjectives", 1),
        SeedVocabulary("Good", "Baik", "ɡʊd", "This is good.", "Ini baik.", "Adjectives", 1),
        SeedVocabulary("Bad", "Buruk", "bæd", "This is bad.", "Ini buruk.", "Adjectives", 1),
        SeedVocabulary("Today", "Hari ini", "təˈdeɪ", "Today is Monday.", "Hari ini adalah hari Senin.", "Time", 1),
        SeedVocabulary("Tomorrow", "Besok", "təˈmɒrəʊ", "Tomorrow I will study.", "Besok saya akan belajar.", "Time", 1),
        SeedVocabulary("Yesterday", "Kemarin", "jəˈstɑːrdæɪ", "Yesterday I watched a movie.", "Kemarin saya menonton film.", "Time", 1),
        SeedVocabulary("Morning", "Pagi", "mɔːrnɪŋ", "I drink coffee in the morning.", "Saya minum kopi di pagi hari.", "Time", 1),
        SeedVocabulary("Night", "Malam", "naɪt", "I read at night.", "Saya membaca di malam hari.", "Time", 1)
    )

    val lessons = listOf(
        SeedLesson("Lesson 1: Basics", "Kosakata dasar: yes, no, hello, goodbye", "Basics", 1, listOf(5, 6, 1, 2, 3, 4)),
        SeedLesson("Lesson 2: Food & Drink", "Makanan, minuman, rumah, mobil", "Food & Drink", 1, listOf(7, 8, 9, 10)),
        SeedLesson("Lesson 3: Verbs", "Verbs umum: eat, drink, go, run, speak, learn", "Verbs", 1, listOf(11, 12, 13, 14, 15, 16, 17)),
        SeedLesson("Lesson 4: Adjectives", "Kata sifat: happy, sad, big, small, good, bad", "Adjectives", 1, listOf(18, 19, 20, 21, 22, 23)),
        SeedLesson("Lesson 5: Time", "Kata waktu: today, tomorrow, yesterday, morning, night", "Time", 1, listOf(24, 25, 26, 27, 28))
    )
}
