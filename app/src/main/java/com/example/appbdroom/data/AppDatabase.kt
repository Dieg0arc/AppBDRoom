package com.example.appbdroom.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [PersonaEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun personaDao(): PersonaDao
}
