package com.example.reparafacil.data.local.dao

import androidx.room.*
import com.example.reparafacil.data.local.entity.Reparacion
import kotlinx.coroutines.flow.Flow

@Dao
interface ReparacionDao {
    @Query("SELECT * FROM reparaciones ORDER BY fecha DESC")
    fun getAll(): Flow<List<Reparacion>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(r: Reparacion): Long

    @Update
    suspend fun update(r: Reparacion)

    @Delete
    suspend fun delete(r: Reparacion)
}
