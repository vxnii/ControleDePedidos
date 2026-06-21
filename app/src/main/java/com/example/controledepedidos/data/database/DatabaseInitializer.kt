package com.example.controledepedidos.data.database

import android.content.Context
import androidx.room.Room
import com.example.controledepedidos.data.entity.User
import com.example.controledepedidos.data.repository.AppRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object DatabaseInitializer {
    suspend fun initializeDatabase(context: Context, repository: AppRepository) {
        withContext(Dispatchers.IO) {
            val userCount = repository.getUserCount()
            if (userCount == 0) {
                // Insert default users
                repository.insertUser(User(username = "admin", password = "123456"))
                repository.insertUser(User(username = "user", password = "123"))
            }
        }
    }
}

