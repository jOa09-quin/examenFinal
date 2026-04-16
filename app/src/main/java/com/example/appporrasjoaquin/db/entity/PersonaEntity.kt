package com.example.appporrasjoaquin.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

// Punto 3: La tabla debe ser tbl+primernombre
@Entity(tableName = "tbljoaquin")
data class PersonaEntity(
    @PrimaryKey
    var codpaciente: String,
    var password: String,
    var nombreapellido: String,
    var celular: String
)
