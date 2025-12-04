package com.example.taskapp

import android.app.Application
import com.example.taskapp.data.local.AppDatabase
import com.example.taskapp.data.repository.TaskRepository

class TaskApp : Application() {

    // Lazy init DB and repository
    val database by lazy { AppDatabase.getInstance(this) }
    val repository by lazy { TaskRepository(database.taskDao()) }
}
