package com.mythos.app

import android.app.Application
import com.mythos.database.AppDatabase

class EnglishLearnApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppDatabase.getInstance(this)
    }
}
