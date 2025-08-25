package com.example.stonegame

import android.app.Application
import org.koin.core.context.startKoin

class ApplicMy: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            modules(appModule)
        }
    }
}