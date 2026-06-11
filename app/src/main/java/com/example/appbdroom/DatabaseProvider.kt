package com.example.appbdroom

import android.content.Context
import androidx.room.Room
import com.example.appbdroom.data.AppDatabase

object DatabaseProvider {

    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "personas_db"
            ).build()
            INSTANCE = instance
            instance
        }
    }
}
