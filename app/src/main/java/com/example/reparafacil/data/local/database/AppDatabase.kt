package com.example.reparafacil.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.reparafacil.data.local.dao.ReparacionDao
import com.example.reparafacil.data.local.entity.Reparacion

@Database(entities = [Reparacion::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun reparacionDao(): ReparacionDao
}
