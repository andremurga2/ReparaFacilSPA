package com.example.reparafacil.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reparaciones")
data class Reparacion(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cliente: String,
    val descripcion: String,
    val fecha: String,
    val estado: String // p.ej. PENDIENTE, EN_PROCESO, COMPLETADA
)
