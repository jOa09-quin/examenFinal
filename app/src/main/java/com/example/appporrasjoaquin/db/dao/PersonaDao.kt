package com.example.appporrasjoaquin.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.appporrasjoaquin.db.entity.PersonaEntity

@Dao
interface PersonaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun guardarPersona(persona: PersonaEntity)

    @Query("SELECT * FROM tbljoaquin LIMIT 1")
    fun obtenerPersonaAutenticada(): PersonaEntity?
}